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

import io.fabric8.kubernetes.client.http.AbstractHttpClientProxyTest;
import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.HttpResponse;
import io.fabric8.kubernetes.client.http.Socks5Relay;
import io.fabric8.kubernetes.client.http.WebSocket;
import io.fabric8.mockwebserver.DefaultMockServer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.concurrent.TimeUnit;

import static io.fabric8.kubernetes.client.utils.HttpClientUtils.basicCredentials;
import static org.assertj.core.api.Assertions.assertThat;

@SuppressWarnings({ "java:S2187", "HttpUrlsUsage" })
public class JettyHttpClientProxyTest extends AbstractHttpClientProxyTest {
  @Override
  protected HttpClient.Factory getHttpClientFactory() {
    return new JettyHttpClientFactory();
  }

  @Test
  @DisplayName("Proxied HttpClient with credentials the proxy rejects, returns the proxy's 407 with its body")
  void rejectedProxyCredentialsReturnProxyResponse() throws Exception {
    final DefaultMockServer proxy = new DefaultMockServer(false);
    proxy.start();
    try (HttpClient client = getHttpClientFactory().newBuilder()
        .proxyAddress(new InetSocketAddress("localhost", proxy.getPort()))
        .proxyAuthorization(basicCredentials("user", "wrong"))
        .build()) {
      // Given
      proxy.expect().get().withPath("http://example.com/rejected")
          .andReturn(407, "wrong credentials")
          .withHeader("Proxy-Authenticate", "Basic realm=\"proxy\"")
          .always();
      // When
      final HttpResponse<String> response = client
          .sendAsync(client.newHttpRequestBuilder().uri("http://example.com/rejected").build(), String.class)
          .get(10L, TimeUnit.SECONDS);
      // Then
      assertThat(response)
          .returns(407, HttpResponse::code)
          .returns("wrong credentials", HttpResponse::body);
      assertThat(proxy.getRequestCount())
          .as("Jetty should have answered the challenge once before giving up")
          .isEqualTo(2);
      assertThat(proxy.takeRequest().getHeader("Proxy-Authorization")).isNull();
      assertThat(proxy.takeRequest().getHeader("Proxy-Authorization")).isEqualTo(basicCredentials("user", "wrong"));
    } finally {
      proxy.shutdown();
    }
  }

  @Test
  @DisplayName("Proxied WebSocket over plain HTTP with other authorization, sends it to the proxy (Jetty doesn't tunnel it, the proxy reads the upgrade request)")
  void plainWebSocketUpgradeSendsOtherAuthToProxy() throws Exception {
    final DefaultMockServer proxy = new DefaultMockServer(false);
    proxy.start();
    try (HttpClient client = getHttpClientFactory().newBuilder()
        .proxyAddress(new InetSocketAddress("localhost", proxy.getPort()))
        .proxyAuthorization("Other kind of auth")
        .build()) {
      // Given
      proxy.expect().withPath("ws://ws.example.test/plain-ws").andUpgradeToWebSocket().open().done().always();
      // When
      client.newWebSocketBuilder()
          .uri(URI.create("http://ws.example.test/plain-ws"))
          .buildAsync(new WebSocket.Listener() {
          }).get(10L, TimeUnit.SECONDS);
      // Then
      assertThat(proxy.getLastRequest().getHeader("Proxy-Authorization")).isEqualTo("Other kind of auth");
    } finally {
      proxy.shutdown();
    }
  }

  @Test
  @DisplayName("Proxied WebSocket over plain HTTP with basic authorization, answers the proxy's 407 with the credentials")
  void plainWebSocketUpgradeAnswersProxyBasicChallenge() throws Exception {
    final DefaultMockServer proxy = new DefaultMockServer(false);
    proxy.start();
    try (HttpClient client = getHttpClientFactory().newBuilder()
        .proxyAddress(new InetSocketAddress("localhost", proxy.getPort()))
        .proxyAuthorization(basicCredentials("user", "pa:ss"))
        .build()) {
      // Given
      proxy.expect().withPath("ws://ws.example.test/basic-ws")
          .andReturn(407, "credentials required")
          .withHeader("Proxy-Authenticate", "Basic realm=\"proxy\"")
          .once();
      proxy.expect().withPath("ws://ws.example.test/basic-ws").andUpgradeToWebSocket().open().done().always();
      // When
      client.newWebSocketBuilder()
          .uri(URI.create("http://ws.example.test/basic-ws"))
          .buildAsync(new WebSocket.Listener() {
          }).get(10L, TimeUnit.SECONDS);
      // Then
      assertThat(proxy.getLastRequest().getHeader("Proxy-Authorization")).isEqualTo("Basic dXNlcjpwYTpzcw==");
    } finally {
      proxy.shutdown();
    }
  }

  @Test
  @DisplayName("SOCKS5 proxied WebSocket with other authorization, doesn't send it in the upgrade request, which only the API server would read")
  void socks5ProxiedWebSocketDoesNotSendOtherAuthToServer() throws Exception {
    final DefaultMockServer origin = new DefaultMockServer(false);
    origin.start();
    try (Socks5Relay proxy = new Socks5Relay(origin.getPort())) {
      // Given
      origin.expect().withPath("/through-socks-ws").andUpgradeToWebSocket().open().done().always();
      try (HttpClient client = getHttpClientFactory().newBuilder()
          .proxyType(HttpClient.ProxyType.SOCKS5)
          .proxyAddress(new InetSocketAddress(InetAddress.getLoopbackAddress(), proxy.getPort()))
          .proxyAuthorization("Other kind of auth")
          .build()) {
        // When
        client.newWebSocketBuilder()
            .uri(URI.create(origin.url("/through-socks-ws")))
            .buildAsync(new WebSocket.Listener() {
            }).get(10L, TimeUnit.SECONDS);
      }
      // Then
      assertThat(proxy.getConnectCount()).as("the upgrade should have gone through the SOCKS proxy").isPositive();
      assertThat(origin.getLastRequest().getHeader("Proxy-Authorization")).isNull();
    } finally {
      origin.shutdown();
    }
  }
}
