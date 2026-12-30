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

import io.fabric8.kubernetes.api.model.ConfigMap;
import io.fabric8.kubernetes.api.model.ConfigMapBuilder;
import io.fabric8.kubernetes.api.model.ListOptionsBuilder;
import io.fabric8.kubernetes.api.model.Pod;
import io.fabric8.kubernetes.api.model.PodBuilder;
import io.fabric8.kubernetes.client.ConfigBuilder;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientBuilder;
import io.fabric8.kubernetes.client.Watch;
import io.fabric8.kubernetes.client.Watcher;
import io.fabric8.kubernetes.client.WatcherException;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.fabric8.kubernetes.client.dsl.base.PatchContext;
import io.fabric8.kubernetes.client.dsl.base.PatchType;
import io.fabric8.kubernetes.client.http.BasicBuilder;
import io.fabric8.kubernetes.client.http.HttpRequest;
import io.fabric8.kubernetes.client.http.Interceptor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WatchIT {

  KubernetesClient client;

  private static final Logger logger = LoggerFactory.getLogger(WatchIT.class);

  @Test
  void testWatch() throws InterruptedException {
    Pod pod1 = new PodBuilder()
        .withNewMetadata().withName("sample-watch-pod").endMetadata()
        .withNewSpec()
        .addNewContainer().withName("nginx").withImage("nginx").endContainer()
        .endSpec()
        .build();

    client.pods().create(pod1);

    final CountDownLatch eventLatch = new CountDownLatch(1);
    final CountDownLatch modifyLatch = new CountDownLatch(1);
    final CountDownLatch closeLatch = new CountDownLatch(1);
    Watch watch = client.pods().withName("sample-watch-pod").watch(new Watcher<Pod>() {
      @Override
      public void eventReceived(Action action, Pod pod) {
        eventLatch.countDown();

        if (action.equals(Action.MODIFIED))
          modifyLatch.countDown();
        logger.info("Action : {} Pod name : {}", action.name(), pod.getMetadata().getName());
      }

      @Override
      public void onClose(WatcherException cause) {

      }

      @Override
      public void onClose() {
        closeLatch.countDown();
        logger.info("watch closed...");
      }
    });

    client.pods()

        .withName("sample-watch-pod")
        .patch(PatchContext.of(PatchType.STRATEGIC_MERGE), new PodBuilder()
            .withNewMetadata()
            .addToLabels("foo", "bar")
            .endMetadata()
            .build());

    assertTrue(eventLatch.await(10, TimeUnit.SECONDS));
    assertTrue(modifyLatch.await(10, TimeUnit.SECONDS));
    watch.close();
    assertTrue(closeLatch.await(30, TimeUnit.SECONDS));
  }

  @Test
  @DisplayName("Watch callbacks remain serialized across a reconnect")
  void testWatchFailureHandling() {
    String name = "sample-configmap-watch";
    Resource<ConfigMap> configMap = client.configMaps().withName(name);
    ConfigMap created = configMap.create(new ConfigMapBuilder().withNewMetadata().withName(name).endMetadata().build());

    var options = new ListOptionsBuilder()
        .withResourceVersion(created.getMetadata().getResourceVersion())
        .withTimeoutSeconds(1L)
        .build();
    var processingFirst = new AtomicBoolean();
    var releaseFirst = new CompletableFuture<Void>();
    var reconnectStarted = new CompletableFuture<Void>();
    var secondAfterFirst = new CompletableFuture<Boolean>();
    var closed = new CompletableFuture<Void>();

    // Only the watch uses this client. Observe its next request while the first callback is still running.
    var interceptor = new Interceptor() {
      @Override
      public void before(BasicBuilder builder, HttpRequest request, RequestTags tags) {
        if (processingFirst.get()) {
          reconnectStarted.complete(null);
        }
      }
    };
    var watcher = new Watcher<ConfigMap>() {
      @Override
      public void eventReceived(Action action, ConfigMap resource) {
        if (action != Action.MODIFIED) {
          return;
        }
        String value = resource.getMetadata().getLabels().get("foo");
        if ("first".equals(value)) {
          processingFirst.set(true);
          releaseFirst.join();
          processingFirst.set(false);
        } else if ("second".equals(value)) {
          secondAfterFirst.complete(!processingFirst.get());
        }
      }

      @Override
      public void onClose(WatcherException cause) {
        closed.completeExceptionally(cause);
      }

      @Override
      public void onClose() {
        closed.complete(null);
      }
    };

    var watchConfig = new ConfigBuilder(client.getConfiguration()).withWatchReconnectInterval(0).build();
    try (var watchClient = new KubernetesClientBuilder().withConfig(watchConfig)
        .withHttpClientBuilderConsumer(b -> b.addOrReplaceInterceptor("watch", interceptor)).build()) {
      try (Watch watch = watchClient.resource(created).watch(options, watcher)) {
        try {
          patchLabel(configMap, "first");
          assertThat(reconnectStarted).as("reconnect during the first callback")
              .succeedsWithin(10, TimeUnit.SECONDS);
          patchLabel(configMap, "second");
        } finally {
          releaseFirst.complete(null);
        }
        assertThat(secondAfterFirst).as("second callback ran after the first finished")
            .succeedsWithin(10, TimeUnit.SECONDS).isEqualTo(true);
      }
      assertThat(closed).succeedsWithin(10, TimeUnit.SECONDS);
    }
  }

  private static void patchLabel(Resource<ConfigMap> configMap, String value) {
    configMap.patch(PatchContext.of(PatchType.STRATEGIC_MERGE), new ConfigMapBuilder()
        .withNewMetadata()
        .addToLabels("foo", value)
        .endMetadata()
        .build());
  }
}
