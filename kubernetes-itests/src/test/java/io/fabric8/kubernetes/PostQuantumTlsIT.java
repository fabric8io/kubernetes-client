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
package io.fabric8.kubernetes;

import io.fabric8.junit.jupiter.api.KubernetesTest;
import io.fabric8.kubernetes.api.model.authentication.SelfSubjectReviewBuilder;
import io.fabric8.kubernetes.client.Config;
import io.fabric8.kubernetes.client.ConfigBuilder;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientBuilder;
import io.fabric8.kubernetes.client.http.TlsVersion;
import io.fabric8.kubernetes.client.internal.SSLUtils;
import io.fabric8.kubernetes.client.utils.Utils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.net.InetSocketAddress;
import java.util.function.Consumer;

import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@EnabledIf(value = "isJdk27OrLater", disabledReason = "Requires JDK 27 or newer for hybrid TLS")
@EnabledIfSystemProperty(named = "jdk.tls.namedGroups", matches = "(?i)X25519MLKEM768", disabledReason = "Run with -Djdk.tls.namedGroups=X25519MLKEM768 against a Kubernetes API server that supports hybrid TLS")
@KubernetesTest(createEphemeralNamespace = false, kubernetesClientBuilderCustomizer = PostQuantumTlsIT.Tls13ClientCustomizer.class)
class PostQuantumTlsIT {

  private static final String HYBRID_GROUP = "X25519MLKEM768";

  KubernetesClient client;

  static boolean isJdk27OrLater() {
    return Runtime.version().feature() >= 27;
  }

  @BeforeEach
  void requireHttpsEndpoint() {
    assertThat(client.getMasterUrl().getProtocol()).isEqualTo("https");
  }

  @Test
  @DisplayName("Authenticates to the Kubernetes API server over TLS 1.3 with X25519MLKEM768")
  void authenticatesOverHybridTls() {
    var review = client.authentication().v1().selfSubjectReviews().create(new SelfSubjectReviewBuilder().build());

    assertThat(review.getStatus().getUserInfo().getGroups()).contains("system:authenticated");
  }

  @Test
  @DisplayName("Lists Pods in the configured namespace over TLS 1.3 with X25519MLKEM768")
  void listsPodsOverHybridTls() {
    String namespace = client.getNamespace();
    var pods = client.pods().inNamespace(Utils.isNullOrEmpty(namespace) ? "default" : namespace).list();

    assertThat(pods.getMetadata().getResourceVersion()).isNotBlank();
  }

  @Test
  @EnabledIfSystemProperty(named = "fabric8.test.hybridTlsOnlyServer", matches = "true", disabledReason = "Requires kube-apiserver --tls-curve-preferences=4588")
  @DisplayName("The Kubernetes API server configured for hybrid TLS rejects a classical-only X25519 handshake")
  void rejectsClassicalKeyExchange() throws Exception {
    startHandshake(HYBRID_GROUP);

    assertThatThrownBy(() -> startHandshake("x25519")).isInstanceOf(SSLException.class);
  }

  private void startHandshake(String namedGroup) throws Exception {
    var apiServer = client.getMasterUrl();
    int port = apiServer.getPort() == -1 ? apiServer.getDefaultPort() : apiServer.getPort();
    var context = SSLUtils.sslContext(client.getConfiguration());
    try (var socket = (SSLSocket) context.getSocketFactory().createSocket()) {
      socket.connect(new InetSocketAddress(apiServer.getHost(), port), 10_000);
      socket.setSoTimeout(10_000);
      SSLParameters parameters = socket.getSSLParameters();
      parameters.setProtocols(new String[] { TlsVersion.TLS_1_3.javaName() });
      parameters.setEndpointIdentificationAlgorithm("HTTPS");
      // SSLParameters.setNamedGroups was added after the project's Java 17 baseline.
      SSLParameters.class.getMethod("setNamedGroups", String[].class).invoke(parameters, (Object) new String[] { namedGroup });
      socket.setSSLParameters(parameters);
      socket.startHandshake();
    }
  }

  static class Tls13ClientCustomizer implements Consumer<KubernetesClientBuilder> {
    @Override
    public void accept(KubernetesClientBuilder builder) {
      builder.withConfig(new ConfigBuilder(Config.autoConfigure(null))
          .withTlsVersions(TlsVersion.TLS_1_3)
          .withRequestRetryBackoffLimit(0)
          .build());
    }
  }
}
