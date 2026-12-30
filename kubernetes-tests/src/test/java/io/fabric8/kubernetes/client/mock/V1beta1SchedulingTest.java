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

import io.fabric8.kubernetes.api.model.ConditionBuilder;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.CompositePodGroup;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.CompositePodGroupBuilder;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PodGroup;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PodGroupBuilder;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.Workload;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.WorkloadBuilder;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.Watcher;
import io.fabric8.kubernetes.client.WatcherException;
import io.fabric8.kubernetes.client.server.mock.EnableKubernetesMockClient;
import io.fabric8.kubernetes.client.server.mock.KubernetesMockServer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static org.assertj.core.api.Assertions.assertThat;

@EnableKubernetesMockClient(https = false, crud = true)
class V1beta1SchedulingTest {

  KubernetesMockServer server;
  KubernetesClient client;

  @Test
  @DisplayName("scheduling().v1beta1().podGroups() manages namespaced scheduling.k8s.io/v1beta1 PodGroups")
  void podGroups() throws InterruptedException {
    // Given
    client.scheduling().v1beta1().podGroups().inNamespace("ns").resource(new PodGroupBuilder()
        .withNewMetadata().withName("gang").endMetadata()
        .withNewSpec().withPriorityClassName("high").endSpec()
        .build()).create();

    // When
    final PodGroup result = client.scheduling().v1beta1().podGroups().inNamespace("ns").withName("gang").get();

    // Then
    assertThat(server.getLastRequest().getPath())
        .isEqualTo("/apis/scheduling.k8s.io/v1beta1/namespaces/ns/podgroups/gang");
    assertThat(result)
        .hasFieldOrPropertyWithValue("apiVersion", "scheduling.k8s.io/v1beta1")
        .hasFieldOrPropertyWithValue("spec.priorityClassName", "high");
    assertThat(client.scheduling().v1beta1().podGroups().inNamespace("other").list().getItems()).isEmpty();
  }

  @Test
  @DisplayName("The beta Scheduling DSL creates, reads, edits, and deletes a namespaced CompositePodGroup")
  void compositePodGroupCrud() throws InterruptedException {
    var groups = client.scheduling().v1beta1().compositePodGroups().inNamespace("training");
    groups.resource(compositePodGroup()).create();

    var resource = groups.withName("workers");
    CompositePodGroup result = resource.get();

    assertThat(server.getLastRequest().getPath())
        .isEqualTo("/apis/scheduling.k8s.io/v1beta1/namespaces/training/compositepodgroups/workers");
    assertThat(result)
        .hasFieldOrPropertyWithValue("apiVersion", "scheduling.k8s.io/v1beta1")
        .hasFieldOrPropertyWithValue("metadata.namespace", "training")
        .hasFieldOrPropertyWithValue("spec.priorityClassName", "high");

    resource.edit(group -> new CompositePodGroupBuilder(group)
        .editMetadata().addToLabels("team", "batch").endMetadata()
        .build());
    assertThat(resource.get().getMetadata().getLabels()).containsEntry("team", "batch");

    assertThat(resource.delete()).hasSize(1);
    assertThat(resource.get()).isNull();
  }

  @Test
  @DisplayName("CompositePodGroup lists honor the requested namespace and support listing across namespaces")
  void compositePodGroupLists() throws InterruptedException {
    var groups = client.scheduling().v1beta1().compositePodGroups();
    groups.inNamespace("training").resource(compositePodGroup()).create();
    groups.inNamespace("research").resource(compositePodGroup()).create();

    assertThat(groups.inNamespace("training").list().getItems())
        .extracting(group -> group.getMetadata().getNamespace()).containsExactly("training");
    assertThat(server.getLastRequest().getPath())
        .isEqualTo("/apis/scheduling.k8s.io/v1beta1/namespaces/training/compositepodgroups");

    assertThat(groups.inAnyNamespace().list().getItems())
        .extracting(group -> group.getMetadata().getNamespace()).containsExactlyInAnyOrder("training", "research");
    assertThat(server.getLastRequest().getPath()).isEqualTo("/apis/scheduling.k8s.io/v1beta1/compositepodgroups");
  }

