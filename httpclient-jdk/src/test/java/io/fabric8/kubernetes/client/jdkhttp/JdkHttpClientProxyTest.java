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

import io.fabric8.kubernetes.client.http.AbstractHttpClientProxyTest;
import io.fabric8.kubernetes.client.http.AsyncBody;
import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.HttpResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import static io.fabric8.kubernetes.client.utils.HttpClientUtils.basicCredentials;
import static org.assertj.core.api.Assertions.assertThat;

@SuppressWarnings("java:S2187")
public class JdkHttpClientProxyTest extends AbstractHttpClientProxyTest {
  @Override
  protected HttpClient.Factory getHttpClientFactory() {
    return new JdkHttpClientFactory();
  }

  @Test
  @Disabled("JDK HttpClient only supports HTTP proxies")
  @Override
  protected void socks5ProxyOtherAuthIsNotSentToServer() {
    // not applicable
  }

  /**
   * The JDK hands back the 407 a proxy answers to a CONNECT (an https or WebSocket request) as a response whose body is
   * {@code null}: it never reads the body of a tunnel reply, whatever the proxy sends.
   */
  @Nested
  @DisplayName("When the proxy rejects the CONNECT with a 407 without a body")
  class ProxyRejectsConnect {

    private ServerSocket proxy;
    private HttpClient client;

    @BeforeEach
    void setUp() throws IOException {
      proxy = rejectingProxy();
      client = getHttpClientFactory().newBuilder()
          .proxyAddress(new InetSocketAddress(InetAddress.getLoopbackAddress(), proxy.getLocalPort()))
          // By default, the JDK doesn't send Basic credentials on a CONNECT (jdk.http.auth.tunneling.disabledSchemes)
          .proxyAuthorization(basicCredentials("auth", "cred"))
          .build();
    }

    @AfterEach
    void tearDown() throws IOException {
      client.close();
      proxy.close();
    }

    @Nested
    @DisplayName("sendAsync")
    class SendAsync {

      private HttpResponse<String> response;

      @BeforeEach
      void send() throws Exception {
        response = client
            .sendAsync(client.newHttpRequestBuilder().uri("https://example.com/proxied").build(), String.class)
            .get(10L, TimeUnit.SECONDS);
      }

      @Test
      @DisplayName("completes with the proxy's 407 status")
      void completesWithProxyStatus() {
        assertThat(response.code()).isEqualTo(407);
      }

      @Test
      @DisplayName("completes with an empty body")
      void completesWithEmptyBody() {
        assertThat(response.body()).isEmpty();
      }
    }

    @Nested
    @DisplayName("consumeBytes")
    class ConsumeBytes {

      private AsyncBody body;

      @BeforeEach
      void consume() throws Exception {
        body = client
            .consumeBytes(client.newHttpRequestBuilder().uri("https://example.com/proxied").build(), (buffers, b) -> {
            })
            .get(10L, TimeUnit.SECONDS)
            .body();
        body.consume();
      }

      @Test
      @DisplayName("completes with a body that is already done, so nothing waits for it")
      void completesWithDoneBody() {
        assertThat(body.done()).succeedsWithin(10L, TimeUnit.SECONDS);
      }
    }

    /** A proxy that answers every request, a CONNECT included, with a 407 without a body, then closes the connection. */
    private ServerSocket rejectingProxy() throws IOException {
      final ServerSocket serverSocket = new ServerSocket(0, 50, InetAddress.getLoopbackAddress());
      final Thread acceptor = new Thread(() -> {
        while (!serverSocket.isClosed()) {
          try (Socket connection = serverSocket.accept()) {
            readHead(connection.getInputStream());
            final OutputStream out = connection.getOutputStream();
            out.write(("HTTP/1.1 407 Proxy Authentication Required\r\n"
                + "Proxy-Authenticate: Basic realm=\"proxy\"\r\n"
                + "Content-Length: 0\r\n"
                + "\r\n").getBytes(StandardCharsets.ISO_8859_1));
            out.flush();
          } catch (IOException e) {
            // the proxy is closed, or the client went away
          }
        }
      }, "rejecting-proxy");
      acceptor.setDaemon(true);
      acceptor.start();
      return serverSocket;
    }

    private void readHead(InputStream in) throws IOException {
      final StringBuilder head = new StringBuilder();
      int b;
      while (!head.toString().endsWith("\r\n\r\n") && (b = in.read()) != -1) {
        head.append((char) b);
      }
    }
  }
}
