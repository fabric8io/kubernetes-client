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

import io.fabric8.kubernetes.api.model.ConfigMapBuilder;
import io.fabric8.kubernetes.api.model.coordination.v1.Lease;
import io.fabric8.kubernetes.api.model.coordination.v1.LeaseBuilder;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.NamespacedKubernetesClient;
import io.fabric8.kubernetes.client.RequestConfigBuilder;
import io.fabric8.kubernetes.client.extended.leaderelection.LeaderCallbacks;
import io.fabric8.kubernetes.client.extended.leaderelection.LeaderElectionConfigBuilder;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.ConfigMapLock;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.LeaseLock;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.Lock;
import io.fabric8.kubernetes.client.server.mock.EnableKubernetesMockClient;
import io.fabric8.kubernetes.client.server.mock.KubernetesMockServer;
import io.fabric8.kubernetes.client.utils.ImpersonatorInterceptor;
import io.fabric8.mockwebserver.http.RecordedRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@EnableKubernetesMockClient(https = false)
class LeaderElectionTest {

  KubernetesMockServer server;
  NamespacedKubernetesClient client;

  @Test
  void singleLeaderConfigMapLockCreateTest() throws Exception {
    // Given
    server.expect()
        .post()
        .withPath("/api/v1/namespaces/namespace/configmaps")
        .andReturn(200, null)
        .once();
    // When - Then
    testAndAssertSingleLeader(client, "lead-config-map",
        new ConfigMapLock("namespace", "name", "lead-config-map"));
  }

  @Test
  void singleLeaderConfigMapLockUpdateTest() throws Exception {
    // Given
    server.expect()
        .get()
        .withPath("/api/v1/namespaces/namespace/configmaps/name")
        .andReturn(200, new ConfigMapBuilder()
            .withNewMetadata()
            .withName("name")
            .withResourceVersion("1")
            .withAnnotations(Collections.singletonMap(
                "control-plane.alpha.kubernetes.io/leader",
                "{\"holderIdentity\": \"not-lead-config-map\", \"leaseDuration\": 100, \"acquireTime\": 0, \"renewTime\": 0}"))
            .endMetadata()
            .build())
        .always();
    server.expect()
        .patch()
        .withPath("/api/v1/namespaces/namespace/configmaps/name")
        .andReturn(200, null)
        .once();
    // When - Then
    testAndAssertSingleLeader(client, "lead-config-map",
        new ConfigMapLock("namespace", "name", "lead-config-map"));
  }

  @Test
  void singleLeaderLeaseLockCreateTest() throws Exception {
    // Given
    server.expect()
        .post()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases")
        .andReturn(200, null)
        .once();
    // When - Then
    testAndAssertSingleLeader(client, "lead-lease",
        new LeaseLock("namespace", "name", "lead-lease"));
  }

  @Test
  void singleLeaderLeaseLockUpdateTest() throws Exception {
    // Given
    server.expect()
        .get()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(200, new LeaseBuilder()
            .withNewMetadata()
            .withResourceVersion("1")
            .endMetadata()
            .withNewSpec()
            .withHolderIdentity("not-lead-lease")
            .withLeaseDurationSeconds(1)
            .withAcquireTime(ZonedDateTime.now().minus(1, ChronoUnit.YEARS))
            .withRenewTime(ZonedDateTime.now().minus(1, ChronoUnit.YEARS))
            .withLeaseTransitions(0)
            .endSpec()
            .build())
        .always();
    server.expect()
        .patch()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(200, null)
        .once();
    // When - Then
    testAndAssertSingleLeader(client, "lead-lease",
        new LeaseLock("namespace", "name", "lead-lease"));
  }

  @Test
  void noDualLeaderOnRestartAfterConflictTest() throws Exception {
    // Simulates a crash-and-restart scenario: the lock still shows our identity as
    // holder, but another node already claimed it (409 on update).
    // onStartLeading() must NOT fire before the update succeeds.
    final String identity = "restarted-node";
    server.expect()
        .get()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(200, new LeaseBuilder()
            .withNewMetadata()
            .withName("name")
            .withResourceVersion("1")
            .endMetadata()
            .withNewSpec()
            .withHolderIdentity(identity)
            .withLeaseDurationSeconds(15)
            .withAcquireTime(ZonedDateTime.now().minusSeconds(10))
            .withRenewTime(ZonedDateTime.now().minusSeconds(5))
            .withLeaseTransitions(0)
            .endSpec()
            .build())
        .always();
    server.expect()
        .patch()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(409, null)
        .always();
    final AtomicBoolean startLeadingCalled = new AtomicBoolean(false);
    final ExecutorService executorService = Executors.newSingleThreadExecutor();
    final Future<?> leaderElectorTask = executorService.submit(() -> assertThrows(InterruptedException.class,
        () -> client.leaderElector()
            .withConfig(new LeaderElectionConfigBuilder()
                .withName("Dual leader prevention test")
                .withLeaseDuration(Duration.ofSeconds(15L))
                .withLock(new LeaseLock("namespace", "name", identity))
                .withRenewDeadline(Duration.ofSeconds(10L))
                .withRetryPeriod(Duration.ofMillis(100L))
                .withLeaderCallbacks(new LeaderCallbacks(
                    () -> startLeadingCalled.set(true),
                    () -> {
                    },
                    newLeader -> {
                    }))
                .build())
            .build()
            .run()));
    await().pollDelay(100, MILLISECONDS).during(600, MILLISECONDS).atMost(2, TimeUnit.SECONDS)
        .until(() -> !startLeadingCalled.get());
    leaderElectorTask.cancel(true);
    executorService.shutdownNow();
    assertTrue(executorService.awaitTermination(10, TimeUnit.SECONDS));
    assertFalse(startLeadingCalled.get(), "onStartLeading() must not be called when lock.update() fails with 409");
  }

