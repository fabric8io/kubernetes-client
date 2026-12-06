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
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@SuppressWarnings("java:S2187")
public class JettyHttpClientProxyHttpsTest extends AbstractHttpClientProxyHttpsTest {
  @Override
  protected HttpClient.Factory getHttpClientFactory() {
    return new JettyHttpClientFactory();
  }

  @Test
  @Disabled("7.9.1 doesn't backport the Jetty part of #8134, Jetty still adds the header to tunneled requests")
  @Override
  protected void proxyConfigurationOtherAuthIsNotSentThroughTunnel() {
    // not fixed for Jetty on 7.9
  }

  @Test
  @Disabled("7.9.1 doesn't backport the Jetty part of #8134, Jetty still adds the header to tunneled requests")
  @Override
  protected void proxyCredentialsAreNotSentThroughTunnelOnOrigin407() {
    // not fixed for Jetty on 7.9
  }
}
