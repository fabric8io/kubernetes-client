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
package io.fabric8.kuberay.test;

import io.fabric8.kuberay.api.model.v1.RayClusterBuilder;
import io.fabric8.kuberay.api.model.v1.RayJob;
import io.fabric8.kuberay.api.model.v1.RayJobBuilder;
import io.fabric8.kuberay.api.model.v1.RayServiceBuilder;
import io.fabric8.kuberay.client.KubeRayClient;
import io.fabric8.kubernetes.api.model.PodTemplateSpecBuilder;
import io.fabric8.kubernetes.client.Watch;
import io.fabric8.kubernetes.client.Watcher;
import io.fabric8.kubernetes.client.WatcherException;
import io.fabric8.kubernetes.client.server.mock.EnableKubernetesMockClient;
import io.fabric8.kubernetes.client.server.mock.KubernetesMockServer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

@EnableKubernetesMockClient(https = false, crud = true)
class KubeRayClientTest {
  KubeRayClient client;
  KubernetesMockServer server;

  @Test
  @DisplayName("RayCluster listings use the ray.io/v1 endpoint and only include clusters in the requested namespace")
  void listClusters() throws InterruptedException {
    var cluster = new RayClusterBuilder()
        .withNewMetadata().withName("training").endMetadata()
        .withNewSpec().withRayVersion("2.50.0").endSpec()
        .build();
    client.rayClusters().inNamespace("team-a").resource(cluster).create();
    client.rayClusters().inNamespace("team-b").resource(cluster).create();

    var clusters = client.rayClusters().inNamespace("team-a").list();

    assertThat(server.getLastRequest().getPath()).isEqualTo("/apis/ray.io/v1/namespaces/team-a/rayclusters");
    assertThat(clusters.getItems()).singleElement().satisfies(item -> {
      assertThat(item.getMetadata().getNamespace()).isEqualTo("team-a");
      assertThat(item.getSpec().getRayVersion()).isEqualTo("2.50.0");
    });
  }

  @Test
  @DisplayName("RayJob creation and retrieval preserve the entrypoint and the Kubernetes submitter pod template")
  void createJob() throws InterruptedException {
    var template = new PodTemplateSpecBuilder()
        .withNewSpec().addNewContainer().withName("submitter").withImage("rayproject/ray:2.50.0").endContainer().endSpec()
        .build();
    var job = new RayJobBuilder()
        .withNewMetadata().withName("train").endMetadata()
        .withNewSpec().withEntrypoint("python train.py").withSubmitterPodTemplate(template).endSpec()
        .build();

    var jobs = client.rayJobs().inNamespace("team-a");
    jobs.resource(job).create();

    assertThat(server.getLastRequest().getPath()).isEqualTo("/apis/ray.io/v1/namespaces/team-a/rayjobs");
    RayJob result = jobs.withName("train").get();
    assertThat(result.getApiVersion()).isEqualTo("ray.io/v1");
    assertThat(result.getKind()).isEqualTo("RayJob");
    assertThat(result.getSpec().getEntrypoint()).isEqualTo("python train.py");
    assertThat(result.getSpec().getSubmitterPodTemplate()).isEqualTo(template);
  }

  @Test
  @DisplayName("A RayJob watch delivers typed status updates")
  void watchJob() throws Exception {
    var jobs = client.rayJobs().inNamespace("team-a");
    jobs.resource(new RayJobBuilder().withNewMetadata().withName("train").endMetadata().build()).create();
    var job = jobs.withName("train");
    var updated = new CompletableFuture<RayJob>();
    try (Watch ignored = job.watch(new Watcher<>() {
      @Override
      public void eventReceived(Action action, RayJob resource) {
        if (action == Action.MODIFIED) {
          updated.complete(resource);
        }
      }

      @Override
      public void onClose(WatcherException cause) {
        updated.completeExceptionally(cause);
      }
    })) {
      job.editStatus(current -> new RayJobBuilder(current).withNewStatus().withJobStatus("RUNNING").endStatus().build());

      assertThat(updated.get(10, TimeUnit.SECONDS).getStatus().getJobStatus()).isEqualTo("RUNNING");
    }
  }

  @Test
  @DisplayName("RayService uses the namespaced rayservices endpoint and can be deleted by name")
  void deleteService() throws InterruptedException {
    var services = client.rayServices().inNamespace("team-a");
    var service = new RayServiceBuilder()
        .withNewMetadata().withName("serve").endMetadata()
        .withNewSpec().withNewRayClusterConfig().withRayVersion("2.50.0").endRayClusterConfig().endSpec()
        .build();

    var created = services.resource(service).create();

    assertThat(server.getLastRequest().getPath()).isEqualTo("/apis/ray.io/v1/namespaces/team-a/rayservices");
    assertThat(created.getSpec().getRayClusterConfig().getRayVersion()).isEqualTo("2.50.0");
    assertThat(services.withName("serve").delete()).hasSize(1);
    assertThat(services.withName("serve").get()).isNull();
  }
}
