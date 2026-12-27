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
package io.fabric8.kubernetes.client.extended.leaderelection;

import io.fabric8.kubernetes.api.model.StatusBuilder;
import io.fabric8.kubernetes.client.Config;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientException;
import io.fabric8.kubernetes.client.NamespacedKubernetesClient;
import io.fabric8.kubernetes.client.RequestConfig;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.LeaderElectionRecord;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.Lock;
import io.fabric8.kubernetes.client.utils.Utils;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.net.HttpURLConnection;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.LongSupplier;

import static io.fabric8.kubernetes.client.extended.leaderelection.LeaderElector.jitter;
import static io.fabric8.kubernetes.client.extended.leaderelection.LeaderElector.loop;
import static io.fabric8.kubernetes.client.extended.leaderelection.LeaderElector.now;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * The elector runs on a {@link ManualClock} and a {@link ManualScheduler}: nothing here waits for real time to pass.
 * The test runs each pass of the acquire and renew loops itself, and a stalled lock request moves the clock instead
 * of sleeping.
 */
class LeaderElectorTest {

  private ManualClock clock;
  private ManualScheduler scheduler;

  @BeforeEach
  void setUp() {
    clock = new ManualClock();
    scheduler = new ManualScheduler(clock);
  }

  @Test
  @DisplayName("Stops leading as soon as a renewal request that stalled past the renew deadline returns, bounding every lock request by the time left")
  void runShouldAbortAfterRenewDeadlineExpired() {
    // Given
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(1000));
    when(lec.isReleaseOnCancel()).thenReturn(true);
    final Lock mockedLock = lec.getLock();
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    final AtomicInteger renewalCount = new AtomicInteger();
    final AtomicInteger releaseCount = new AtomicInteger();
    doAnswer(invocation -> {
      final LeaderElectionRecord electionRecord = invocation.getArgument(1);
      if (electionRecord.getHolderIdentity() == null) {
        releaseCount.incrementAndGet();
        return null;
      }
      if (renewalCount.incrementAndGet() == 2) {
        // a stalled request that outlives the remaining renew deadline
        clock.advance(Duration.ofMillis(1000));
        throw new KubernetesClientException("renewal request stalled");
      }
      return null;
    }).when(mockedLock).update(any(), any());
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    final AtomicLong stoppedLeadingAtMillis = recordStopLeadingTime(callbacks);
    final CompletableFuture<?> future = newLeaderElector(kubernetesClient, lec).start();
    scheduler.runNextPass(); // acquires at 0 ms
    scheduler.runNextPass(); // renews at 0 ms
    // When
    scheduler.runNextPass(); // renews at 10 ms, the update stalls until 1010 ms
    // Then
    assertThat(future).isDone();
    assertThat(stoppedLeadingAtMillis).hasValue(1010L);
    // each bounded lock request - the renewal GETs and updates, then the release - gets half the time left
    final ArgumentCaptor<RequestConfig> requestConfigCaptor = ArgumentCaptor.forClass(RequestConfig.class);
    verify(kubernetesClient, times(6)).newClient(requestConfigCaptor.capture());
    assertThat(requestConfigCaptor.getAllValues())
        .extracting(RequestConfig::getRequestTimeout)
        .containsExactly(500, 500, 495, 495, 500, 500);
    assertThat(requestConfigCaptor.getAllValues())
        .extracting(RequestConfig::getRequestRetryBackoffLimit)
        .containsOnly(0);
    assertThat(releaseCount).hasValue(1);
    verify(mockedLock, times(4)).get(any());
    verify(mockedLock, times(1)).create(any(), any());
    verify(mockedLock, times(3)).update(any(), any());
    verify(callbacks, times(1)).onNewLeader("1337");
    verify(callbacks, times(1)).onStartLeading();
    verify(callbacks, times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Caps renewal requests to a configured request timeout")
  void renewalRequestRespectsConfiguredTimeout() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofSeconds(60));
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    kubernetesClient.getConfiguration().setRequestTimeout(100);

    final RequestConfig renewalRequestConfig = captureRenewalRequestConfig(kubernetesClient, lec);

