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
import io.fabric8.kubernetes.client.utils.CommonThreadPool;
import io.fabric8.kubernetes.client.utils.Utils;
import org.awaitility.Awaitility;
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
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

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
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LeaderElectorTest {

  @Test
  @DisplayName("Stops leading promptly after the renew deadline when a renewal request stalls")
  void runShouldAbortAfterRenewDeadlineExpired() throws Exception {
    // Given
    final long renewDeadlineMillis = 1000L;
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(renewDeadlineMillis));
    when(lec.isReleaseOnCancel()).thenReturn(true);
    final Lock mockedLock = lec.getLock();
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    AtomicInteger updateCount = new AtomicInteger();
    AtomicInteger releaseCount = new AtomicInteger();
    CountDownLatch stalledRenewalStarted = new CountDownLatch(1);
    AtomicLong renewalStartedAtNanos = new AtomicLong();
    AtomicLong stoppedLeadingAtNanos = new AtomicLong();
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    doAnswer(invocation -> {
      final LeaderElectionRecord electionRecord = invocation.getArgument(1);
      if (electionRecord.getHolderIdentity() == null) {
        releaseCount.incrementAndGet();
        return null;
      }
      if (updateCount.getAndIncrement() == 0) {
        renewalStartedAtNanos.set(System.nanoTime());
        return null;
      }
      stalledRenewalStarted.countDown();
      // Simulate a stalled request that outlives the remaining renew deadline
      Thread.sleep(renewDeadlineMillis);
      throw new KubernetesClientException("");
    }).when(mockedLock).update(any(), any());
    doAnswer(invocation -> {
      stoppedLeadingAtNanos.set(System.nanoTime());
      return null;
    }).when(callbacks).onStopLeading();
    // When
    CompletableFuture<?> future = new LeaderElector(kubernetesClient, lec, CommonThreadPool.get())
        .start();

    // Then
    assertThat(stalledRenewalStarted.await(5, TimeUnit.SECONDS))
        .as("a renewal request past the first must have started")
        .isTrue();
    future.get(10, TimeUnit.SECONDS);
    final long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(stoppedLeadingAtNanos.get() - renewalStartedAtNanos.get());
    // Allow for timer and executor scheduling jitter on slower platforms such as Windows.
    assertThat(elapsedMillis).isLessThan(renewDeadlineMillis * 2 + 500);
    // every bounded lock request - renewals and the release - is capped by the remaining deadline
    final ArgumentCaptor<RequestConfig> requestConfigCaptor = ArgumentCaptor.forClass(RequestConfig.class);
    verify(kubernetesClient, atLeast(2)).newClient(requestConfigCaptor.capture());
    assertThat(requestConfigCaptor.getAllValues())
        .isNotEmpty()
        .allSatisfy(requestConfig -> {
          assertThat(requestConfig.getRequestTimeout()).isBetween(1, (int) renewDeadlineMillis / 2 - 1);
          assertThat(requestConfig.getRequestRetryBackoffLimit()).isZero();
        });
    assertThat(releaseCount.get()).isEqualTo(1);
    verify(mockedLock, atLeast(2)).get(any());
    verify(mockedLock, times(1)).create(any(), any());
    verify(mockedLock, atLeast(2)).update(any(), any());
    verify(callbacks, atLeast(1)).onNewLeader("1337");
    verify(callbacks, times(1)).onStartLeading();
    verify(callbacks, times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Caps renewal requests to a configured request timeout")
  void renewalRequestRespectsConfiguredTimeout() throws Exception {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofSeconds(60));
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    kubernetesClient.getConfiguration().setRequestTimeout(100);

    final RequestConfig renewalRequestConfig = captureRenewalRequestConfig(kubernetesClient, lec);

    assertThat(renewalRequestConfig.getRequestTimeout()).isEqualTo(100);
  }

  @Test
  @DisplayName("Derives renewal timeout from the remaining deadline when configured timeout is zero")
  void zeroRequestTimeoutAndImpersonationArePreservedForRenewals() throws Exception {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofSeconds(60));
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    final Config configuration = kubernetesClient.getConfiguration();
    configuration.setRequestTimeout(0);
    configuration.setImpersonateUsername("renewal-user");
    configuration.setImpersonateGroups("renewal-group", "other-group");
    configuration.setImpersonateExtras(Map.of("example.com/scope", List.of("renewal")));

    final RequestConfig renewalRequestConfig = captureRenewalRequestConfig(kubernetesClient, lec);

    assertThat(renewalRequestConfig.getRequestTimeout()).isGreaterThan(Config.DEFAULT_REQUEST_TIMEOUT);
    assertThat(renewalRequestConfig.getImpersonateUsername()).isEqualTo("renewal-user");
    assertThat(renewalRequestConfig.getImpersonateGroups()).containsExactly("renewal-group", "other-group");
    assertThat(renewalRequestConfig.getImpersonateExtras()).containsEntry("example.com/scope", List.of("renewal"));
  }

  @Test
  @DisplayName("Does not renew after a lock GET returns past the renew deadline")
  void lateGetDoesNotContinueRenewal() throws Exception {
    final long renewDeadlineMillis = 200L;
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      Thread.sleep(renewDeadlineMillis + 100);
      final ZonedDateTime now = now();
      return new LeaderElectionRecord("other", Duration.ofSeconds(2), now, now, 0);
    }).when(mockedLock).get(any());
    final LeaderElector elector = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());

    assertFalse(elector.tryAcquireOrRenew(System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(renewDeadlineMillis)));

    verify(mockedLock, never()).create(any(), any());
    verify(lec.getLeaderCallbacks(), never()).onNewLeader("other");
  }

  @Test
  @DisplayName("Does not continue renewal after a lock CREATE returns past the renew deadline")
  void lateCreateDoesNotContinueRenewal() throws Exception {
    final long renewDeadlineMillis = 200L;
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> null).when(mockedLock).get(any());
    doAnswer(invocation -> {
      Thread.sleep(renewDeadlineMillis + 100);
      return null;
    }).when(mockedLock).create(any(), any());
    final LeaderElector elector = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());

    assertFalse(elector.tryAcquireOrRenew(System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(renewDeadlineMillis)));

    verify(mockedLock, times(1)).create(any(), any());
    verify(lec.getLeaderCallbacks(), never()).onStartLeading();
    verify(lec.getLeaderCallbacks(), never()).onNewLeader("1337");
  }

  @Test
  @DisplayName("Checks the renew deadline when the retry period is longer than the remaining time")
  void retryDelayIsCappedByRemainingDeadline() throws Exception {
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(250));
    when(lec.getRetryPeriod()).thenReturn(Duration.ofSeconds(5));
    when(lec.isReleaseOnCancel()).thenReturn(false);
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      throw new KubernetesClientException("renewal failed");
    }).when(mockedLock).update(any(), any());

    final CompletableFuture<?> future = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get()).start();

    future.get(2, TimeUnit.SECONDS);

    verify(mockedLock, atLeast(1)).update(any(), any());
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Still stops leading when the bounded release GET stalls")
  void stalledReleaseGetDoesNotBlockLeadershipStopPastItsDeadline() throws Exception {
    final long renewDeadlineMillis = 200L;
    final AtomicReference<LeaderElectionRecord> activeRecord = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeRecord);
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(renewDeadlineMillis));
    when(lec.isReleaseOnCancel()).thenReturn(true);
    final Lock mockedLock = lec.getLock();
    final NamespacedKubernetesClient kubernetesClient = mockKubernetesClient();
    final AtomicInteger getCount = new AtomicInteger();
    final AtomicInteger releaseUpdateCount = new AtomicInteger();
    final CountDownLatch releaseGetStarted = new CountDownLatch(1);
    doAnswer(invocation -> {
      if (getCount.incrementAndGet() == 3) {
        releaseGetStarted.countDown();
        Thread.sleep(renewDeadlineMillis * 2);
      }
      return getCount.get() == 1 ? null : activeRecord.get();
    }).when(mockedLock).get(any());
    doAnswer(invocation -> {
      final LeaderElectionRecord record = invocation.getArgument(1);
      if (record.getHolderIdentity() == null) {
        releaseUpdateCount.incrementAndGet();
        return null;
      }
      Thread.sleep(renewDeadlineMillis * 2);
      throw new KubernetesClientException("renewal request stalled");
    }).when(mockedLock).update(any(), any());

    final CompletableFuture<?> future = new LeaderElector(kubernetesClient, lec, CommonThreadPool.get()).start();

    assertThat(releaseGetStarted.await(5, TimeUnit.SECONDS)).isTrue();
    future.get(3, TimeUnit.SECONDS);

    // the stalled release GET is the last derived client and is bounded by the remaining release deadline
    final ArgumentCaptor<RequestConfig> requestConfigCaptor = ArgumentCaptor.forClass(RequestConfig.class);
    verify(kubernetesClient, times(3)).newClient(requestConfigCaptor.capture());
    assertThat(requestConfigCaptor.getValue().getRequestTimeout()).isLessThan((int) renewDeadlineMillis / 2);
    assertThat(releaseUpdateCount.get()).isZero();
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Does not reset the renew deadline when a renewal call succeeds after it")
  void lateSuccessfulRenewalDoesNotResetDeadline() throws Exception {
    final long renewDeadlineMillis = 200L;
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(renewDeadlineMillis));
    final Lock mockedLock = lec.getLock();
    doNothing().doAnswer(invocation -> {
      // Simulate a late successful response from a lock implementation that does not honor the client timeout.
      Thread.sleep(renewDeadlineMillis + 100);
      return null;
    }).when(mockedLock).update(any(), any());

    final CompletableFuture<?> future = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get()).start();

    future.get(2, TimeUnit.SECONDS);

    verify(lec.getLeaderCallbacks(), times(1)).onStartLeading();
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Restarts the renew window from the start of a slow successful renewal, not from its return")
  void slowSuccessfulRenewalDoesNotExtendTheDeadlinePastItsStart() throws Exception {
    final long renewDeadlineMillis = 1000L;
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(renewDeadlineMillis));
    final Lock mockedLock = lec.getLock();
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    final AtomicLong slowRenewalStartNanos = new AtomicLong();
    final AtomicLong stoppedLeadingAtNanos = new AtomicLong();
    doAnswer(invocation -> {
      if (slowRenewalStartNanos.compareAndSet(0, System.nanoTime())) {
        // a renewal that is slow, but still completes within the deadline
        Thread.sleep(renewDeadlineMillis * 3 / 5);
        return null;
      }
      throw new KubernetesClientException("renewal failed");
    }).when(mockedLock).update(any(), any());
    doAnswer(invocation -> {
      stoppedLeadingAtNanos.set(System.nanoTime());
      return null;
    }).when(callbacks).onStopLeading();

    final CompletableFuture<?> future = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get()).start();

    future.get(5, TimeUnit.SECONDS);

    // leadership must end by the start of the slow renewal plus the renew deadline, leaving
    // the leaseDuration - renewDeadline margin intact for other candidates to take over
    final long elapsedMillis = TimeUnit.NANOSECONDS
        .toMillis(stoppedLeadingAtNanos.get() - slowRenewalStartNanos.get());
    assertThat(elapsedMillis).isLessThan(renewDeadlineMillis + 300);
    verify(callbacks, times(1)).onStartLeading();
    verify(callbacks, times(1)).onStopLeading();
  }

  @Test
  @DisplayName("Anchors the first renew window to the start of a slow successful acquisition")
  void slowAcquisitionDoesNotExtendTheFirstRenewDeadline() throws Exception {
    final long renewDeadlineMillis = 1000L;
    final AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    when(lec.getRenewDeadline()).thenReturn(Duration.ofMillis(renewDeadlineMillis));
    final Lock mockedLock = lec.getLock();
    final LeaderCallbacks callbacks = lec.getLeaderCallbacks();
    final AtomicLong acquisitionStartNanos = new AtomicLong();
    final AtomicLong stoppedLeadingAtNanos = new AtomicLong();
    doAnswer(invocation -> {
      acquisitionStartNanos.set(System.nanoTime());
      // an acquisition that is slow, but still succeeds
      Thread.sleep(renewDeadlineMillis * 3 / 5);
      activeLer.set(invocation.getArgument(1, LeaderElectionRecord.class));
      return null;
    }).when(mockedLock).create(any(), any());
    doAnswer(invocation -> {
      throw new KubernetesClientException("renewal failed");
    }).when(mockedLock).update(any(), any());
    doAnswer(invocation -> {
      stoppedLeadingAtNanos.set(System.nanoTime());
      return null;
    }).when(callbacks).onStopLeading();

    final CompletableFuture<?> future = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get()).start();

    future.get(5, TimeUnit.SECONDS);

    // leadership must end by the start of the acquisition plus the renew deadline, not by when
    // the slow acquisition returned plus the renew deadline
    final long elapsedMillis = TimeUnit.NANOSECONDS
        .toMillis(stoppedLeadingAtNanos.get() - acquisitionStartNanos.get());
    assertThat(elapsedMillis).isLessThan(renewDeadlineMillis + 300);
    verify(mockedLock, atLeast(1)).update(any(), any());
    verify(callbacks, times(1)).onStartLeading();
    verify(callbacks, times(1)).onStopLeading();
  }

  @Test
  void runShouldEndlesslyRun() throws Exception {
    // Given
    final ExecutorService executor = Executors.newSingleThreadExecutor();
    final CountDownLatch signal = new CountDownLatch(1);
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration();
    final Lock mockedLock = lec.getLock();
    doNothing().doThrow(new KubernetesClientException("Exception won't affect execution")).doNothing().doAnswer(invocation -> {
      // Force dedicated thread to gracefully end after a couple of updates
      signal.countDown();
      return null;
    }).when(mockedLock).update(any(), any());
    // When
    LeaderElector le = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());
    executor.submit(le::run);
    signal.await(10, TimeUnit.SECONDS);
    // Then
    assertEquals(0, signal.getCount());
    verify(mockedLock, atLeast(2)).get(any());
    verify(mockedLock, times(1)).create(any(), any());
    verify(mockedLock, atLeast(2)).update(any(), any());
    verify(lec.getLeaderCallbacks(), atLeast(1)).onNewLeader(eq("1337"));
    verify(lec.getLeaderCallbacks(), times(1)).onStartLeading();
    // should not run a second time
    assertThrows(IllegalStateException.class, le::run);

    executor.shutdownNow();
    executor.awaitTermination(5, TimeUnit.SECONDS);
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  void shouldReleaseWhenCanceled() throws Exception {
    // Given
    AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    final CountDownLatch signal = new CountDownLatch(1);
    final Lock mockedLock = lec.getLock();
    when(lec.isReleaseOnCancel()).thenReturn(true);
    doAnswer(invocation -> {
      LeaderElectionRecord leaderRecord = invocation.getArgument(1, LeaderElectionRecord.class);
      activeLer.set(leaderRecord);
      signal.countDown();
      return null;
    }).when(mockedLock).update(any(), any());

    // When
    LeaderElector leaderElector = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());
    CompletableFuture<?> started = leaderElector.start();
    assertTrue(signal.await(10, TimeUnit.SECONDS));
    started.cancel(true);

    // Then
    Awaitility.await().atMost(10, TimeUnit.SECONDS).until(() -> Utils.isNullOrEmpty(activeLer.get().getHolderIdentity()));
    assertEquals(0, activeLer.get().getLeaderTransitions());
    assertNull(activeLer.get().getHolderIdentity());

    // create a new elector, they are no good after a single use
    leaderElector = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());
    // the leader is now empty/null, we should be able to re-acquire
    assertTrue(leaderElector.tryAcquireOrRenew());

    // there should be a transition
    assertEquals(1, activeLer.get().getLeaderTransitions());
  }

  @Test
  void shouldStopOnReleaseWhenCanceled() throws Exception {
    // Given
    AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    final CountDownLatch signal = new CountDownLatch(1);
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
      signal.countDown();
      return null;
    }).when(mockedLock).update(any(), any());

    // When
    LeaderElector leaderElector = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());
    CompletableFuture<?> started = leaderElector.start();
    assertTrue(signal.await(10, TimeUnit.SECONDS));
    started.cancel(true);

    // Then
    verify(lec.getLeaderCallbacks(), times(1)).onStopLeading();
  }

  @Test
  void shouldRelease() throws Exception {
    // Given
    AtomicReference<LeaderElectionRecord> activeLer = new AtomicReference<>();
    final LeaderElectionConfig lec = mockLeaderElectionConfiguration(activeLer);
    final CountDownLatch signal = new CountDownLatch(1);
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      LeaderElectionRecord leaderRecord = invocation.getArgument(1, LeaderElectionRecord.class);
      activeLer.set(leaderRecord);
      signal.countDown();
      return null;
    }).when(mockedLock).update(any(), any());

    // When
    LeaderElector leaderElector = new LeaderElector(mockKubernetesClient(), lec, CommonThreadPool.get());
    CompletableFuture<?> started = leaderElector.start();
    assertTrue(signal.await(10, TimeUnit.SECONDS));

    Mockito.verify(lec.getLeaderCallbacks(), times(1)).onStartLeading();

    leaderElector.release();

    // ensure that release cause us to stop leading
    Awaitility.await().atMost(10, TimeUnit.SECONDS).until(() -> {
      Mockito.verify(lec.getLeaderCallbacks()).onStopLeading();
      return true;
    });

    // we haven't stopped, so we'll re-acquire
    Awaitility.await().atMost(10, TimeUnit.SECONDS).until(() -> {
      Mockito.verify(lec.getLeaderCallbacks(), times(2)).onStartLeading();
      return true;
    });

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
  void loopCompletesOk() throws Exception {
    // Given
    CompletableFuture<?> cf = loop(completion -> {
      completion.complete(null);
    }, () -> 1L, CommonThreadPool.get());
    // When
    assertThat(cf).succeedsWithin(Duration.ofMillis(500));
  }

  @Test
  void loopCancel() throws Exception {
    // Given
    AtomicInteger count = new AtomicInteger();
    CompletableFuture<?> cf = loop(completion -> count.getAndIncrement(), () -> 10L, CommonThreadPool.get());
    // When
    Awaitility.await().atMost(1, TimeUnit.SECONDS).until(() -> count.get() >= 1);

    cf.cancel(true);

    // make sure that the task is no longer running
    Thread.sleep(100);
    int sample = count.get();
    Thread.sleep(100);
    assertEquals(sample, count.get());
  }

  @Test
  void nowShouldReturnZonedTimeInUTC() {
    // Given
    final Instant now = Instant.now();
    // When
    final ZonedDateTime result = now();
    // Then
    assertEquals(ZoneOffset.UTC, result.getZone());
    final long delta = result.toEpochSecond() - now.getEpochSecond();
    assertTrue(delta <= 1);
    assertTrue(delta >= 0);
  }

  @Test
  void jitterWithPositiveShouldReturnPositiveDouble() {
    // Given
    final Duration test = Duration.of(1, ChronoUnit.SECONDS);
    // When
    final Duration result = jitter(test, 1);
    // Then
    assertTrue(result.toMillis() < 2000L);
    assertTrue(result.toMillis() > 1000L);
  }

  @Test
  void jitterWithNegativeShouldReturnDuration() {
    // Given
    final Duration test = Duration.of(1, ChronoUnit.SECONDS);
    // When
    final Duration result = jitter(test, -1);
    // Then
    assertTrue(result.toMillis() < 2000L);
    assertTrue(result.toMillis() > 1000L);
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
      LeaderElectionConfig lec) throws InterruptedException {
    final CountDownLatch renewalRequestStarted = new CountDownLatch(1);
    final Lock mockedLock = lec.getLock();
    doAnswer(invocation -> {
      renewalRequestStarted.countDown();
      return null;
    }).when(mockedLock).update(any(), any());

    final CompletableFuture<?> future = new LeaderElector(kubernetesClient, lec, CommonThreadPool.get()).start();
    final boolean requestStarted = renewalRequestStarted.await(5, TimeUnit.SECONDS);
    future.cancel(true);
    assertThat(requestStarted).as("a renewal update must have started").isTrue();
    assertThat(future.isCancelled()).isTrue();
    // the derived clients for the renewal GET and update are the most recent newClient calls
    final ArgumentCaptor<RequestConfig> requestConfigCaptor = ArgumentCaptor.forClass(RequestConfig.class);
    verify(kubernetesClient, atLeast(2)).newClient(requestConfigCaptor.capture());
    return requestConfigCaptor.getValue();
  }
}
