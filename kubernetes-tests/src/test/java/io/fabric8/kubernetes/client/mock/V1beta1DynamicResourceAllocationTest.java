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

import io.fabric8.kubernetes.api.model.HasMetadata;
import io.fabric8.kubernetes.api.model.KubernetesResourceList;
import io.fabric8.kubernetes.api.model.resource.v1beta1.DeviceClassBuilder;
import io.fabric8.kubernetes.api.model.resource.v1beta1.ResourceClaimBuilder;
import io.fabric8.kubernetes.api.model.resource.v1beta1.ResourceClaimTemplateBuilder;
import io.fabric8.kubernetes.api.model.resource.v1beta1.ResourceSliceBuilder;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.fabric8.kubernetes.client.dsl.base.PatchContext;
import io.fabric8.kubernetes.client.dsl.base.PatchType;
import io.fabric8.kubernetes.client.server.mock.EnableKubernetesMockClient;
import io.fabric8.kubernetes.client.server.mock.KubernetesMockServer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@EnableKubernetesMockClient(https = false, crud = true)
class V1beta1DynamicResourceAllocationTest {
  private static final String API_VERSION = "resource.k8s.io/v1beta1";

  KubernetesClient client;
  KubernetesMockServer server;

  @Test
  @DisplayName("The v1beta1 DRA DSL manages namespaced ResourceClaims")
  void resourceClaims() throws InterruptedException {
    var claims = client.dynamicResourceAllocation().v1beta1().resourceClaims();
    assertCrud(claims.inNamespace("test"), new ResourceClaimBuilder()
        .withNewMetadata().withName("claim").endMetadata()
        .build(), "/namespaces/test/resourceclaims");
  }

  @Test
  @DisplayName("The v1beta1 DRA DSL manages namespaced ResourceClaimTemplates")
  void resourceClaimTemplates() throws InterruptedException {
    var templates = client.dynamicResourceAllocation().v1beta1().resourceClaimTemplates();
    assertCrud(templates.inNamespace("test"), new ResourceClaimTemplateBuilder()
        .withNewMetadata().withName("template").endMetadata()
        .build(), "/namespaces/test/resourceclaimtemplates");
  }

  @Test
  @DisplayName("The v1beta1 DRA DSL manages cluster-scoped DeviceClasses")
  void deviceClasses() throws InterruptedException {
    var classes = client.dynamicResourceAllocation().v1beta1().deviceClasses();
    assertCrud(classes, new DeviceClassBuilder()
        .withNewMetadata().withName("device-class").endMetadata()
        .build(), "/deviceclasses");
  }

  @Test
  @DisplayName("The v1beta1 DRA DSL manages cluster-scoped ResourceSlices")
  void resourceSlices() throws InterruptedException {
    var slices = client.dynamicResourceAllocation().v1beta1().resourcesSlices();
    assertCrud(slices, new ResourceSliceBuilder()
        .withNewMetadata().withName("slice").endMetadata()
        .build(), "/resourceslices");
  }

  private <T extends HasMetadata> void assertCrud(
      NonNamespaceOperation<T, ? extends KubernetesResourceList<T>, Resource<T>> operation,
      T item, String collectionPath) throws InterruptedException {
    String name = item.getMetadata().getName();
    Resource<T> resource = operation.withName(name);

    assertThat(operation.resource(item).create().getApiVersion()).isEqualTo(API_VERSION);
    assertThat(resource.get().getMetadata().getName()).isEqualTo(name);
    assertThat(server.getLastRequest().getPath()).isEqualTo("/apis/" + API_VERSION + collectionPath + "/" + name);

    resource.patch(PatchContext.of(PatchType.JSON_MERGE), "{\"metadata\":{\"labels\":{\"tested\":\"true\"}}}");
    assertThat(operation.list().getItems()).singleElement().satisfies(result -> {
      assertThat(result.getApiVersion()).isEqualTo(API_VERSION);
      assertThat(result.getMetadata().getLabels()).containsEntry("tested", "true");
    });

    assertThat(resource.delete()).hasSize(1);
    assertThat(resource.get()).isNull();
  }
}
