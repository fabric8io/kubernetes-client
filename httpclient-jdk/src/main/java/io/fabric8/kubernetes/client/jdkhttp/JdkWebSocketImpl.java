/*
 * Copyright (C) 2015 Red Hat, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.fabric8.kubernetes.client.jdkhttp;

import io.fabric8.kubernetes.client.http.BufferUtil;
import io.fabric8.kubernetes.client.http.WebSocket;
import io.fabric8.kubernetes.client.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

class JdkWebSocketImpl implements WebSocket, java.net.http.WebSocket.Listener {

  private static final Logger logger = LoggerFactory.getLogger(JdkWebSocketImpl.class);

  @SuppressWarnings("java:S3077") // volatile ensures cross-thread visibility; JDK WebSocket is thread-safe
  private volatile java.net.http.WebSocket webSocket;
  private final AtomicLong queueSize = new AtomicLong();
  private final Listener listener;
  private final StringBuilder stringBuilder = new StringBuilder();
  private final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
  private final WritableByteChannel byteChannel = Channels.newChannel(byteArrayOutputStream);
  private final CompletableFuture<Void> terminated = new CompletableFuture<>();
  private final Duration pingInterval;
  private final Timer timer;
  private final AtomicReference<Future<?>> nextPing = new AtomicReference<>();

  /**
   * Runs a task once after a delay. Cancelling the returned future cancels the task if it hasn't run yet.
   */
  @FunctionalInterface
  interface Timer {
    Future<?> schedule(Runnable task, Duration delay);
  }

  /**
   * @param pingInterval interval at which ping frames keep the idle connection alive, or null to disable them
   */
  public JdkWebSocketImpl(Listener listener, Duration pingInterval) {
    this(listener, pingInterval,
        (task, delay) -> Utils.schedule(Runnable::run, task, delay.toMillis(), TimeUnit.MILLISECONDS));
  }

  JdkWebSocketImpl(Listener listener, Duration pingInterval, Timer timer) {
    this.listener = listener;
    this.pingInterval = pingInterval;
    this.timer = timer;
  }

  @Override
  public CompletionStage<?> onBinary(java.net.http.WebSocket webSocket, ByteBuffer data, boolean last) {
    try {
      byteChannel.write(data);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    if (last) {
      ByteBuffer value = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
      byteArrayOutputStream.reset();
      listener.onMessage(this, value);
    } else {
      webSocket.request(1);
    }
    return null;
  }

  @Override
  public CompletionStage<?> onText(java.net.http.WebSocket webSocket, CharSequence data, boolean last) {
    stringBuilder.append(data);
    if (last) {
      String value = stringBuilder.toString();
      stringBuilder.setLength(0);
      listener.onMessage(this, value);
    } else {
      webSocket.request(1);
    }
    return null;
  }

  @Override
  public CompletionStage<?> onClose(java.net.http.WebSocket webSocket, int statusCode, String reason) {
    terminated.complete(null);
    listener.onClose(this, statusCode, reason);
    return null; // should immediately initiate an implicit sendClose
  }

  @Override
  public void onError(java.net.http.WebSocket webSocket, Throwable error) {
    terminated.complete(null);
    listener.onError(this, error);
  }

  @Override
  public void onOpen(java.net.http.WebSocket webSocket) {
    this.webSocket = webSocket;
    webSocket.request(1);
    if (pingInterval != null) {
      schedulePing(webSocket);
      terminated.whenComplete((v, t) -> nextPing.get().cancel(true));
    }
    listener.onOpen(this);
  }

  /**
   * Each ping arms the timer for the next one, so after a stall the pings keep {@code pingInterval} between them
   * instead of the missed ones going out back-to-back, as with a fixed rate. A tick after the WebSocket terminated
   * neither pings nor arms another timer.
   */
  private void schedulePing(java.net.http.WebSocket webSocket) {
    nextPing.set(timer.schedule(() -> {
      if (!terminated.isDone()) {
        webSocket.sendPing(ByteBuffer.allocate(0));
        schedulePing(webSocket);
      }
    }, pingInterval));
  }

  @Override
  public boolean send(ByteBuffer buffer) {
    buffer = BufferUtil.copy(buffer);
    final int size = buffer.remaining();
    queueSize.addAndGet(size);
    CompletableFuture<java.net.http.WebSocket> cf = webSocket.sendBinary(buffer, true);
    if (cf.isDone()) {
      queueSize.addAndGet(-size);
      return !cf.isCompletedExceptionally();
    }
    cf.whenComplete((b, t) -> {
      if (t != null) {
        logger.warn("Queued write did not succeed", t);
        abort();
      }
      queueSize.addAndGet(-size);
    });
    return true;
  }

  @Override
  public synchronized boolean sendClose(int code, String reason) {
    if (webSocket.isOutputClosed()) {
      return false;
    }
    CompletableFuture<java.net.http.WebSocket> cf = webSocket.sendClose(closeCode(code),
        reason == null ? "Closing" : reason);
    cf = cf.whenComplete((w, t) -> {
      if (t != null) {
        logger.warn("Queued close did not succeed", t);
        abort();
      } else if (w != null) {
        webSocket.request(1); // there may not be demand, so request more
        CompletableFuture<Void> future = Utils.schedule(Runnable::run, this::abort, 1, TimeUnit.MINUTES);
        terminated.whenComplete((v, ignored) -> future.cancel(true));
      }
    });
    return !cf.isCompletedExceptionally();
  }

  /**
   * The code to pass to {@link java.net.http.WebSocket#sendClose(int, String)}, which throws an
   * {@link IllegalArgumentException} for codes other than 1000, 1001, 1008, 1011 and 3000-4999.
   * <p>
   * The codes it refuses that are valid on the wire, like the 1002 (protocol error) of port forwarding, are sent as
   * 1008 (policy violation) so the server still learns that something went wrong. The others, like the 1006 (closed
   * abnormally) a listener echoes after the connection dropped, must never be sent and are replaced with 1000, which is
   * also what the JDK replies itself after receiving 1005 or 1006.
   */
  private static int closeCode(int code) {
    if (code == 1000 || code == 1001 || code == 1008 || code == 1011 || (code >= 3000 && code <= 4999)) {
      return code;
    }
    if (code == 1002 || code == 1003 || code == 1007 || code == 1009 || code == 1010) {
      return 1008;
    }
    return 1000;
  }

  private void abort() {
    if (!webSocket.isOutputClosed() || !webSocket.isInputClosed()) {
      logger.warn("Aborting WebSocket due to a write error or failure with sendClose");
      webSocket.abort();
      if (terminated.complete(null)) {
        listener.onClose(this, 1006, "Aborted the WebSocket");
      }
    }
  }

  @Override
  public long queueSize() {
    return queueSize.get();
  }

  @Override
  public void request() {
    this.webSocket.request(1);
  }

}
