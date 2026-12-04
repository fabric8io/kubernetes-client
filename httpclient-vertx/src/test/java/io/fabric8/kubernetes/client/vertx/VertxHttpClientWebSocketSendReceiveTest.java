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
package io.fabric8.kubernetes.client.vertx;

import io.fabric8.kubernetes.client.http.AbstractWebSocketSendReceiveTest;
import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.WebSocket;
import io.fabric8.mockwebserver.DefaultMockServer;
import io.vertx.ext.web.client.WebClientOptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

public class VertxHttpClientWebSocketSendReceiveTest extends AbstractWebSocketSendReceiveTest {
  @Override
  protected HttpClient.Factory getHttpClientFactory() {
    return new VertxHttpClientFactory();
  }

  @ParameterizedTest(name = "{0}")
  @CsvSource({ "permessage-deflate, true", "deflate-frame, false" })
  @DisplayName("Completes the WebSocket handshake and exchanges messages with compression enabled")
  void sendAndReceiveWithCompression(String extension, boolean perMessage) throws Exception {
    final DefaultMockServer server = getServer();
    final String path = "/compression/" + extension;
    final String message = "WebSocket compression test";
    server.expect().withPath(path)
        .andUpgradeToWebSocket()
        .open()
        .expect(message)
        .andEmit("received")
        .once()
        .done()
        .once();

    final VertxHttpClientFactory factory = new VertxHttpClientFactory() {
      @Override
      protected void additionalConfig(WebClientOptions options) {
        options.setTryUsePerMessageWebSocketCompression(perMessage);
        options.setTryUsePerFrameWebSocketCompression(!perMessage);
      }
    };
    try (HttpClient client = factory.newBuilder().build()) {
      final CompletableFuture<String> received = new CompletableFuture<>();
      final WebSocket socket = client.newWebSocketBuilder()
          .uri(URI.create(server.url(path)))
          .buildAsync(new WebSocket.Listener() {
            @Override
            public void onMessage(WebSocket webSocket, String text) {
              received.complete(text);
            }

            @Override
            public void onError(WebSocket webSocket, Throwable error) {
              received.completeExceptionally(error);
            }
          }).get(10, TimeUnit.SECONDS);

      assertThat(server.getLastRequest().getHeader("Sec-WebSocket-Extensions")).startsWith(extension);
      assertThat(socket.send(ByteBuffer.wrap(message.getBytes(StandardCharsets.UTF_8)))).isTrue();
      assertThat(received).succeedsWithin(10, TimeUnit.SECONDS).isEqualTo("received");
    }
  }
}
