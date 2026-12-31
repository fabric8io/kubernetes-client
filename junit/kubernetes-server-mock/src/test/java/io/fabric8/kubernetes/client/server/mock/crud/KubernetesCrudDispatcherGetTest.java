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

import io.fabric8.kubernetes.api.model.ConfigMap;
import io.fabric8.kubernetes.api.model.ConfigMapBuilder;
import io.fabric8.kubernetes.api.model.ConfigMapList;
import io.fabric8.kubernetes.api.model.SecretBuilder;
import io.fabric8.kubernetes.api.model.apiextensions.v1.CustomResourceDefinitionBuilder;
import io.fabric8.kubernetes.client.dsl.NonDeletingOperation;
import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class KubernetesCrudDispatcherGetTest extends KubernetesCrudDispatcherTestBase {

  @Test
  @DisplayName("Raw Secret list responses use SecretList before and after creating a Secret")
  void rawSecretListKind() throws Exception {
    String path = "/api/v1/namespaces/test/secrets";
    JsonNode emptyList = getJson(path);
    assertThat(emptyList.path("kind").asString()).isEqualTo("SecretList");
    assertThat(emptyList.path("items").size()).isZero();

    client.secrets().inNamespace("test").resource(new SecretBuilder().withNewMetadata()
        .withName("my-secret").endMetadata().build()).create();

    JsonNode populatedList = getJson(path);
    assertThat(populatedList.path("kind").asString()).isEqualTo("SecretList");
    assertThat(populatedList.path("items").get(0).path("metadata").path("name").asString()).isEqualTo("my-secret");
  }

  @Test
  @DisplayName("Grouped resources use the requested API version in empty lists")
  void groupedListApiVersion() throws Exception {
    JsonNode list = getJson("/apis/apps/v1/deployments");
    assertThat(list.path("apiVersion").asString()).isEqualTo("apps/v1");
    assertThat(list.path("kind").asString()).isEqualTo("DeploymentList");
  }

  @Test
  @DisplayName("A registered CRD's explicit list kind is used for empty lists with an irregular plural")
  void customListKind() throws Exception {
    client.apiextensions().v1().customResourceDefinitions().resource(new CustomResourceDefinitionBuilder()
        .withNewMetadata().withName("mice.example.com").endMetadata()
        .withNewSpec()
        .withGroup("example.com").withScope("Namespaced")
        .withNewNames().withKind("Mouse").withPlural("mice").withListKind("MouseCollection").endNames()
        .addNewVersion().withName("v1").withServed(true).withStorage(true).endVersion()
        .endSpec().build()).create();

    JsonNode list = getJson("/apis/example.com/v1/namespaces/test/mice");
    assertThat(list.path("apiVersion").asString()).isEqualTo("example.com/v1");
    assertThat(list.path("kind").asString()).isEqualTo("MouseCollection");
    assertThat(list.path("items").size()).isZero();
  }

  private JsonNode getJson(String path) throws Exception {
    var request = client.getHttpClient().newHttpRequestBuilder().uri(server.url(path)).build();
    var response = client.getHttpClient().sendAsync(request, String.class).get(10, TimeUnit.SECONDS);
    assertThat(response.code()).isEqualTo(200);
    return JsonMapper.shared().readTree(response.body());
  }

  @Nested
  class WithNoItems {

    @BeforeEach
    void clearItems() {
      client.resources(ConfigMap.class).delete();
    }

    @Test
    void singleItem() {
      assertThat(client.configMaps().withName("config-map-1").get()).isNull();
    }

    @Test
    @DisplayName("Empty ConfigMap lists have kind ConfigMapList")
    void multipleItems_shouldReturnListObjectWithCorrectKind() {
      // When
      final ConfigMapList result = client.configMaps().list();
      // Then
      assertThat(result)
          .hasFieldOrPropertyWithValue("kind", "ConfigMapList")
          .extracting(ConfigMapList::getItems)
          .asInstanceOf(InstanceOfAssertFactories.list(ConfigMap.class))
          .isEmpty();
    }

  }

  @Nested
  class WithValidItems {

    @BeforeEach
    void addConsistentItems() {
      for (int it = 0; it < 5; it++) {
        client.resource(new ConfigMapBuilder().withNewMetadata().withName("config-map-" + it).endMetadata().build())
            .createOr(NonDeletingOperation::update);
      }
    }

    @Test
    void singleItem() {
      assertThat(client.configMaps().withName("config-map-1").get())
          .isInstanceOf(ConfigMap.class);
    }

    @Test
    @DisplayName("Populated ConfigMap lists have kind ConfigMapList")
    void multipleItems_shouldReturnListObjectWithCorrectKind() {
      // When
      final ConfigMapList result = client.configMaps().list();
      // Then
      assertThat(result)
          .hasFieldOrPropertyWithValue("kind", "ConfigMapList")
          .extracting(ConfigMapList::getItems)
          .asInstanceOf(InstanceOfAssertFactories.list(ConfigMap.class))
          .extracting("kind")
          .containsOnly("ConfigMap");
    }
  }

  @Nested
  class WithInvalidItems {
    @BeforeEach
    void addInvalidItems() throws Exception {
      client.configMaps().resource(new ConfigMapBuilder()
          .withKind("NotConfigMap")
          .withNewMetadata().withName("NotConfigMap").endMetadata()
          .build())
          .create();
      for (int it = 0; it < 5; it++) {
        client.resource(new ConfigMapBuilder().withNewMetadata().withName("config-map-" + it).endMetadata().build())
            .createOr(NonDeletingOperation::update);
      }
      client.getHttpClient().sendAsync(client.getHttpClient().newHttpRequestBuilder()
          .uri(server.url("/api/v1/namespaces/test/configmaps"))
          .post("application/json", "{\"kind\":\"NotConfigMap\"}")
          .build(), String.class)
          .get(10, TimeUnit.SECONDS);
    }

    @BeforeEach
    void addConsistentItems() {
      for (int it = 0; it < 10; it++) {
        client.resource(new ConfigMapBuilder().withNewMetadata().withName("config-map-" + it).endMetadata().build())
            .createOr(NonDeletingOperation::update);
      }
    }

    @Test
    void singleItem() {
      assertThat(client.configMaps().withName("config-map-1").get())
          .isInstanceOf(ConfigMap.class);
    }

    @Test
    @DisplayName("Invalid ConfigMap requests do not affect the list kind")
    void multipleItems_shouldReturnListObjectWithCorrectKind() {
      assertThat(client.configMaps().list().getKind()).isEqualTo("ConfigMapList");
    }
  }
}
