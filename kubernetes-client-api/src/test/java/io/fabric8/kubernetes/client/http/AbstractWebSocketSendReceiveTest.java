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
package io.fabric8.kubernetes.client.http;

import io.fabric8.kubernetes.client.Config;
import io.fabric8.kubernetes.client.ConfigBuilder;
import io.fabric8.mockwebserver.DefaultMockServer;
import io.fabric8.mockwebserver.MockWebServer;
import io.fabric8.mockwebserver.http.MockResponse;
import io.fabric8.mockwebserver.http.Response;
import io.fabric8.mockwebserver.http.WebSocketListener;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

public abstract class AbstractWebSocketSendReceiveTest {

  private static DefaultMockServer server;

  @BeforeAll
  static void beforeAll() {
    server = new DefaultMockServer(false);
    server.start();
  }

  @AfterAll
  static void afterAll() {
    server.shutdown();
  }

  protected abstract HttpClient.Factory getHttpClientFactory();

  @Test
  @DisplayName("send, emits a message to the server (the server responds to this message)")
  void sendEmitsMessageToWebSocketServer() throws Exception {
    try (
        final HttpClient client = getHttpClientFactory().newBuilder().build();
        // ensure that a derived builder works
        final var derivedClient = client.newBuilder().build()) {
      // Given
      server.expect().withPath("/send-text")
          .andUpgradeToWebSocket()
          .open()
          .expect("GiveMeSomething")
          .andEmit("received")
          .always()
          .done()
          .always();
      final BlockingQueue<String> receivedText = new ArrayBlockingQueue<>(1);
      // TODO: JDK HttpClient implementation doesn't work with ws URIs
      // - Currently we are using an HttpRequest.Builder which is then
      //   mapped to a WebSocket.Builder. We should probably use the WebSocket.Builder
      //   directly
      //.uri(URI.create(String.format("ws://%s:%s/send-text", server.getHostName(), server.getPort())))
      final var ws = derivedClient.newWebSocketBuilder()
          .uri(URI.create(server.url("send-text")))
          .buildAsync(new WebSocket.Listener() {
            @Override
            public void onMessage(WebSocket webSocket, String text) {
              assertTrue(receivedText.offer(text));
              webSocket.request();
            }
          }).get(10L, TimeUnit.SECONDS);
      // When
      ws.send(ByteBuffer.wrap("GiveMeSomething".getBytes(StandardCharsets.UTF_8)));
      final String result = receivedText.poll(10L, TimeUnit.SECONDS);
      // Then
      assertThat(result).isEqualTo("received");
    }
  }

  @Test
  @DisplayName("derived client receives a message larger than the WebSocket implementation's default message limit")
  void derivedClientReceivesMessageAboveDefaultLimit() throws Exception {
    // 300 KiB exceeds every implementation's out-of-the-box maximum message size (Vert.x defaults to 256 KiB),
    // so this only succeeds if the derived client inherited the configured unlimited message size rather than
    // falling back to transport defaults. Oversized messages are dropped silently, which surfaces as a hang.
    final String largeMessage = "a".repeat(300_000);
    try (
        final HttpClient client = getHttpClientFactory().newBuilder().build();
        final HttpClient derivedClient = client.newBuilder().build()) {
      // Given
      server.expect().withPath("/receive-large-derived")
          .andUpgradeToWebSocket()
          .open()
          .waitFor(5)
          .andEmit(largeMessage)
          .done()
          .always();
      final BlockingQueue<String> receivedText = new LinkedBlockingQueue<>();
      // When
      derivedClient.newWebSocketBuilder()
          .uri(URI.create(server.url("receive-large-derived")))
          .buildAsync(new WebSocket.Listener() {
            @Override
            public void onMessage(WebSocket webSocket, String text) {
              receivedText.add(text);
              webSocket.request();
            }
          }).get(10L, TimeUnit.SECONDS);
      // Then
      assertThat(receivedText.poll(10L, TimeUnit.SECONDS))
          .as("a derived client must keep the configured WebSocket message limits, not revert to transport defaults")
          .isEqualTo(largeMessage);
    }
  }

  @Test
  @DisplayName("receive multiframe message")
  void multiframeReceive() throws Exception {
    final String multiframe = "a".repeat(66000);
    try (
        final HttpClient client = getHttpClientFactory().newBuilder().build();
        // ensure that a derived builder works
        final var derivedClient = client.newBuilder().build()) {
      // Given
      server.expect().withPath("/receive-text")
          .andUpgradeToWebSocket()
          .open()
          .waitFor(5)
          .andEmit("received")
          .waitFor(5)
          .andEmit(multiframe)
          .done()
          .always();
      // Unbounded: both emits are scheduled at open+5ms by the mock server (see #7665),
      // so the 2nd message may arrive before the main thread polls the 1st.
      final BlockingQueue<String> receivedText = new LinkedBlockingQueue<>();
      // TODO: JDK HttpClient implementation doesn't work with ws URIs
      // - Currently we are using an HttpRequest.Builder which is then
      //   mapped to a WebSocket.Builder. We should probably use the WebSocket.Builder
      //   directly
      //.uri(URI.create(String.format("ws://%s:%s/receive-text", server.getHostName(), server.getPort())))
      derivedClient.newWebSocketBuilder()
          .uri(URI.create(server.url("receive-text")))
          .buildAsync(new WebSocket.Listener() {
            @Override
            public void onMessage(WebSocket webSocket, String text) {
              receivedText.add(text);
              webSocket.request();
            }
          }).get(10L, TimeUnit.SECONDS);
      // When
      String result = receivedText.poll(10L, TimeUnit.SECONDS);
      // Then
      assertThat(result).isEqualTo("received");

      result = receivedText.poll(10L, TimeUnit.SECONDS);
      // Then
      assertThat(result).isEqualTo(multiframe);
    }
  }

