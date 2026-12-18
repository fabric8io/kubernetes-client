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
package io.fabric8.kubernetes.client.server.mock;

import io.fabric8.kubernetes.client.Watcher;
import io.fabric8.kubernetes.client.utils.Serialization;
import io.fabric8.mockwebserver.Context;
import io.fabric8.mockwebserver.crud.AttributeSet;
import io.fabric8.mockwebserver.http.RecordedRequest;
import io.fabric8.mockwebserver.http.WebSocket;
import io.fabric8.mockwebserver.vertx.VertxMockWebSocket;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import io.vertx.core.http.ServerWebSocket;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class WatchEventsListenerTest {

  @ParameterizedTest(name = "failure = {0}")
  @ValueSource(booleans = { false, true })
  @DisplayName("Terminal cleanup returns while a write needs the event loop and skips late events")
  void terminalCleanupLeavesEventLoopFree(boolean failure) throws Exception {
    final Set<WatchEventsListener> registry = new CopyOnWriteArraySet<>();
    final ScheduledExecutorService senderExecutor = Executors.newSingleThreadScheduledExecutor();
    final WatchEventsListener listener = new WatchEventsListener(
        new Context(), new AttributeSet(), registry,
        LoggerFactory.getLogger(WatchEventsListenerTest.class), l -> {
        }, senderExecutor);
    registry.add(listener);
    // A dispatcher may already be iterating over a snapshot when the watch is removed.
    final Iterator<WatchEventsListener> inProgressDispatch = registry.iterator();
    final List<String> sends = Collections.synchronizedList(new ArrayList<>());
    final CountDownLatch firstSendStarted = new CountDownLatch(1);
    final Promise<Void> firstWrite = Promise.promise();
    final ServerWebSocket serverSocket = mock(ServerWebSocket.class);
    when(serverSocket.writeTextMessage(anyString())).thenAnswer(invocation -> {
      sends.add(invocation.getArgument(0));
      if (sends.size() == 1) {
        firstSendStarted.countDown();
        return firstWrite.future();
      }
      return Future.succeededFuture();
    });
    final WebSocket ws = new VertxMockWebSocket(null, serverSocket);
    final Vertx vertx = Vertx.vertx(new VertxOptions().setEventLoopPoolSize(1));
    try {
      final io.vertx.core.Context eventLoop = vertx.getOrCreateContext();
      final CompletableFuture<Void> cleanup = new CompletableFuture<>();
      eventLoop.exceptionHandler(cleanup::completeExceptionally);
      listener.onOpen(ws, null);
      listener.sendWebSocketResponse("{\"metadata\":{\"name\":\"first\"}}", Watcher.Action.ADDED);
      assertThat(firstSendStarted.await(10, TimeUnit.SECONDS)).isTrue();
      listener.sendWebSocketResponse("{\"metadata\":{\"name\":\"queued\"}}", Watcher.Action.MODIFIED);

      eventLoop.runOnContext(ignored -> {
        if (failure) {
          listener.onFailure(ws, new IllegalStateException("transport failed"), null);
        } else {
          listener.onClosed(ws, 1000, "client closed");
        }
        cleanup.complete(null);
      });
      cleanup.get(5, TimeUnit.SECONDS);
      assertThat(registry).isEmpty();
      if (failure) {
        verify(serverSocket).close((short) 1000, "transport failed");
      }

      // A dispatcher holding the old snapshot can still try to submit an event.
      inProgressDispatch.next().sendWebSocketResponse("{\"metadata\":{\"name\":\"late\"}}", Watcher.Action.MODIFIED);
      eventLoop.runOnContext(ignored -> firstWrite.tryComplete());
      assertThat(senderExecutor.awaitTermination(10, TimeUnit.SECONDS)).as("watch sender drained its queue").isTrue();
      assertThat(sends).satisfiesExactly(
          text -> assertThat(text).contains("\"first\""),
          text -> assertThat(text).contains("\"queued\""));
    } finally {
      firstWrite.tryComplete();
      senderExecutor.shutdownNow();
      vertx.close().toCompletionStage().toCompletableFuture().get(10, TimeUnit.SECONDS);
    }
  }

  // Regression for #7857: the listener's close request must stay behind queued send attempts.
  @Test
  void onClosingDrainsPendingSendsBeforeClose() throws Exception {
    final Context context = new Context(Serialization.jsonMapper());
    final Set<WatchEventsListener> registry = new CopyOnWriteArraySet<>();
    final WatchEventsListener listener = new WatchEventsListener(
        context, new AttributeSet(), registry,
        LoggerFactory.getLogger(WatchEventsListenerTest.class), l -> {
        });

    final List<String> operations = Collections.synchronizedList(new ArrayList<>());
    final CountDownLatch firstSendStarted = new CountDownLatch(1);
    final CountDownLatch releaseFirstSend = new CountDownLatch(1);
    final CountDownLatch closeInvoked = new CountDownLatch(1);

    final WebSocket ws = new WebSocket() {
      @Override
      public RecordedRequest request() {
        return null;
      }

      @Override
      public boolean send(String text) {
        // Mark which send by looking for the embedded resource name.
        if (text.contains("\"first\"")) {
          operations.add("send:first");
          firstSendStarted.countDown();
          try {
            releaseFirstSend.await(10, TimeUnit.SECONDS);
          } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
          }
        } else if (text.contains("\"second\"")) {
          operations.add("send:second");
        } else {
          operations.add("send:other");
        }
        return true;
      }

      @Override
      public boolean send(byte[] bytes) {
        return true;
      }

      @Override
      public boolean close(int code, String reason) {
        operations.add("close");
        closeInvoked.countDown();
        return true;
      }
    };

    listener.onOpen(ws, null);

    try {
      // First event — executor picks it up immediately and blocks inside send().
      listener.sendWebSocketResponse("{\"metadata\":{\"name\":\"first\"}}", Watcher.Action.ADDED);
      assertThat(firstSendStarted.await(10, TimeUnit.SECONDS))
          .as("executor must have started the first send")
          .isTrue();

      // Second event — queued behind the blocked first send.
      listener.sendWebSocketResponse("{\"metadata\":{\"name\":\"second\"}}", Watcher.Action.ADDED);

      // Vert.x calls the frame handler and then the end handler for the close frame.
      listener.onClosing(ws, 1000, "client close");
      listener.onClosed(ws, 1000, "client close");
      assertThat(operations).containsExactly("send:first");

      releaseFirstSend.countDown();

      assertThat(closeInvoked.await(10, TimeUnit.SECONDS))
          .as("close must eventually be invoked on the executor")
          .isTrue();

      assertThat(operations).containsExactly("send:first", "send:second", "close");
    } finally {
      // Unblock anything still parked in send() and shut the executor down so the
      // non-daemon thread doesn't outlive a failing assertion.
      releaseFirstSend.countDown();
      listener.onClosed(ws, 1000, "test cleanup");
    }
  }

  // Regression for #7867: a CRUD event scheduled before Vert.x fires onOpen (while
  // webSocketRef is still null) must not be dropped. Pre-fix it scheduled a send that
  // NPE'd on the null webSocketRef and the exception was silently swallowed by the
  // executor. The event is now buffered and replayed once the WebSocket is available, and
  // the replay lands AFTER the initial-sync events so the watcher still observes the
  // initial ADDED before the buffered MODIFIED.
  @Test
  void eventBufferedBeforeOnOpenIsReplayedAfterInitialSync() throws Exception {
    final Context context = new Context(Serialization.jsonMapper());
    final Set<WatchEventsListener> registry = new CopyOnWriteArraySet<>();
    // onOpenAction mirrors the dispatcher's initial sync: a single ADDED for "initial-sync".
    final WatchEventsListener listener = new WatchEventsListener(
        context, new AttributeSet(), registry,
        LoggerFactory.getLogger(WatchEventsListenerTest.class),
        l -> l.sendWebSocketResponse("{\"metadata\":{\"name\":\"initial-sync\"}}", Watcher.Action.ADDED));

    final List<String> sends = Collections.synchronizedList(new ArrayList<>());
    final CountDownLatch bothSent = new CountDownLatch(2);
    final WebSocket ws = new WebSocket() {
      @Override
      public RecordedRequest request() {
        return null;
      }

      @Override
      public boolean send(String text) {
        if (text.contains("\"initial-sync\"")) {
          sends.add("initial-sync");
        } else if (text.contains("\"race-window\"")) {
          sends.add("race-window");
        } else {
          sends.add("other");
        }
        bothSent.countDown();
        return true;
      }

      @Override
      public boolean send(byte[] bytes) {
        return true;
      }

      @Override
      public boolean close(int code, String reason) {
        return true;
      }
    };

    try {
      // CRUD event lands in the open-race window, before onOpen has populated webSocketRef.
      listener.sendWebSocketResponse("{\"metadata\":{\"name\":\"race-window\"}}", Watcher.Action.MODIFIED);

      // Vert.x opens the socket: webSocketRef is set, the initial sync runs, then the
      // buffered event is replayed.
      listener.onOpen(ws, null);

      assertThat(bothSent.await(10, TimeUnit.SECONDS))
          .as("both the initial-sync ADDED and the buffered MODIFIED reach the socket")
          .isTrue();
      // The buffered MODIFIED is not lost, and arrives AFTER the initial-sync ADDED.
      assertThat(sends).containsExactly("initial-sync", "race-window");
    } finally {
      listener.onClosed(ws, 1000, "test cleanup");
    }
  }
}