  @Test
  @DisplayName("Renewal requests keep the caller's request config impersonation")
  void renewalRequestsKeepCallerImpersonation() throws Exception {
    // Given
    final String identity = "impersonated-leader";
    // the first GET reports an expired lease held by someone else so the elector takes it over;
    // later GETs report our own record so the renew loop takes the renewal path
    server.expect()
        .get()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(200, lease("someone-else", ZonedDateTime.now().minusYears(1)))
        .once();
    server.expect()
        .get()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(200, lease(identity, ZonedDateTime.now()))
        .always();
    server.expect()
        .patch()
        .withPath("/apis/coordination.k8s.io/v1/namespaces/namespace/leases/name")
        .andReturn(200, null)
        .always();
    final CountDownLatch leaderLatch = new CountDownLatch(1);
    final ExecutorService executorService = Executors.newSingleThreadExecutor();
    // When
    final Future<?> leaderElectorTask = executorService.submit(() -> assertThrows(InterruptedException.class,
        () -> client.withRequestConfig(new RequestConfigBuilder().withImpersonateUsername("imposter").build())
            .call(c -> {
              c.leaderElector()
                  .withConfig(new LeaderElectionConfigBuilder()
                      .withName("Impersonated renewal test")
                      .withLeaseDuration(Duration.ofSeconds(15L))
                      .withLock(new LeaseLock("namespace", "name", identity))
                      .withRenewDeadline(Duration.ofSeconds(10L))
                      .withRetryPeriod(Duration.ofMillis(100L))
                      .withLeaderCallbacks(new LeaderCallbacks(
                          leaderLatch::countDown,
                          () -> {
                          },
                          newLeader -> {
                          }))
                      .build())
                  .build()
                  .run();
              return null;
            })));
    assertTrue(leaderLatch.await(10, TimeUnit.SECONDS));
    // Then - the acquisition and at least one renewal GET + PATCH must all be impersonated
    await().atMost(10, TimeUnit.SECONDS).until(() -> server.getRequestCount() >= 4);
    leaderElectorTask.cancel(true);
    executorService.shutdownNow();
    assertTrue(executorService.awaitTermination(10, TimeUnit.SECONDS));
    for (int i = 0; i < 4; i++) {
      final RecordedRequest request = server.takeRequest();
      assertEquals("imposter", request.getHeader(ImpersonatorInterceptor.IMPERSONATE_USER),
          "request " + i + " (" + request.getMethod() + " " + request.getPath() + ") must be impersonated");
    }
  }

  private static Lease lease(String holderIdentity, ZonedDateTime renewTime) {
    return new LeaseBuilder()
        .withNewMetadata()
        .withName("name")
        .withResourceVersion("1")
        .endMetadata()
        .withNewSpec()
        .withHolderIdentity(holderIdentity)
        .withLeaseDurationSeconds(15)
        .withAcquireTime(renewTime)
        .withRenewTime(renewTime)
        .withLeaseTransitions(0)
        .endSpec()
        .build();
  }

  static void testAndAssertSingleLeader(KubernetesClient client, String id, Lock lock) throws Exception {
    // Given
    final CountDownLatch leaderLatch = new CountDownLatch(1);
    final AtomicReference<String> newLeaderRecord = new AtomicReference<>();
    final AtomicReference<String> leaderOnStart = new AtomicReference<>();
    final CountDownLatch stoppedLeading = new CountDownLatch(1);
    final ExecutorService executorService = Executors.newSingleThreadExecutor();
    // When
    final Future<?> leaderElectorTask = executorService.submit(() -> assertThrows(InterruptedException.class,
        () -> client.leaderElector()
            .withConfig(new LeaderElectionConfigBuilder()
                .withName("Integration test leader election configuration")
                .withLeaseDuration(Duration.ofSeconds(15L))
                .withLock(lock)
                .withRenewDeadline(Duration.ofSeconds(10L))
                .withRetryPeriod(Duration.ofSeconds(2L))
                .withLeaderCallbacks(new LeaderCallbacks(
                    () -> {
                      leaderOnStart.set(newLeaderRecord.get());
                      leaderLatch.countDown();
                    },
                    stoppedLeading::countDown,
                    newLeaderRecord::set))
                .build())
            .build()
            .run()));
    // Then
    assertTrue(leaderLatch.await(10, TimeUnit.SECONDS));
    assertEquals(id, leaderOnStart.get());
    assertEquals(0, leaderLatch.getCount());
    leaderElectorTask.cancel(true);
    executorService.shutdownNow();
    assertTrue(executorService.awaitTermination(10, TimeUnit.SECONDS));
    assertTrue(stoppedLeading.await(10, TimeUnit.SECONDS));
  }
}