  @Test
  @DisplayName("a server-initiated close is answered with a Close frame even if the listener doesn't send one (RFC 6455 5.5.1)")
  void serverInitiatedCloseIsAnswered() throws Exception {
    final CompletableFuture<Integer> clientReceivedClose = new CompletableFuture<>();
    final CompletableFuture<Integer> serverReceivedClose = new CompletableFuture<>();
    try (MockWebServer mockWebServer = new MockWebServer()) {
      // Given
      mockWebServer.enqueue(new MockResponse().withWebSocketUpgrade(new WebSocketListener() {
        @Override
        public void onOpen(io.fabric8.mockwebserver.http.WebSocket webSocket, Response response) {
          webSocket.close(1000, "server closing");
        }

        @Override
        public void onClosing(io.fabric8.mockwebserver.http.WebSocket webSocket, int code, String reason) {
          serverReceivedClose.complete(code);
        }
      }));
      try (HttpClient client = getHttpClientFactory().newBuilder().build()) {
        // When
        client.newWebSocketBuilder()
            .uri(mockWebServer.url("/").uri())
            .buildAsync(new WebSocket.Listener() {
              @Override
              public void onClose(WebSocket webSocket, int code, String reason) {
                clientReceivedClose.complete(code);
              }

              @Override
              public void onError(WebSocket webSocket, Throwable error) {
                clientReceivedClose.completeExceptionally(error);
              }
            }).get(10L, TimeUnit.SECONDS);
        // Then
        assertThat(clientReceivedClose).succeedsWithin(10, TimeUnit.SECONDS).isEqualTo(1000);
        assertThat(serverReceivedClose)
            .as("the HttpClient implementation, not the listener, must answer the server's Close frame")
            .succeedsWithin(10, TimeUnit.SECONDS)
            .isEqualTo(1000);
      }
    }
  }

  @Test
  @DisplayName("an idle WebSocket of a client configured with Config#websocketPingInterval, and of clients derived from it, keeps sending ping frames and still receives messages after them")
  void idleWebSocketSendsPingsAtConfiguredInterval() throws Exception {
    final CountDownLatch pings = new CountDownLatch(2);
    try (MockWebServer mockWebServer = new MockWebServer()) {
      // Given
      mockWebServer.enqueue(new MockResponse().withWebSocketUpgrade(new WebSocketListener() {
        @Override
        public void onPing(io.fabric8.mockwebserver.http.WebSocket webSocket, byte[] payload) {
          pings.countDown();
          if (pings.getCount() == 0) {
            webSocket.send("after-pings");
          }
        }
      }));
      // well above a loaded CI runner's pong round trip, OkHttp fails the socket if a pong misses the next ping
      final Config config = new ConfigBuilder(Config.empty()).withWebsocketPingInterval(1000L).build();
      final BlockingQueue<String> received = new LinkedBlockingQueue<>();
      try (
          HttpClient client = getHttpClientFactory().newBuilder(config).build();
          HttpClient derivedClient = client.newBuilder().build()) {
        // When
        final WebSocket ws = derivedClient.newWebSocketBuilder()
            .uri(mockWebServer.url("/").uri())
            .buildAsync(new WebSocket.Listener() {
              @Override
              public void onMessage(WebSocket webSocket, String text) {
                received.add(text);
                webSocket.request();
              }
            }).get(10L, TimeUnit.SECONDS);
        // Then
        assertThat(pings.await(10L, TimeUnit.SECONDS))
            .as("the server must receive repeated pings on an otherwise idle WebSocket of a derived client")
            .isTrue();
        assertThat(received.poll(10L, TimeUnit.SECONDS))
            .as("the ping/pong exchange must not stall the delivery of later messages")
            .isEqualTo("after-pings");
        ws.sendClose(1000, "done");
      }
    }
  }

  @Test
  @DisplayName("a WebSocket with pings enabled that the listener closes in onOpen still completes buildAsync")
  void webSocketClosedInOnOpenWithPingsCompletes() throws Exception {
    // mostly guards Vert.x 4, where a local close marks the WebSocket closed immediately
    try (MockWebServer mockWebServer = new MockWebServer()) {
      // Given
      mockWebServer.enqueue(new MockResponse().withWebSocketUpgrade(new WebSocketListener() {
      }));
      final Config config = new ConfigBuilder(Config.empty()).withWebsocketPingInterval(250L).build();
      try (HttpClient client = getHttpClientFactory().newBuilder(config).build()) {
        // When
        final CompletableFuture<WebSocket> ws = client.newWebSocketBuilder()
            .uri(mockWebServer.url("/").uri())
            .buildAsync(new WebSocket.Listener() {
              @Override
              public void onOpen(WebSocket webSocket) {
                webSocket.sendClose(1000, "closing in onOpen");
              }
            });
        // Then
        assertThat(ws).succeedsWithin(10, TimeUnit.SECONDS);
      }
    }
  }

}