  @Test
  @DisplayName("An all-namespace CompositePodGroup watch receives typed events")
  void compositePodGroupWatch() throws InterruptedException, ExecutionException, TimeoutException {
    var groups = client.scheduling().v1beta1().compositePodGroups();
    var added = new CompletableFuture<CompositePodGroup>();
    Watcher<CompositePodGroup> watcher = new Watcher<>() {
      @Override
      public void eventReceived(Action action, CompositePodGroup resource) {
        if (action == Action.ADDED) {
          added.complete(resource);
        }
      }

      @Override
      public void onClose(WatcherException cause) {
        added.completeExceptionally(cause);
      }
    };

    try (var watch = groups.inAnyNamespace().watch(watcher)) {
      assertThat(server.getLastRequest().getPath())
          .startsWith("/apis/scheduling.k8s.io/v1beta1/compositepodgroups?")
          .contains("watch=true");

      groups.inNamespace("research").resource(compositePodGroup()).create();
      assertThat(added.get(10, TimeUnit.SECONDS))
          .hasFieldOrPropertyWithValue("metadata.namespace", "research")
          .hasFieldOrPropertyWithValue("metadata.name", "workers");
    }
  }

  @Test
  @DisplayName("CompositePodGroup status conditions are patched through the namespaced status subresource")
  void compositePodGroupStatus() throws InterruptedException {
    var groups = client.scheduling().v1beta1().compositePodGroups().inNamespace("training");
    CompositePodGroup created = groups.resource(compositePodGroup()).create();
    var scheduled = new ConditionBuilder()
        .withType("CompositePodGroupInitiallyScheduled")
        .withStatus("True")
        .withReason("Scheduled")
        .withMessage("The group has been scheduled")
        .withLastTransitionTime("2026-12-18T00:00:00Z")
        .build();
    CompositePodGroup withStatus = new CompositePodGroupBuilder(created)
        .withNewStatus().withConditions(scheduled).endStatus()
        .build();

    CompositePodGroup result = groups.resource(withStatus).status().patch();

    assertThat(server.getLastRequest().getPath())
        .isEqualTo("/apis/scheduling.k8s.io/v1beta1/namespaces/training/compositepodgroups/workers/status");
    assertThat(result.getStatus().getConditions()).containsExactly(scheduled);
  }

  @Test
  @DisplayName("scheduling().v1beta1().workloads() manages namespaced scheduling.k8s.io/v1beta1 Workloads")
  void workloads() throws InterruptedException {
    // Given
    client.scheduling().v1beta1().workloads().inNamespace("ns").resource(new WorkloadBuilder()
        .withNewMetadata().withName("training").endMetadata()
        .withNewSpec().endSpec()
        .build()).create();

    // When
    final Workload result = client.scheduling().v1beta1().workloads().inNamespace("ns").withName("training").get();

    // Then
    assertThat(server.getLastRequest().getPath())
        .isEqualTo("/apis/scheduling.k8s.io/v1beta1/namespaces/ns/workloads/training");
    assertThat(result).hasFieldOrPropertyWithValue("apiVersion", "scheduling.k8s.io/v1beta1");
    assertThat(client.scheduling().v1beta1().workloads().inAnyNamespace().list().getItems()).hasSize(1);
  }

  private static CompositePodGroup compositePodGroup() {
    return new CompositePodGroupBuilder()
        .withNewMetadata().withName("workers").endMetadata()
        .withNewSpec()
        .withPriorityClassName("high")
        .withNewWorkloadRef().withTemplateName("workers").withWorkloadName("workload").endWorkloadRef()
        .withNewSchedulingPolicy().withNewBasic().endBasic().endSchedulingPolicy()
        .endSpec()
        .build();
  }
}
