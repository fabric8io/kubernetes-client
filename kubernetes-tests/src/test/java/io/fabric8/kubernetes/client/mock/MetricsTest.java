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
package io.fabric8.kubernetes.client.mock;

import io.fabric8.kubernetes.api.model.APIGroup;
import io.fabric8.kubernetes.api.model.APIGroupBuilder;
import io.fabric8.kubernetes.api.model.Duration;
import io.fabric8.kubernetes.api.model.Quantity;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetrics;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetricsBuilder;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetricsList;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.NodeMetricsListBuilder;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetrics;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetricsBuilder;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetricsList;
import io.fabric8.kubernetes.api.model.metrics.v1beta1.PodMetricsListBuilder;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientException;
import io.fabric8.kubernetes.client.server.mock.EnableKubernetesMockClient;
import io.fabric8.kubernetes.client.server.mock.KubernetesMockServer;
import io.fabric8.kubernetes.client.utils.Utils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.HttpURLConnection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@EnableKubernetesMockClient(https = false)
class MetricsTest {

  KubernetesMockServer server;
  KubernetesClient client;

  @Test
  void testPodMetricsAllNamespace() throws Exception {
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/pods")
        .andReturn(200, new PodMetricsListBuilder().withItems(getPodMetric()).build()).once();

    PodMetricsList podMetricsList = client.top().pods().metrics();
    assertEquals(1, podMetricsList.getItems().size());
    assertEquals("foo", podMetricsList.getItems().get(0).getMetadata().getName());
  }

  @Test
  void testPodMetricsNamespace() throws Exception {
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/namespaces/test/pods")
        .andReturn(200, new PodMetricsListBuilder().withItems(getPodMetric()).build()).once();

    PodMetricsList podMetricsList = client.top().pods().metrics("test");
    assertEquals(1, podMetricsList.getItems().size());
    assertEquals("foo", podMetricsList.getItems().get(0).getMetadata().getName());
  }

  @Test
  void testPodMetricsNamespaceWithName() throws Exception {
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/namespaces/test/pods/test-pod")
        .andReturn(200, getPodMetric()).once();

    PodMetrics podMetrics = client.top().pods().metrics("test", "test-pod");
    assertEquals("foo", podMetrics.getMetadata().getName());
  }

  @Test
  void testPodMetricsInNamespace() throws Exception {
    // Given
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/namespaces/test/pods")
        .andReturn(HttpURLConnection.HTTP_OK, new PodMetricsListBuilder().withItems(getPodMetric()).build())
        .once();

    // When
    PodMetricsList podMetricsList = client.top().pods().inNamespace("test").metrics();

    // Then
    assertEquals(1, podMetricsList.getItems().size());
    assertEquals("foo", podMetricsList.getItems().get(0).getMetadata().getName());
  }

  @Test
  void testPodMetricWithLabels() throws Exception {
    // Given
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/namespaces/ns1/pods?labelSelector=foo%3Dbar")
        .andReturn(HttpURLConnection.HTTP_OK, new PodMetricsListBuilder().withItems(getPodMetric()).build())
        .once();

    // When
    PodMetricsList podMetricsList = client.top().pods().inNamespace("ns1")
        .withLabels(Collections.singletonMap("foo", "bar"))
        .metrics();

    // Then
    assertThat(podMetricsList)
        .isNotNull()
        .extracting(PodMetricsList::getItems).asList().hasSize(1);
  }

  @Test
  void testPodMetricWithLabelsAllNamespaces() throws Exception {
    // Given
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/pods?labelSelector=foo%3Dbar")
        .andReturn(HttpURLConnection.HTTP_OK, new PodMetricsListBuilder().withItems(getPodMetric()).build())
        .once();

    // When
    PodMetricsList podMetricsList = client.top().pods()
        .withLabels(Collections.singletonMap("foo", "bar"))
        .metrics();

    // Then
    assertThat(podMetricsList)
        .isNotNull()
        .extracting(PodMetricsList::getItems).asList().hasSize(1);
  }

  @Test
  void testAllNodeMetrics() {
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/nodes")
        .andReturn(200, new NodeMetricsListBuilder().withItems(getNodeMetric()).build()).once();

    NodeMetricsList nodeMetricsList = client.top().nodes().metrics();
    assertEquals(1, nodeMetricsList.getItems().size());
    assertEquals("foo", nodeMetricsList.getItems().get(0).getMetadata().getName());
  }

  @Test
  void testNodeMetric() {
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/nodes/test-node")
        .andReturn(200, getNodeMetric()).once();

    NodeMetrics nodeMetrics = client.top().nodes().metrics("test-node");
    assertEquals("foo", nodeMetrics.getMetadata().getName());
  }

  @Test
  void testNodeMetricWithLabels() {
    // Given
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/nodes?labelSelector=" + Utils.toUrlEncoded("ss=true,cs=true"))
        .andReturn(200, new NodeMetricsListBuilder().withItems(getNodeMetric()).build()).once();

    Map<String, Object> lablesMap = new HashMap<>();
    lablesMap.put("ss", "true");
    lablesMap.put("cs", "true");

    // When
    NodeMetricsList nodeMetricList = client.top().nodes().metrics(lablesMap);

    // Then
    assertEquals(1, nodeMetricList.getItems().size());
  }

