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

import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.WebSocket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class JdkWebSocketImplTest {

  private static final String WEBSOCKET_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

  private java.net.http.WebSocket jdkWebSocket;
  private List<String> events;
  private ManualTimer timer;

  @BeforeEach
  void setUp() {
    events = new ArrayList<>();
    timer = new ManualTimer(events);
    jdkWebSocket = mock(java.net.http.WebSocket.class);
    when(jdkWebSocket.sendPing(any())).thenAnswer(invocation -> {
      events.add("ping");
      return CompletableFuture.completedFuture(jdkWebSocket);
    });
  }

  @Test
  @DisplayName("With a ping interval, each tick sends a ping and only then arms the timer for the next one with the full interval, so pings keep a fixed delay after a stall instead of catching up")
  void pingTickSendsPingThenArmsNextTimer() {
    // Given
    final JdkWebSocketImpl webSocket = new JdkWebSocketImpl(new WebSocket.Listener() {
    }, Duration.ofSeconds(30), timer);
    webSocket.onOpen(jdkWebSocket);
    // When
    timer.tick(0);
    // Then
    assertThat(events).containsExactly("arm 30000 ms", "ping", "arm 30000 ms");
  }

  @Test
  @DisplayName("With a ping interval, closing cancels the pending ping timer, also after it was re-armed (the ping task doesn't outlive the socket)")
  void pingsStopOnClose() {
    // Given
    final JdkWebSocketImpl webSocket = new JdkWebSocketImpl(new WebSocket.Listener() {
    }, Duration.ofSeconds(30), timer);
    webSocket.onOpen(jdkWebSocket);
    timer.tick(0);
    // When
    webSocket.onClose(jdkWebSocket, 1000, "done");
    // Then
    assertThat(timer.scheduled(1)).isCancelled();
  }

  @Test
  @DisplayName("With a ping interval, an error cancels the pending ping timer, also after it was re-armed")
  void pingsStopOnError() {
    // Given
    final JdkWebSocketImpl webSocket = new JdkWebSocketImpl(new WebSocket.Listener() {
    }, Duration.ofSeconds(30), timer);
    webSocket.onOpen(jdkWebSocket);
    timer.tick(0);
    // When
    webSocket.onError(jdkWebSocket, new Exception("broken"));
    // Then
    assertThat(timer.scheduled(1)).isCancelled();
  }

  @Test
  @DisplayName("With a ping interval, a tick that fires after the WebSocket closed neither pings nor arms another timer")
  void pingTickAfterCloseStops() {
    // Given
    final JdkWebSocketImpl webSocket = new JdkWebSocketImpl(new WebSocket.Listener() {
    }, Duration.ofSeconds(30), timer);
    webSocket.onOpen(jdkWebSocket);
    webSocket.onClose(jdkWebSocket, 1000, "done");
    // When
    timer.tick(0);
    // Then
    assertThat(events).containsExactly("arm 30000 ms");
  }

  @Test
  @DisplayName("Without a ping interval, neither sends pings nor arms a ping timer")
  void noPingsWithoutInterval() {
    // When
    new JdkWebSocketImpl(new WebSocket.Listener() {
    }, null, timer).onOpen(jdkWebSocket);
    // Then
    assertThat(events).isEmpty();
  }

  @ParameterizedTest(name = "{0} is sent as {1}")
  @CsvSource({
      "1000, 1000", "1001, 1001", "1008, 1008", "1011, 1011", "3000, 3000", "4999, 4999",
      "1002, 1008", "1003, 1008", "1007, 1008", "1009, 1008", "1010, 1008",
      "999, 1000", "1005, 1000", "1006, 1000", "1012, 1000", "1015, 1000", "2999, 1000", "5000, 1000"
  })
  @DisplayName("sendClose passes on the codes the JDK accepts and replaces the ones it refuses")
  void sendCloseReplacesCodesTheJdkRefuses(int code, int sentCode) {
    // Given
    when(jdkWebSocket.sendClose(anyInt(), anyString())).thenReturn(CompletableFuture.completedFuture(jdkWebSocket));
    final JdkWebSocketImpl webSocket = new JdkWebSocketImpl(new WebSocket.Listener() {
    }, null);
    webSocket.onOpen(jdkWebSocket);
    // When
    webSocket.sendClose(code, "reason");
    // Then
    verify(jdkWebSocket).sendClose(sentCode, "reason");
  }

  @Test
  @DisplayName("A listener echoing the 1006 (closed abnormally) of a connection dropped without Close frame closes with 1000 instead of failing the WebSocket")
  void echoedAbnormalClosureIsSentAsNormalClosure() throws Exception {
    try (ServerSocket serverSocket = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
      // Given a server that drops the connection right after the handshake, without a Close frame
      final CompletableFuture<Integer> serverReceivedCloseCode = CompletableFuture
          .supplyAsync(() -> dropConnectionWithoutCloseFrame(serverSocket));
      final CompletableFuture<Integer> clientReceivedClose = new CompletableFuture<>();
      try (HttpClient client = new JdkHttpClientFactory().newBuilder().build()) {
        // When the listener echoes the received code, as the watch does
        client.newWebSocketBuilder()
            .uri(URI.create("http://127.0.0.1:" + serverSocket.getLocalPort() + "/"))
            .buildAsync(new WebSocket.Listener() {
              @Override
              public void onClose(WebSocket webSocket, int code, String reason) {
                clientReceivedClose.complete(code);
                webSocket.sendClose(code, reason);
              }

              @Override
              public void onError(WebSocket webSocket, Throwable error) {
                clientReceivedClose.completeExceptionally(error);
              }
            }).get(10L, TimeUnit.SECONDS);
        // Then
        assertThat(clientReceivedClose).succeedsWithin(10, TimeUnit.SECONDS).isEqualTo(1006);
        assertThat(serverReceivedCloseCode).succeedsWithin(10, TimeUnit.SECONDS).isEqualTo(1000);
      }
    }
  }

  /**
   * Accepts one WebSocket handshake, shuts down the output without sending a Close frame (the client reports 1006)
   * and returns the status code of the Close frame the client sends.
   */
  private static int dropConnectionWithoutCloseFrame(ServerSocket serverSocket) {
    try (Socket socket = serverSocket.accept()) {
      socket.setSoTimeout(10_000);
      final InputStream in = socket.getInputStream();
      final OutputStream out = socket.getOutputStream();
      final String accept = Base64.getEncoder().encodeToString(MessageDigest.getInstance("SHA-1")
          .digest((webSocketKey(in) + WEBSOCKET_GUID).getBytes(StandardCharsets.US_ASCII)));
      out.write(("HTTP/1.1 101 Switching Protocols\r\nUpgrade: websocket\r\nConnection: Upgrade\r\n" +
          "Sec-WebSocket-Accept: " + accept + "\r\n\r\n").getBytes(StandardCharsets.US_ASCII));
      out.flush();
      socket.shutdownOutput(); // the client reads the end of the stream, as when the API server goes away
      // Client frames are masked: FIN + Close opcode, mask bit + 2-byte length, 4-byte mask, 2-byte status code
      final byte[] frame = in.readNBytes(8);
      assertThat(frame).hasSize(8).startsWith((byte) 0x88, (byte) 0x82);
      return ((frame[6] ^ frame[2]) & 0xFF) << 8 | ((frame[7] ^ frame[3]) & 0xFF);
    } catch (IOException | GeneralSecurityException e) {
      throw new IllegalStateException(e);
    }
  }

  private static String webSocketKey(InputStream in) throws IOException {
    final ByteArrayOutputStream headers = new ByteArrayOutputStream();
    while (!headers.toString(StandardCharsets.US_ASCII).endsWith("\r\n\r\n")) {
      final int b = in.read();
      if (b == -1) {
        throw new IOException("Connection closed before the end of the handshake request");
      }
      headers.write(b);
    }
    for (String line : headers.toString(StandardCharsets.US_ASCII).split("\r\n")) {
      if (line.toLowerCase(Locale.ROOT).startsWith("sec-websocket-key:")) {
        return line.substring(line.indexOf(':') + 1).trim();
      }
    }
    throw new IOException("Handshake request without Sec-WebSocket-Key");
  }

  /**
   * Records each task the WebSocket arms instead of running it after the delay, so the test fires each tick itself.
   */
  private static final class ManualTimer implements JdkWebSocketImpl.Timer {

    private final List<String> events;
    private final List<Runnable> tasks = new ArrayList<>();
    private final List<CompletableFuture<Void>> futures = new ArrayList<>();

    private ManualTimer(List<String> events) {
      this.events = events;
    }

    @Override
    public Future<?> schedule(Runnable task, Duration delay) {
      events.add("arm " + delay.toMillis() + " ms");
      tasks.add(task);
      final CompletableFuture<Void> future = new CompletableFuture<>();
      futures.add(future);
      return future;
    }

    /** Runs the task armed at {@code index}, as the delay running out would. */
    void tick(int index) {
      assertThat(tasks).as("armed ping timers").hasSizeGreaterThan(index);
      tasks.get(index).run();
    }

    CompletableFuture<Void> scheduled(int index) {
      return futures.get(index);
    }
  }
}
