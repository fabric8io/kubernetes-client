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
package io.fabric8.kubernetes.client.server.mock.crud;

import io.fabric8.kubernetes.api.model.apiextensions.v1.CustomResourceDefinitionBuilder;
import io.fabric8.kubernetes.client.http.HttpResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.concurrent.TimeUnit;
import java.util.stream.StreamSupport;

import static org.assertj.core.api.Assertions.assertThat;

class KubernetesDiscoveryTest extends KubernetesCrudDispatcherTestBase {
  private static final String AGGREGATED = "application/json;g=apidiscovery.k8s.io;v=v2;as=APIGroupDiscoveryList";

  @Test
  @DisplayName("Discovery uses APIGroupDiscoveryList when requested on the core and grouped endpoints")
  void aggregatedDiscovery() throws Exception {
    var core = get("/api?timeout=32s", AGGREGATED + ",application/json");
    assertThat(core.header("Content-Type")).isEqualTo(AGGREGATED);
    var body = JsonMapper.shared().readTree(core.body());
    assertThat(body.path("kind").asString()).isEqualTo("APIGroupDiscoveryList");
    assertThat(body.path("apiVersion").asString()).isEqualTo("apidiscovery.k8s.io/v2");
    var coreVersion = find(body.path("items").get(0).path("versions"), "version", "v1");
    var secret = find(coreVersion.path("resources"), "resource", "secrets");
    assertThat(secret.path("scope").asString()).isEqualTo("Namespaced");
    assertThat(secret.path("responseKind").path("kind").asString()).isEqualTo("Secret");
    assertThat(find(coreVersion.path("resources"), "resource", "namespaces").path("scope").asString())
        .isEqualTo("Cluster");

    var grouped = JsonMapper.shared().readTree(get("/apis?timeout=32s", AGGREGATED).body());
    var apps = group(grouped, "apps");
    var appsV1 = find(apps.path("versions"), "version", "v1");
    var deployment = find(appsV1.path("resources"), "resource", "deployments");
    assertThat(deployment.path("responseKind").path("group").asString()).isEqualTo("apps");
    assertThat(deployment.path("responseKind").path("kind").asString()).isEqualTo("Deployment");
  }

  @Test
  @DisplayName("Discovery negotiates the supported beta version when it is preferred")
  void aggregatedBetaDiscovery() throws Exception {
    String beta = AGGREGATED.replace("v=v2", "v=v2beta1");
    var response = get("/apis/", AGGREGATED + ";q=0.5," + beta + ",application/json;q=0.1");
    assertThat(response.header("Content-Type")).isEqualTo(beta);
    var body = JsonMapper.shared().readTree(response.body());
    assertThat(body.path("apiVersion").asString()).isEqualTo("apidiscovery.k8s.io/v2beta1");
    assertThat(body.path("kind").asString()).isEqualTo("APIGroupDiscoveryList");
  }

  @Test
  @DisplayName("Discovery defaults to legacy documents and serves both core and grouped resource endpoints")
  void unaggregatedDiscovery() throws Exception {
    var core = JsonMapper.shared().readTree(get("/api?timeout=32s", null).body());
    assertThat(core.path("kind").asString()).isEqualTo("APIVersions");
    assertThat(core.path("versions").get(0).asString()).isEqualTo("v1");
    var groups = legacy("/apis///?timeout=32s");
    assertThat(groups.path("kind").asString()).isEqualTo("APIGroupList");
    assertThat(find(groups.path("groups"), "name", "apps").path("preferredVersion").path("groupVersion").asString())
        .isEqualTo("apps/v1");
    var fallback = JsonMapper.shared().readTree(get("/apis", AGGREGATED + ";q=0,application/json").body());
    assertThat(fallback.path("kind").asString()).isEqualTo("APIGroupList");
    var coreResources = legacy("/api/v1?timeout=32s").path("resources");
    assertThat(find(coreResources, "name", "secrets").path("kind").asString())
        .isEqualTo("Secret");
    assertThat(find(coreResources, "name", "services").path("singularName").asString()).isEqualTo("service");
    assertThat(find(coreResources, "name", "serviceaccounts").path("kind").asString()).isEqualTo("ServiceAccount");
    assertThat(legacy("/apis/apps/v1?timeout=32s").path("groupVersion").asString()).isEqualTo("apps/v1");
    assertThat(find(legacy("/apis/apps/v1").path("resources"), "name", "deployments").path("kind").asString())
        .isEqualTo("Deployment");
  }

  @Test
  @DisplayName("Custom resources appear in discovery after registration and disappear after deletion")
  void customResourceDiscovery() throws Exception {
    var crd = client.apiextensions().v1().customResourceDefinitions().resource(new CustomResourceDefinitionBuilder()
        .withNewMetadata().withName("widgets.example.com").endMetadata()
        .withNewSpec().withGroup("example.com").withScope("Namespaced")
        .withNewNames().withKind("Widget").withPlural("widgets").endNames()
        .addNewVersion().withName("v1").withStorage(true).withServed(true).endVersion()
        .endSpec().build());
    crd.create();

    var grouped = JsonMapper.shared().readTree(get("/apis", AGGREGATED).body());
    var version = find(group(grouped, "example.com").path("versions"), "version", "v1");
    assertThat(find(version.path("resources"), "resource", "widgets").path("responseKind").path("kind").asString())
        .isEqualTo("Widget");
    assertThat(find(legacy("/apis/example.com/v1").path("resources"), "name", "widgets").path("kind").asString())
        .isEqualTo("Widget");

    crd.delete();
    assertThat(legacy("/apis/example.com/v1").path("resources").size()).isZero();
    var remaining = JsonMapper.shared().readTree(get("/apis", AGGREGATED).body()).path("items");
    assertThat(StreamSupport.stream(remaining.spliterator(), false)
        .map(group -> group.path("metadata").path("name").asString()).toList()).doesNotContain("example.com");
  }

  private JsonNode legacy(String path) throws Exception {
    return JsonMapper.shared().readTree(get(path, "application/json").body());
  }

  private HttpResponse<String> get(String path, String accept) throws Exception {
    var request = client.getHttpClient().newHttpRequestBuilder().uri(server.url(path));
    if (accept != null) {
      request.header("Accept", accept);
    }
    var response = client.getHttpClient().sendAsync(request.build(), String.class).get(10, TimeUnit.SECONDS);
    assertThat(response.code()).isEqualTo(200);
    return response;
  }

  private static JsonNode group(JsonNode response, String name) {
    return StreamSupport.stream(response.path("items").spliterator(), false)
        .filter(group -> name.equals(group.path("metadata").path("name").asString())).findFirst().orElseThrow();
  }

  private static JsonNode find(JsonNode array, String field, String value) {
    return StreamSupport.stream(array.spliterator(), false).filter(element -> value.equals(element.path(field).asString()))
        .findFirst().orElseThrow();
  }
}