  @Test
  @DisplayName("pod metrics use metrics.k8s.io/v1 when the metrics provider serves it")
  void podMetricsUseStableApiWhenServed() throws Exception {
    expectMetricsApiGroup("v1", "v1beta1");
    server.expect().get().withPath("/apis/metrics.k8s.io/v1/namespaces/test/pods")
        .andReturn(200, new PodMetricsListBuilder().withItems(getPodMetric()).build()).once();
    server.expect().get().withPath("/apis/metrics.k8s.io/v1/namespaces/test/pods/test-pod")
        .andReturn(200, getPodMetric()).once();

    PodMetricsList podMetricsList = client.top().pods().metrics("test");
    PodMetrics podMetrics = client.top().pods().metrics("test", "test-pod");

    assertEquals(1, podMetricsList.getItems().size());
    assertEquals("foo", podMetricsList.getItems().get(0).getMetadata().getName());
    assertEquals("foo", podMetrics.getMetadata().getName());
  }

  @Test
  @DisplayName("node metrics use metrics.k8s.io/v1 when the metrics provider serves only v1")
  void nodeMetricsUseStableApiWhenOnlyStableIsServed() {
    expectMetricsApiGroup("v1");
    String nodeMetricJson = "{\"kind\":\"NodeMetrics\",\"apiVersion\":\"metrics.k8s.io/v1\","
        + "\"metadata\":{\"name\":\"foo\"},\"timestamp\":\"2026-12-20T00:00:00Z\",\"window\":\"1m0s\","
        + "\"usage\":{\"cpu\":\"38m\",\"memory\":\"1Gi\"}}";
    server.expect().get().withPath("/apis/metrics.k8s.io/v1/nodes")
        .andReturn(200, "{\"kind\":\"NodeMetricsList\",\"apiVersion\":\"metrics.k8s.io/v1\",\"metadata\":{},"
            + "\"items\":[" + nodeMetricJson + "]}")
        .once();
    server.expect().get().withPath("/apis/metrics.k8s.io/v1/nodes/test-node")
        .andReturn(200, nodeMetricJson).once();

    NodeMetricsList nodeMetricsList = client.top().nodes().metrics();
    NodeMetrics nodeMetrics = client.top().nodes().metrics("test-node");

    assertEquals(1, nodeMetricsList.getItems().size());
    assertEquals(new Quantity("38m"), nodeMetricsList.getItems().get(0).getUsage().get("cpu"));
    assertEquals("foo", nodeMetrics.getMetadata().getName());
    assertEquals(new Quantity("1Gi"), nodeMetrics.getUsage().get("memory"));
  }

  @Test
  @DisplayName("pod and node metrics keep using metrics.k8s.io/v1beta1 when the metrics provider serves only v1beta1")
  void metricsUseBetaApiWhenOnlyBetaIsServed() throws Exception {
    expectMetricsApiGroup("v1beta1");
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/namespaces/test/pods")
        .andReturn(200, new PodMetricsListBuilder().withItems(getPodMetric()).build()).once();
    server.expect().get().withPath("/apis/metrics.k8s.io/v1beta1/nodes")
        .andReturn(200, new NodeMetricsListBuilder().withItems(getNodeMetric()).build()).once();

    assertEquals(1, client.top().pods().metrics("test").getItems().size());
    assertEquals(1, client.top().nodes().metrics().getItems().size());
  }

  @Test
  @DisplayName("an authorization error from metrics API discovery is surfaced to the caller")
  void metricsSurfaceDiscoveryAuthorizationError() {
    server.expect().get().withPath("/apis/metrics.k8s.io")
        .andReturn(HttpURLConnection.HTTP_FORBIDDEN, "forbidden").once();

    KubernetesClientException exception = assertThrows(KubernetesClientException.class,
        () -> client.top().nodes().metrics());

    assertEquals(HttpURLConnection.HTTP_FORBIDDEN, exception.getCode());
  }

  @Test
  @DisplayName("an authorization error from the stable metrics endpoint is surfaced to the caller")
  void metricsSurfaceStableEndpointAuthorizationError() {
    expectMetricsApiGroup("v1", "v1beta1");
    server.expect().get().withPath("/apis/metrics.k8s.io/v1/namespaces/test/pods")
        .andReturn(HttpURLConnection.HTTP_FORBIDDEN, "forbidden").once();

    KubernetesClientException exception = assertThrows(KubernetesClientException.class,
        () -> client.top().pods().metrics("test"));

    assertEquals(HttpURLConnection.HTTP_FORBIDDEN, exception.getCode());
  }

  private void expectMetricsApiGroup(String... versions) {
    APIGroupBuilder apiGroup = new APIGroupBuilder().withName("metrics.k8s.io");
    for (String version : versions) {
      apiGroup.addNewVersion().withGroupVersion("metrics.k8s.io/" + version).withVersion(version).endVersion();
    }
    apiGroup.withNewPreferredVersion().withGroupVersion("metrics.k8s.io/" + versions[0]).withVersion(versions[0])
        .endPreferredVersion();
    APIGroup group = apiGroup.build();
    server.expect().get().withPath("/apis/metrics.k8s.io").andReturn(200, group).always();
  }

  private PodMetrics getPodMetric() throws Exception {
    return new PodMetricsBuilder()
        .withNewMetadata().withName("foo").endMetadata()
        .withWindow(Duration.parse("1m0s"))
        .addNewContainer()
        .withName("test-container")
        .withUsage(Collections.singletonMap("cpu", new Quantity("38m")))
        .endContainer()
        .build();
  }

  private NodeMetrics getNodeMetric() {
    return new NodeMetricsBuilder()
        .withNewMetadata().withName("foo").endMetadata()
        .withWindow(new Duration(java.time.Duration.ofMinutes(1L)))
        .withUsage(Collections.singletonMap("cpu", new Quantity("38m")))
        .build();
  }

}
