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
package io.fabric8.kubernetes.client.jetty;

import io.fabric8.kubernetes.client.http.AbstractHttpClientProxyHttpsTest;
import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.StandardHttpHeaders;
import io.fabric8.kubernetes.client.http.TunnelingProxy;
import io.fabric8.kubernetes.client.http.WebSocket;
import io.fabric8.kubernetes.client.http.WebSocketHandshakeException;
import io.fabric8.kubernetes.client.internal.SSLUtils;
import io.fabric8.mockwebserver.Context;
import io.fabric8.mockwebserver.DefaultMockServer;
import io.fabric8.mockwebserver.MockWebServer;
import io.fabric8.mockwebserver.ServerRequest;
import io.fabric8.mockwebserver.ServerResponse;
import io.fabric8.mockwebserver.dsl.HttpMethod;
import io.fabric8.mockwebserver.http.Headers;
import io.fabric8.mockwebserver.http.RecordedRequest;
import io.fabric8.mockwebserver.internal.MockDispatcher;
import io.fabric8.mockwebserver.internal.SimpleRequest;
import io.fabric8.mockwebserver.internal.SimpleResponse;
import io.fabric8.mockwebserver.utils.ResponseProvider;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static io.fabric8.kubernetes.client.utils.HttpClientUtils.basicCredentials;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.InstanceOfAssertFactories.throwable;
import static org.awaitility.Awaitility.await;

@SuppressWarnings("java:S2187")
public class JettyHttpClientProxyHttpsTest extends AbstractHttpClientProxyHttpsTest {
  @Override
  protected HttpClient.Factory getHttpClientFactory() {
    return new JettyHttpClientFactory();
  }

  @Test
  @DisplayName("Proxied WebSocket over TLS with basic authorization, answers the proxy's 407 to the CONNECT with the credentials (the WebSocket transport has its own authentication store)")
  void secureWebSocketAuthenticatesConnectWithBasicCredentials() throws Exception {
    final Map<ServerRequest, Queue<ServerResponse>> responses = new HashMap<>();
    final DefaultMockServer proxy = new DefaultMockServer(new Context(), new MockWebServer(), responses,
        new MockDispatcher(responses), false);
    proxy.start();
    final AtomicReference<RecordedRequest> authenticatedConnect = new AtomicReference<>();
    try (HttpClient client = getHttpClientFactory().newBuilder()
        .sslContext(null, SSLUtils.trustManagers(null, null, true, null, null))
        .proxyAddress(new InetSocketAddress("localhost", proxy.getPort()))
        .proxyAuthorization(basicCredentials("user", "pa:ss"))
        .build()) {
      // Given
      responses.computeIfAbsent(new SimpleRequest(HttpMethod.CONNECT, "wss.example.com:443"), k -> new ArrayDeque<>())
          .add(new SimpleResponse(true, new ConnectChallenge(authenticatedConnect), null, 0, TimeUnit.SECONDS));
      // When (the mock proxy can't complete the TLS handshake through the tunnel, only the CONNECT matters)
      client.newWebSocketBuilder()
          .uri(URI.create("https://wss.example.com/secure-ws"))
          .buildAsync(new WebSocket.Listener() {
          })
          .exceptionally(t -> null);
      // Then
      await().atMost(30, TimeUnit.SECONDS).untilAsserted(() -> assertThat(authenticatedConnect)
          .doesNotHaveNullValue()
          .hasValueMatching(r -> r.getHeader("Proxy-Authorization").equals("Basic dXNlcjpwYTpzcw==")));
    } finally {
      proxy.shutdown();
    }
  }

  /** Challenges a CONNECT without credentials with a 407 and records the first one that has them. */
  private static final class ConnectChallenge implements ResponseProvider<String> {

    private final AtomicReference<RecordedRequest> authenticatedConnect;

    private ConnectChallenge(AtomicReference<RecordedRequest> authenticatedConnect) {
      this.authenticatedConnect = authenticatedConnect;
    }

    @Override
    public String getBody(RecordedRequest request) {
      return "\n";
    }

    @Override
    public void setHeaders(Headers headers) {
      // fixed headers
    }

    @Override
    public int getStatusCode(RecordedRequest request) {
      if (request.getHeader("Proxy-Authorization") != null) {
        authenticatedConnect.compareAndSet(null, request);
        return 200;
      }
      return 407;
    }

    @Override
    public Headers getHeaders() {
      return new Headers.Builder().add("Proxy-Authenticate", "Basic").build();
    }
  }

  // Jetty serves WebSockets from a second HttpClient, which needs the same protection as the one the shared tests use
  @Test
  @DisplayName("Proxied WebSocket with basic authorization doesn't answer a 407 from the HTTPS server (e.g. through pods/proxy) with it, which would send it through the tunnel")
  void proxyBasicCredentialsAreNotSentThroughWebSocketTunnelOnOrigin407() throws Exception {
    final DefaultMockServer origin = new DefaultMockServer(true);
    origin.start();
    try (TunnelingProxy proxy = new TunnelingProxy(origin.getPort())) {
      // Given
      origin.expect().get().withPath("/origin-407-ws")
          .andReturn(407, "from the server")
          .withHeader("Proxy-Authenticate", "Basic realm=\"server\"")
          .always();
      try (HttpClient client = getHttpClientFactory().newBuilder()
          .sslContext(null, SSLUtils.trustManagers(null, null, true, null, null))
          .proxyAddress(new InetSocketAddress(InetAddress.getLoopbackAddress(), proxy.getPort()))
          .proxyAuthorization(basicCredentials("auth", "cred"))
          .build()) {
        // When
        final CompletableFuture<WebSocket> connected = client.newWebSocketBuilder()
            .uri(URI.create(origin.url("/origin-407-ws")))
            .buildAsync(new WebSocket.Listener() {
            });
        // Then
        assertThat(connected)
            // the first HTTPS exchange of a fork is slow to set up, plus the proxy hop
            .failsWithin(30L, TimeUnit.SECONDS)
            .withThrowableOfType(ExecutionException.class)
            .havingCause()
            .asInstanceOf(throwable(WebSocketHandshakeException.class))
            .returns(407, e -> e.getResponse().code());
      }
      assertThat(proxy.getRequestHeads())
          .as("the upgrade should have been tunneled through the proxy")
          .isNotEmpty()
          .allMatch(head -> head.startsWith("CONNECT "));
      final int requestCount = origin.getRequestCount();
      for (int i = 0; i < requestCount; i++) {
        assertThat(origin.takeRequest().getHeader(StandardHttpHeaders.PROXY_AUTHORIZATION))
            .as("request %d to the HTTPS server", i + 1)
            .isNull();
      }
    } finally {
      origin.shutdown();
    }
  }
}