    assertThat(renewalRequestConfig.getRequestTimeout()).isEqualTo(100);
  }

  @Test
  @DisplayName("Derives renewal timeout from the remaining deadline when configured timeout is zero")
  void zeroRequestTimeoutAndImpersonationArePreservedForRenewals() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofSeconds(60));
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    final Config configuration = kubernetesClient.getConfiguration();
    configuration.setRequestTimeout(0);
    configuration.setImpersonateUsername("renewal-user");
    configuration.setImpersonateGroups("renewal-group", "other-group");
    configuration.setImpersonateExtras(Map.of("example.com/scope", List.of("renewal")));

    final RequestConfig renewalRequestConfig = captureRenewalRequestConfig(kubernetesClient, lec);

    // half of the 60 s left before the renew deadline
    assertThat(renewalRequestConfig.getRequestTimeout()).isEqualTo(30_000);
    assertThat(renewalRequestConfig.getImpersonateUsername()).isEqualTo("renewal-user");
    assertThat(renewalRequestConfig.getImpersonateGroups()).containsExactly("renewal-group", "other-group");
    assertThat(renewalRequestConfig.getImpersonateExtras()).containsEntry("example.com/scope", List.of("renewal"));
  }

  @Test
  @DisplayName("Does not renew after a lock GET returns past the renew deadline")
  void lateGetDoesNotContinueRenewal() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      clock.advance(Duration.ofMillis(300));
      final ZonedDateTime now = now();
      return new LeaderElectionRecord("other", Duration.ofSeconds(2), now, now, 0);
    }).when(mockedLock).get(any());
    final LeaderElector elector = newLeaderElector(mockKubernetesClient(), lec);

    assertFalse(elector.tryAcquireOrRenew(clock.getAsLong() + TimeUnit.MILLISECONDS.toNanos(200)));

    verify(mockedLock, never()).create(any(), any());
    verify(lec.getLeaderCallbacks(), never()).onNewLeader("other");
  }

  @Test
  @DisplayName("Does not continue renewal after a lock CREATE returns past the renew deadline")
  void lateCreateDoesNotContinueRenewal() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> null).when(mockedLock).get(any());
    doAnswer(invocation -> {
      clock.advance(Duration.ofMillis(300));
      return null;
    }).when(mockedLock).create(any(), any());
    final LeaderElector elector = newLeaderElector(mockKubernetesClient(), lec);

    assertFalse(elector.tryAcquireOrRenew(clock.getAsLong() + TimeUnit.MILLISECONDS.toNanos(200)));

    verify(mockedLock, times(1)).create(any(), any());
    verify(lec.getLeaderCallbacks(), never()).onStartLeading();
    verify(lec.getLeaderCallbacks(), never()).onNewLeader("1337");
  }

  @Test
  @DisplayName("Does not count a renewal as successful when its lock UPDATE returns past the renew deadline")
  void lateUpdateDoesNotContinueRenewal() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    final ZonedDateTime renewedAt = now();
    doAnswer(invocation -> new LeaderElectionRecord("1337", Duration.ofSeconds(2), renewedAt, renewedAt, 0))
        .when(mockedLock).get(any());
    doAnswer(invocation -> {
      clock.advance(Duration.ofMillis(300));
      return null;
    }).when(mockedLock).update(any(), any());
    final LeaderElector elector = newLeaderElector(mockKubernetesClient(), lec);

    assertFalse(elector.tryAcquireOrRenew(clock.getAsLong() + TimeUnit.MILLISECONDS.toNanos(200)));

    verify(mockedLock, times(1)).update(any(), any());
    verify(lec.getLeaderCallbacks(), never()).onStartLeading();
    verify(lec.getLeaderCallbacks(), never()).onNewLeader("1337");
  }

  @Test
  @DisplayName("Checks the renew deadline when the retry period is longer than the remaining time")
  void retryDelayIsCappedByRemainingDeadline() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(250));
    when(lec.getRetryPeriod()).thenReturn(Duration.ofSeconds(5));
    when(lec.isReleaseOnCancel()).thenReturn(false);
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      throw new KubernetesClientException("renewal failed");
    }).when(mockedLock).update(any(), any());
    final AtomicLong stoppedLeadingAtMillis = recordStopLeadingTime(lec.getLeaderCallbacks());

    final CompletableFuture<?> future = newLeaderElector(mockKubernetesClient(), lec).start();
    scheduler.runUntilStopped();

    assertThat(future).isDone();
    // the renewal at 0 ms fails; the next check comes at the 250 ms deadline, not after the 5 s retry period
    assertThat(stoppedLeadingAtMillis).hasValue(250L);
    verify(mockedLock, times(1)).update(any(), any());
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Still stops leading when the bounded release GET stalls")
  void stalledReleaseGetDoesNotBlockLeadershipStopPastItsDeadline() {
    final AtomicReference<LeaderElectionRecord> activeRecord = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeRecord);
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(200));
    when(lec.isReleaseOnCancel()).thenReturn(true);
    final Lock mockedLock = lec.getLock();
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    final AtomicInteger getCount = new AtomicInteger();
    final AtomicInteger releaseUpdateCount = new AtomicInteger();
    doAnswer(invocation -> {
      if (getCount.incrementAndGet() == 3) {
        // the release GET stalls past the release deadline
        clock.advance(Duration.ofMillis(400));
      }
      return getCount.get() == 1 ? null : activeRecord.get();
    }).when(mockedLock).get(any());
    doAnswer(invocation -> {
      final LeaderElectionRecord electionRecord = invocation.getArgument(1);
      if (electionRecord.getHolderIdentity() == null) {
        releaseUpdateCount.incrementAndGet();
        return null;
      }
      clock.advance(Duration.ofMillis(400));
      throw new KubernetesClientException("renewal request stalled");
    }).when(mockedLock).update(any(), any());

    final CompletableFuture<?> future = newLeaderElector(kubernetesClient, lec).start();
    scheduler.runUntilStopped();

    assertThat(future).isDone();
    // the stalled release GET is the last derived client and is bounded by the 200 ms release deadline
    final ArgumentCaptor<RequestConfig> requestConfigCaptor = ArgumentCaptor.forClass(RequestConfig.class);
    verify(kubernetesClient, times(3)).newClient(requestConfigCaptor.capture());
    assertThat(requestConfigCaptor.getValue().getRequestTimeout()).isEqualTo(100);
    assertThat(releaseUpdateCount).hasValue(0);
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Stops leading in the renewal pass whose lock call succeeds past the renew deadline, without resetting the deadline")
  void lateSuccessfulRenewalDoesNotResetDeadline() {
    // Given
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(200));
    final Lock mockedLock = lec.getLock();
    doNothing().doAnswer(invocation -> {
      // a late successful response from a lock implementation that does not honor the client timeout
      clock.advance(Duration.ofMillis(300));
      return null;
    }).when(mockedLock).update(any(), any());
    final AtomicLong stoppedLeadingAtMillis = recordStopLeadingTime(lec.getLeaderCallbacks());
    final CompletableFuture<?> future = newLeaderElector(mockKubernetesClient(), lec).start();
    scheduler.runNextPass(); // acquires at 0 ms
    scheduler.runNextPass(); // renews at 0 ms
    // When
    scheduler.runNextPass(); // renews at 10 ms, the update returns successfully at 310 ms
    // Then
    assertThat(future).isDone();
    assertThat(stoppedLeadingAtMillis).hasValue(310L);
    verify(mockedLock, times(2)).update(any(), any());
    verify(lec.getLeaderCallbacks(), times(1)).onStartLeading();
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Stops leading in the renewal pass that re-acquired the lock when its leader callbacks run past the renew deadline")
  void slowLeaderCallbackDuringRenewalStopsLeadingInThatPass() {
    // Given
    final AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(200));
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      activeLer.set(invocation.getArgument(1, LeaderElectionRecord.class));
      return null;
    }).when(mockedLock).update(any(), any());
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    final AtomicInteger startLeadingCount = new AtomicInteger();
    doAnswer(invocation -> {
      if (startLeadingCount.incrementAndGet() == 2) {
        // a slow callback when leadership is re-acquired, e.g. one that starts the leader's work synchronously
        clock.advance(Duration.ofMillis(300));
      }
      return null;
    }).when(callbacks).onStartLeading();
    final AtomicLong stoppedLeadingAtMillis = new AtomicLong(-1);
    doAnswer(invocation -> {
      stoppedLeadingAtMillis.set(clock.elapsedMillis());
      return null;
    }).when(callbacks).onStopLeading();
    final LeaderElector leaderElector = newLeaderElector(mockKubernetesClient(), lec);
    final CompletableFuture<?> future = leaderElector.start();
    scheduler.runNextPass(); // acquires at 0 ms
    scheduler.runNextPass(); // renews at 0 ms
    assertTrue(leaderElector.release()); // stops leading at 0 ms, the elector keeps running
    // When
    scheduler.runNextPass(); // re-acquires at 10 ms, onStartLeading returns at 310 ms
    // Then
    assertThat(future).isDone();
    verify(callbacks, times(2)).onStartLeading();
    verify(callbacks, times(2)).onStopLeading();
    assertThat(stoppedLeadingAtMillis).hasValue(310L);
  }

  @Test
  @DisplayName("Restarts the renew window from the start of a slow successful renewal, not from its return")
  void slowSuccessfulRenewalDoesNotExtendTheDeadlinePastItsStart() {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(1000));
    final Lock mockedLock = lec.getLock();
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    final AtomicInteger renewalCount = new AtomicInteger();
    doAnswer(invocation -> {
      if (renewalCount.incrementAndGet() == 1) {
        // a renewal that starts at 0 ms and is slow, but still completes within the deadline
        clock.advance(Duration.ofMillis(600));
        return null;
      }
      throw new KubernetesClientException("renewal failed");
    }).when(mockedLock).update(any(), any());
    final AtomicLong stoppedLeadingAtMillis = recordStopLeadingTime(callbacks);

    final CompletableFuture<?> future = newLeaderElector(mockKubernetesClient(), lec).start();
    scheduler.runUntilStopped();

    assertThat(future).isDone();
    // leadership ends at the start of the slow renewal plus the renew deadline (not 600 + 1000 ms), leaving
    // the leaseDuration - renewDeadline margin intact for other candidates to take over
    assertThat(stoppedLeadingAtMillis).hasValue(1000L);
    verify(callbacks, times(1)).onStartLeading();
    verify(callbacks, times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Anchors the first renew window to the start of a slow successful acquisition")
  void slowAcquisitionDoesNotExtendTheFirstRenewDeadline() {
    final AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(1000));
    final Lock mockedLock = lec.getLock();
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    doAnswer(invocation -> {
      // an acquisition that starts at 0 ms and is slow, but still succeeds
      clock.advance(Duration.ofMillis(600));
      activeLer.set(invocation.getArgument(1, LeaderElectionRecord.class));
      return null;
    }).when(mockedLock).create(any(), any());
    doAnswer(invocation -> {
      throw new KubernetesClientException("renewal failed");
    }).when(mockedLock).update(any(), any());
    final AtomicLong stoppedLeadingAtMillis = recordStopLeadingTime(callbacks);

    final CompletableFuture<?> future = newLeaderElector(mockKubernetesClient(), lec).start();
    scheduler.runUntilStopped();

    assertThat(future).isDone();
    // leadership ends at the start of the acquisition plus the renew deadline, not at 600 + 1000 ms
    assertThat(stoppedLeadingAtMillis).hasValue(1000L);
    verify(mockedLock, Mockito.atLeast(1)).update(any(), any());
    verify(callbacks, times(1)).onStartLeading();
    verify(callbacks, times(1)).onStopLeading();
  }

  @Test
  @DisplayName("run() keeps renewing through a failed renewal until its thread is interrupted, then stops leading; it runs only once")
  void runShouldEndlesslyRun() throws Exception {
    // Given
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    doNothing().doThrow(new KubernetesClientException("Exception won't affect execution")).doNothing()
        .when(mockedLock).update(any(), any());
    final LeaderElector le = newLeaderElector(mockKubernetesClient(), lec);
    final Thread runner = new Thread(le::run, "leader-elector-run");
    runner.start();
    // run() parks on the future that start() returns, after start() wired the loops: wait for that before
    // running passes. No timer is involved, the thread gets there on its own.
    Awaitility.await().atMost(10, TimeUnit.SECONDS).pollInterval(Duration.ofMillis(1))
        .until(() -> runner.getState() == Thread.State.WAITING);
    scheduler.runNextPass(); // acquires
    for (int renewal = 0; renewal < 4; renewal++) {
      scheduler.runNextPass(); // renews: succeeds, fails, succeeds, succeeds
    }
    // Then
    verify(mockedLock, times(5)).get(any());
    verify(mockedLock, times(1)).create(any(), any());
    verify(mockedLock, times(4)).update(any(), any());
    verify(lec.getLeaderCallbacks(), times(1)).onNewLeader(eq("1337"));
    verify(lec.getLeaderCallbacks(), times(1)).onStartLeading();
    verify(lec.getLeaderCallbacks(), never()).onStopLeading();
    // should not run a second time
    assertThrows(IllegalStateException.class, le::run);

    // When
    runner.interrupt();
    runner.join(TimeUnit.SECONDS.toMillis(10));
    // Then
    assertThat(runner.isAlive()).isFalse();
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Cancelling the elector releases the lock, so a new elector acquires it with a leader transition")
  void shouldReleaseWhenCanceled() {
    // Given
    AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    final Lock mockedLock = lec.getLock();
    when(lec.isReleaseOnCancel()).thenReturn(true);
    doAnswer(invocation -> {
      LeaderElectionRecord leaderRecord = invocation.getArgument(1, LeaderElectionRecord.class);
      activeLer.set(leaderRecord);
      return null;
    }).when(mockedLock).update(any(), any());
    LeaderElector leaderElector = newLeaderElector(mockKubernetesClient(), lec);
    CompletableFuture<?> started = leaderElector.start();
    scheduler.runNextPass(); // acquires
    scheduler.runNextPass(); // renews

    // When
    started.cancel(true);

    // Then
    assertEquals(0, activeLer.get().getLeaderTransitions());
    assertNull(activeLer.get().getHolderIdentity());

    // create a new elector, they are no good after a single use
    leaderElector = newLeaderElector(mockKubernetesClient(), lec);
    // the leader is now empty/null, we should be able to re-acquire
    assertTrue(leaderElector.tryAcquireOrRenew());

    // there should be a transition
    assertEquals(1, activeLer.get().getLeaderTransitions());
  }

  @Test
  @DisplayName("Cancelling the elector stops leading even when the release finds the lock already taken (409)")
  void shouldStopOnReleaseWhenCanceled() {
    // Given
    AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    final Lock mockedLock = lec.getLock();
    when(lec.isReleaseOnCancel()).thenReturn(true);
    AtomicInteger count = new AtomicInteger();
    doAnswer(invocation -> {
      if (count.addAndGet(1) == 2) {
        // simulate that we've already lost election
        throw new KubernetesClientException(new StatusBuilder().withCode(HttpURLConnection.HTTP_CONFLICT).build());
      }
      LeaderElectionRecord leaderRecord = invocation.getArgument(1, LeaderElectionRecord.class);
      activeLer.set(leaderRecord);
      return null;
    }).when(mockedLock).update(any(), any());
    LeaderElector leaderElector = newLeaderElector(mockKubernetesClient(), lec);
    CompletableFuture<?> started = leaderElector.start();
    scheduler.runNextPass(); // acquires
    scheduler.runNextPass(); // renews

    // When
    started.cancel(true);

    // Then
    verify(mockedLock, times(2)).update(any(), any());
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("release() stops leading, and an elector that wasn't cancelled acquires the lock again on its next pass")
  void shouldRelease() {
    // Given
    AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      LeaderElectionRecord leaderRecord = invocation.getArgument(1, LeaderElectionRecord.class);
      activeLer.set(leaderRecord);
      return null;
    }).when(mockedLock).update(any(), any());
    LeaderElector leaderElector = newLeaderElector(mockKubernetesClient(), lec);
    CompletableFuture<?> started = leaderElector.start();
    scheduler.runNextPass(); // acquires
    scheduler.runNextPass(); // renews
    verify(lec.getLeaderCallbacks(), times(1)).onStartLeading();

    // When
    assertTrue(leaderElector.release());

    // Then
    // ensure that release cause us to stop leading
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
    // we haven't stopped, so we'll re-acquire
    scheduler.runNextPass();
    verify(lec.getLeaderCallbacks(), times(2)).onStartLeading();

    started.cancel(true);
  }

  @Test
  void isLeaderAndIsLeaderShouldReturnTrue() {
    // Given
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class, Answers.RETURNS_DEEP_STUBS);
    when(lec.getLock().identity()).thenReturn("1337");
    final LeaderElectionRecord ler = mock(LeaderElectionRecord.class);
    when(ler.getHolderIdentity()).thenReturn("1337");
    // When
    final boolean result = new LeaderElector(mock(NamespacedKubernetesClient.class), lec, Runnable::run).isLeader(ler);
    // Then
    assertTrue(result);
  }

  @Test
  void isLeaderTrueEmptyIdentity() {
    // Given
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class, Answers.RETURNS_DEEP_STUBS);
    when(lec.getLock().identity()).thenReturn("1337");
    when(lec.getLeaseDuration()).thenReturn(Duration.ofMinutes(59L));
    final LeaderElectionRecord ler = mock(LeaderElectionRecord.class);
    when(ler.getRenewTime()).thenReturn(ZonedDateTime.now(ZoneOffset.UTC));
    // When
    final boolean result = new LeaderElector(mock(NamespacedKubernetesClient.class), lec, Runnable::run).canBecomeLeader(ler);
    // Then
    assertTrue(result);
  }

  @Test
  void isLeaderAndIsNotLeaderShouldReturnFalse() {
    // Given
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class, Answers.RETURNS_DEEP_STUBS);
    when(lec.getLock().identity()).thenReturn("313373");
    final LeaderElectionRecord ler = mock(LeaderElectionRecord.class);
    when(ler.getHolderIdentity()).thenReturn("1337");
    // When
    final boolean result = new LeaderElector(mock(NamespacedKubernetesClient.class), lec, Runnable::run).isLeader(ler);
    // Then
    assertFalse(result);
  }

  @Test
  void canBecomeLeaderAndDifferentLeaderWithExpiredLockShouldReturnTrue() {
    // Given
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class);
    when(lec.getLeaseDuration()).thenReturn(Duration.ofMinutes(59L));
    final LeaderElectionRecord ler = mock(LeaderElectionRecord.class);
    when(ler.getHolderIdentity()).thenReturn("someone");
    when(ler.getRenewTime()).thenReturn(ZonedDateTime.now(ZoneOffset.UTC).minusHours(1));
    // When
    final boolean result = new LeaderElector(mock(NamespacedKubernetesClient.class), lec, Runnable::run).canBecomeLeader(ler);
    // Then
    assertTrue(result);
  }

  @Test
  void canBecomeLeaderAndDifferentLeaderWithActiveLockShouldReturnFalse() {
    // Given
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class);
    final LeaderElectionRecord ler = mock(LeaderElectionRecord.class);
    when(ler.getLeaseDuration()).thenReturn(Duration.ofHours(1L));
    when(ler.getHolderIdentity()).thenReturn("someone");
    when(ler.getRenewTime()).thenReturn(ZonedDateTime.now(ZoneOffset.UTC));
    // When
    final boolean result = new LeaderElector(mock(NamespacedKubernetesClient.class), lec, Runnable::run).canBecomeLeader(ler);
    // Then
    assertFalse(result);
  }

  @Test
  void canBecomeLeaderRecordDurationDiffersFromConfig() {
    // Given
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class);
    when(lec.getLeaseDuration()).thenReturn(Duration.ofHours(1L));
    final LeaderElectionRecord ler = mock(LeaderElectionRecord.class);
    when(ler.getLeaseDuration()).thenReturn(Duration.ofMinutes(15L));
    when(ler.getHolderIdentity()).thenReturn("someone");
    when(ler.getRenewTime()).thenReturn(ZonedDateTime.now(ZoneOffset.UTC).minus(Duration.ofMinutes(20L)));
    // When
    final boolean result = new LeaderElector(mock(NamespacedKubernetesClient.class), lec, Runnable::run).canBecomeLeader(ler);
    // Then - because the duration from the record is used
    assertTrue(result);
  }

  @Test
  @DisplayName("loop() completes once a pass completes it")
  void loopCompletesOk() throws Exception {
    // Given
    final BlockingQueue<Runnable> passes = new LinkedBlockingQueue<>();
    final CompletableFuture<?> cf = loop(completion -> completion.complete(null), () -> 1L, passes::add);
    // the first pass is due at once: this only waits for the shared scheduler thread to hand it to the executor
    final Runnable firstPass = passes.poll(10, TimeUnit.SECONDS);
    assertThat(firstPass).isNotNull();
    // When
    firstPass.run();
    // Then
    assertThat(cf).isCompleted();
  }

  @Test
  @DisplayName("loop() schedules no further pass once cancelled, even after a pass that was already handed to the executor")
  void loopCancel() throws Exception {
    // Given
    final BlockingQueue<Runnable> passes = new LinkedBlockingQueue<>();
    final AtomicInteger passCount = new AtomicInteger();
    final AtomicInteger nextDelayRequests = new AtomicInteger();
    final CompletableFuture<?> cf = loop(completion -> passCount.incrementAndGet(), () -> {
      nextDelayRequests.incrementAndGet();
      return 10L;
    }, passes::add);
    // the first pass is due at once: this only waits for the shared scheduler thread to hand it to the executor
    final Runnable firstPass = passes.poll(10, TimeUnit.SECONDS);
    assertThat(firstPass).isNotNull();
    // the shared scheduler runs one task at a time: once a due-now task scheduled after the hand-over ran, the loop's
    // task that handed the pass over has finished, so the pass's completion handling runs below, on this thread
    Utils.schedule(Runnable::run, () -> {
    }, 0, TimeUnit.MILLISECONDS).get(10, TimeUnit.SECONDS);
    // When
    cf.cancel(true);
    firstPass.run();
    // Then
    assertThat(passCount).hasValue(1);
    // the loop asks for the next delay only to schedule the next pass
    assertThat(nextDelayRequests).hasValue(0);
    assertThat(passes).isEmpty();
  }

  @Test
  @DisplayName("now() returns the current time in UTC")
  void nowShouldReturnZonedTimeInUTC() {
    // Given
    final Instant before = Instant.now();
    // When
    final ZonedDateTime result = now();
    // Then
    final Instant after = Instant.now();
    assertEquals(ZoneOffset.UTC, result.getZone());
    assertThat(result.toInstant()).isBetween(before, after);
  }

  @Test
  @DisplayName("jitter() returns at least the duration and less than the duration plus maxFactor times it")
  void jitterWithPositiveShouldReturnPositiveDouble() {
    // Given
    final Duration test = Duration.of(1, ChronoUnit.SECONDS);
    // When
    final Duration result = jitter(test, 1);
    // Then
    assertThat(result.toMillis()).isGreaterThanOrEqualTo(1000L).isLessThan(2000L);
  }

  @Test
  @DisplayName("jitter() with a non-positive maxFactor jitters by up to the duration itself (maxFactor 1)")
  void jitterWithNegativeShouldReturnDuration() {
    // Given
    final Duration test = Duration.of(1, ChronoUnit.SECONDS);
    // When
    final Duration result = jitter(test, -1);
    // Then
    assertThat(result.toMillis()).isGreaterThanOrEqualTo(1000L).isLessThan(2000L);
  }

  private LeaderElector newLeaderElector(KubernetesClient kubernetesClient, LeaderElectionConfig lec) {
    return new LeaderElector(kubernetesClient, lec, clock, scheduler);
  }

  /**
   * @return the time, in milliseconds on the manual clock, at which the elector called onStopLeading
   */
  private AtomicLong recordStopLeadingTime(LeaderCallbacks callbacks) {
    final AtomicLong stoppedLeadingAtMillis = new AtomicLong(-1);
    doAnswer(invocation -> {
      stoppedLeadingAtMillis.set(clock.elapsedMillis());
      return null;
    }).when(callbacks).onStopLeading();
    return stoppedLeadingAtMillis;
  }

  private LeaderElectionConfig mockLeaderElectionConfiguration() {
    return mockLeaderElectionConfiguration(new AtomicReference<>());
  }

  private LeaderElectionConfig mockLeaderElectionConfiguration(AtomicReference<LeaderElectionRecord> activeLer) {
    final LeaderElectionConfig lec = mock(LeaderElectionConfig.class, Answers.RETURNS_DEEP_STUBS);
    when(lec.getLeaseDuration()).thenReturn(Duration.ofSeconds(2L));
    when(lec.getRenewDeadline()).thenReturn(Duration.ofSeconds(1L));
    when(lec.getRetryPeriod()).thenReturn(Duration.ofMillis(10L));
    final Lock mockedLock = lec.getLock();
    when(mockedLock.identity()).thenReturn("1337");
    when(mockedLock.get(any())).thenReturn(null).thenAnswer(invocation -> activeLer.get());
    doAnswer(invocation -> {
      LeaderElectionRecord leaderRecord = invocation.getArgument(1, LeaderElectionRecord.class);
      activeLer.set(leaderRecord);
      return null;
    }).when(mockedLock).create(any(), any());
    return lec;
  }

  private NamespacedKubernetesClient mockKubernetesClient() {
    final NamespacedKubernetesClient kubernetesClient = mock(NamespacedKubernetesClient.class);
    final NamespacedKubernetesClient requestClient = mock(NamespacedKubernetesClient.class);
    final Config configuration = Config.empty();
    configuration.setRequestTimeout(10_000);
    when(kubernetesClient.getConfiguration()).thenReturn(configuration);
    when(kubernetesClient.newClient(any(RequestConfig.class))).thenReturn(requestClient);
    when(requestClient.adapt(KubernetesClient.class)).thenReturn(requestClient);
    return kubernetesClient;
  }

  private RequestConfig captureRenewalRequestConfig(NamespacedKubernetesClient kubernetesClient,
      LeaderElectionConfig lec) {
    final CompletableFuture<?> future = newLeaderElector(kubernetesClient, lec).start();
    scheduler.runNextPass(); // acquires
    scheduler.runNextPass(); // renews
    future.cancel(true);
    verify(lec.getLock(), times(1)).update(any(), any());
    assertThat(future.isCancelled()).isTrue();
    // the derived clients for the renewal GET and update are the only newClient calls
    final ArgumentCaptor<RequestConfig> requestConfigCaptor = ArgumentCaptor.forClass(RequestConfig.class);
    verify(kubernetesClient, times(2)).newClient(requestConfigCaptor.capture());
    return requestConfigCaptor.getValue();
  }

  /**
   * Stands in for {@link System#nanoTime()}: it only moves when the test, a stubbed lock call or the
   * {@link ManualScheduler} moves it. It starts at an arbitrary offset, as nanoTime does.
   */
  private static final class ManualClock implements LongSupplier {

    private static final long START_NANOS = Duration.ofDays(1).toNanos();

    private final AtomicLong nanos = new AtomicLong(START_NANOS);

    @Override
    public long getAsLong() {
      return nanos.get();
    }

    void advance(Duration duration) {
      nanos.addAndGet(duration.toNanos());
    }

    long elapsedMillis() {
      return TimeUnit.NANOSECONDS.toMillis(nanos.get() - START_NANOS);
    }
  }

  /**
   * Records each loop the elector starts instead of running it on a timer, so the test runs every pass itself, on its
   * own thread. Before a pass it moves the clock by the delay the loop asked for after its previous pass: a fixed delay
   * from the end of that pass. The default {@link LeaderElector#loop} runs at a fixed rate instead, so after a pass
   * that took time it runs the next one sooner; the deadlines these tests assert don't depend on that difference.
   */
  private static final class ManualScheduler implements LeaderElector.Scheduler {

    private static final int MAX_PASSES = 10_000;

    private final ManualClock clock;
    private final List<ManualLoop> loops = new CopyOnWriteArrayList<>();

    private ManualScheduler(ManualClock clock) {
      this.clock = clock;
    }

    @Override
    public CompletableFuture<Void> loop(Consumer<CompletableFuture<?>> pass, LongSupplier nextDelayMillis) {
      final ManualLoop loop = new ManualLoop(pass, nextDelayMillis);
      loops.add(loop);
      return loop.completion;
    }

    /** Runs the next pass of the latest loop that is still running: the acquire loop, then the renew loop. */
    void runNextPass() {
      final ManualLoop loop = runningLoop();
      assertThat(loop).as("a running loop").isNotNull();
      loop.runNextPass(clock);
    }

    /** Runs passes until no loop is running, that is until the elector stopped. */
    void runUntilStopped() {
      for (int pass = 0; pass < MAX_PASSES && runningLoop() != null; pass++) {
        runNextPass();
      }
      assertThat(runningLoop()).as("a loop still running after " + MAX_PASSES + " passes").isNull();
    }

    private ManualLoop runningLoop() {
      for (int i = loops.size() - 1; i >= 0; i--) {
        if (!loops.get(i).completion.isDone()) {
          return loops.get(i);
        }
      }
      return null;
    }
  }

  private static final class ManualLoop {

    private final Consumer<CompletableFuture<?>> pass;
    private final LongSupplier nextDelayMillis;
    private final CompletableFuture<Void> completion = new CompletableFuture<>();
    private final List<Long> delaysMillis = new ArrayList<>();

    private ManualLoop(Consumer<CompletableFuture<?>> pass, LongSupplier nextDelayMillis) {
      this.pass = pass;
      this.nextDelayMillis = nextDelayMillis;
    }

    private void runNextPass(ManualClock clock) {
      if (!delaysMillis.isEmpty()) {
        clock.advance(Duration.ofMillis(delaysMillis.get(delaysMillis.size() - 1)));
      }
      try {
        pass.accept(completion);
      } catch (RuntimeException e) {
        // as the default loop does when a pass throws
        completion.completeExceptionally(e);
      }
      if (!completion.isDone()) {
        delaysMillis.add(nextDelayMillis.getAsLong());
      }
    }
  }
}
