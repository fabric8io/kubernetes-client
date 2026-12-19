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

import io.fabric8.kubernetes.client.http.AbstractHttpClientProxyHttpsTest;
import io.fabric8.kubernetes.client.http.HttpClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

@SuppressWarnings("java:S2187")
public class JdkHttpClientProxyHttpsTest extends AbstractHttpClientProxyHttpsTest {
  @Override
  protected HttpClient.Factory getHttpClientFactory() {
    return new JdkHttpClientFactory();
  }

  /**
   * Runs in the {@code proxy-tunneling-basic-test} surefire execution, which clears the property for its own JVM.
   */
  @Test
  @Tag("proxy-tunneling-basic")
  @EnabledIfSystemProperty(named = "jdk.http.auth.tunneling.disabledSchemes", matches = "^$", disabledReason = "By default, the JDK drops a Basic Proxy-Authorization from the CONNECT, unless jdk.http.auth.tunneling.disabledSchemes is cleared (read once per JVM)")
  @DisplayName("Proxied HttpClient with basic authorization (the password contains a colon) adds required headers to the request, with jdk.http.auth.tunneling.disabledSchemes cleared")
  @Override
  protected void proxyConfigurationAddsRequiredHeadersForHttps() throws Exception {
    super.proxyConfigurationAddsRequiredHeadersForHttps();
  }

  @Override
  protected boolean sendsOtherAuthorizationOnConnect() {
    // The JDK moves the Proxy-Authorization request header to the CONNECT (unless its scheme is disabled for tunneling)
    return true;
  }
}
