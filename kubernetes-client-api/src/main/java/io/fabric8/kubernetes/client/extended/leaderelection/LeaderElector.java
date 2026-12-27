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

import io.fabric8.kubernetes.client.Client;
import io.fabric8.kubernetes.client.Config;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientException;
import io.fabric8.kubernetes.client.NamespacedKubernetesClient;
import io.fabric8.kubernetes.client.RequestConfig;
import io.fabric8.kubernetes.client.RequestConfigBuilder;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.LeaderElectionRecord;
import io.fabric8.kubernetes.client.extended.leaderelection.resourcelock.Lock;
import io.fabric8.kubernetes.client.http.HttpClient;
import io.fabric8.kubernetes.client.http.StandardHttpClient;
import io.fabric8.kubernetes.client.utils.Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.HttpURLConnection;
import java.time.Duration;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.LongSupplier;

public class LeaderElector {

  private static final Logger logger = LoggerFactory.getLogger(LeaderElector.class);

  protected static final Double JITTER_FACTOR = 1.2;

  private final KubernetesClient kubernetesClient;
  private final LeaderElectionConfig leaderElectionConfig;
  private final AtomicReference<LeaderElectionRecord> observedRecord = new AtomicReference<>();
  private final LongSupplier nanoTime;
  private final Scheduler scheduler;
  private boolean started;
  private boolean stopped;
  // nanoTime at the start of the most recent tryAcquireOrRenew attempt, which is the
  // time that attempt stamps into the record as renewTime and therefore anchors the renewal window
  private volatile long attemptStartNanos;

  /**
   * Runs {@code pass} repeatedly, waiting the supplied number of milliseconds before each next pass, until a
   * pass completes the future it's given or that future is cancelled.
   */
  @FunctionalInterface
  interface Scheduler {
    CompletableFuture<Void> loop(Consumer<CompletableFuture<?>> pass, LongSupplier nextDelayMillis);
  }

  public LeaderElector(KubernetesClient kubernetesClient, LeaderElectionConfig leaderElectionConfig, Executor executor) {
    this(kubernetesClient, leaderElectionConfig, System::nanoTime,
        (pass, nextDelayMillis) -> loop(pass, nextDelayMillis, executor));
  }

  /**
   * @param nanoTime the monotonic clock that times the renew deadline, {@link System#nanoTime()} by default
   * @param scheduler runs the acquire and renew loops, {@link #loop(Consumer, LongSupplier, Executor)} by default
   */
  LeaderElector(KubernetesClient kubernetesClient, LeaderElectionConfig leaderElectionConfig, LongSupplier nanoTime,
      Scheduler scheduler) {
    this.kubernetesClient = kubernetesClient;
    this.leaderElectionConfig = leaderElectionConfig;
    this.nanoTime = nanoTime;
    this.scheduler = scheduler;
  }

  /**
   * Starts the leader election loop. May only be run once.
   * <p>
   * {@link #start()} is preferred as it does not hold a thread.
   */
  public void run() {
    CompletableFuture<?> acquire = start();
    try {
      acquire.get();
    } catch (InterruptedException e) {
      acquire.cancel(true);
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      logger.error("Exception during leader election", e);
    }
  }

  /**
   * Start a leader elector. The future may be cancelled to stop
   * the leader elector. May only be run once.
   *
   * @return the future
   */
  public CompletableFuture<?> start() {
    synchronized (this) {
      if (started || stopped) {
        throw new IllegalStateException("LeaderElector may only be used once, please create another instance");
      }
      started = true;
    }
    logger.debug("Leader election started");
    CompletableFuture<Void> result = new CompletableFuture<>();

    CompletableFuture<?> acquireFuture = acquire();

    acquireFuture.whenComplete((v, t) -> {
      if (t == null) {
        CompletableFuture<?> renewFuture = renewWithTimeout();
        result.whenComplete((v1, t1) -> renewFuture.cancel(true));
        renewFuture.whenComplete((v1, t1) -> {
          stopLeading();
          if (t1 != null) {
            result.completeExceptionally(t1);
          } else {
            result.complete(null);
          }
        });
      } else {
        if (!(t instanceof CancellationException)) {
          logger.error("Exception during leader election", t);
        }
        // there's a possibility that we'll obtain the lock, but get cancelled
        // before completing the future
        stopLeading();
      }
    });
    result.whenComplete((v, t) -> {
      acquireFuture.cancel(true);
    });
    return result;
  }

  private synchronized void stopLeading() {
    stopped = true;
    LeaderElectionRecord current = observedRecord.get();
    if (current == null || !isLeader(current)) {
      return; // not leading
    }
    if (leaderElectionConfig.isReleaseOnCancel()) {
      try {
        final long releaseDeadline = nanoTime.getAsLong() + leaderElectionConfig.getRenewDeadline().toNanos();
        if (release(kubernetesClient, releaseDeadline)) {
          return;
        }
      } catch (KubernetesClientException e) {
        final String lockDescription = leaderElectionConfig.getLock().describe();
        if (e.getCode() != HttpURLConnection.HTTP_CONFLICT) {
          logger.error("Exception occurred while releasing lock '{}' when stopping leadership", lockDescription, e);
        } else {
          logger.debug("Leadership was likely already lost '{}'", lockDescription, e);
        }
      }
    }
    leaderElectionConfig.getLeaderCallbacks().onStopLeading();
  }

  /**
   * Release the leadership if currently held. If not cancelled, the elector will
   * continue to try and re-acquire the lock.
   *
   * @return true if the lock was successfully released. false if there is no lock, or this is not the leader
   */
  public synchronized boolean release() {
    return release(kubernetesClient, Long.MAX_VALUE);
  }

  private boolean release(KubernetesClient client, long deadlineNanos) {
    final Lock lock = leaderElectionConfig.getLock();
    final KubernetesClient getClient = clientForDeadline(client, deadlineNanos);
    if (getClient == null) {
      return false;
    }
    LeaderElectionRecord current = lock.get(getClient);
    if (current == null || !isLeader(current)) {
      return false; // lost leadership already
    }
    if (isDeadlineReached(deadlineNanos)) {
      return false;
    }
    ZonedDateTime now = now();
    final LeaderElectionRecord newLeaderElectionRecord = new LeaderElectionRecord(
        null,
        Duration.ofSeconds(1),
        now,
        now,
        current.getLeaderTransitions());

    final KubernetesClient updateClient = clientForDeadline(client, deadlineNanos);
    if (updateClient == null) {
      return false;
    }
    lock.update(updateClient, newLeaderElectionRecord);
    updateObserved(newLeaderElectionRecord);
    return true;
  }

  private CompletableFuture<Void> acquire() {
    final String lockDescription = leaderElectionConfig.getLock().describe();
    if (logger.isDebugEnabled()) {
      logger.debug("Attempting to acquire leader lease '{}'...", lockDescription);
    }
    return scheduler.loop(completion -> {
      try {
        if (tryAcquireOrRenew()) {
          completion.complete(null);
          if (logger.isDebugEnabled()) {
            logger.debug("Acquired lease '{}'", lockDescription);
          }
        } else if (logger.isDebugEnabled()) {
          logger.debug("Failed to acquire lease '{}' retrying...", lockDescription);
        }
      } catch (KubernetesClientException exception) {
        if (exception.getCode() == HttpURLConnection.HTTP_CONFLICT) {
          logger.debug("Conflict while acquiring lock '{} retrying...'", lockDescription, exception);
        } else {
          logger.warn("Exception occurred while acquiring lock '{} retrying...'", lockDescription, exception);
        }
      }
    }, () -> jitter(leaderElectionConfig.getRetryPeriod(), JITTER_FACTOR).toMillis());
  }

  private CompletableFuture<Void> renewWithTimeout() {
    final String lockDescription = leaderElectionConfig.getLock().describe();
    logger.debug("Attempting to renew leader lease '{}'...", lockDescription);
    final long renewDeadlineNanos = leaderElectionConfig.getRenewDeadline().toNanos();
    // The first window starts with the successful acquisition attempt - when its renewTime was
    // stamped - rather than when this method runs, so that a slow acquisition cannot push the
    // deadline into the leaseDuration - renewDeadline margin.
    AtomicLong renewBy = new AtomicLong(attemptStartNanos + renewDeadlineNanos);
    return scheduler.loop(completion -> {
      final long deadline = renewBy.get();
      if (isDeadlineReached(deadline)) {
        logger.debug("Renew deadline reached after {} seconds while renewing lock {}",
            leaderElectionConfig.getRenewDeadline().get(ChronoUnit.SECONDS), lockDescription);
        completion.complete(null);
        return;
      }
      try {
        if (tryAcquireOrRenew(deadline)) {
          if (isDeadlineReached(deadline)) {
            completion.complete(null);
          } else {
            // Restart from the start of the successful attempt - matching the renewTime it
            // stamped - so that a slow attempt cannot push the deadline into the margin either.
            renewBy.set(attemptStartNanos + renewDeadlineNanos);
          }
        } else {
          // renewal failed, exit
          completion.complete(null);
        }
      } catch (KubernetesClientException exception) {
        // this is always a warning as conflict is not expected for renewal, however it is possible
        // should some other actor make an unrelated change to the lock
        logger.warn("Exception occurred while acquiring lock '{} retrying...'", lockDescription, exception);
        if (isDeadlineReached(deadline)) {
          completion.complete(null);
        }
      }
    }, () -> Math.max(0, Math.min(leaderElectionConfig.getRetryPeriod().toMillis(),
        TimeUnit.NANOSECONDS.toMillis(renewBy.get() - nanoTime.getAsLong()))));
  }

  synchronized boolean tryAcquireOrRenew() {
    return tryAcquireOrRenew(kubernetesClient, Long.MAX_VALUE);
  }

  synchronized boolean tryAcquireOrRenew(long deadlineNanos) {
    return tryAcquireOrRenew(kubernetesClient, deadlineNanos);
  }

  private synchronized boolean tryAcquireOrRenew(KubernetesClient client, long deadlineNanos) {
    if (stopped) {
      return false;
    }
    final Lock lock = leaderElectionConfig.getLock();
    attemptStartNanos = nanoTime.getAsLong();
    final ZonedDateTime now = now();
    final KubernetesClient getClient = clientForDeadline(client, deadlineNanos);
    if (getClient == null) {
      return false;
    }
    final LeaderElectionRecord oldLeaderElectionRecord = lock.get(getClient);
    if (isDeadlineReached(deadlineNanos)) {
      return false;
    }
    if (oldLeaderElectionRecord == null) {
      final LeaderElectionRecord newLeaderElectionRecord = new LeaderElectionRecord(
          lock.identity(), leaderElectionConfig.getLeaseDuration(), now, now, 0);
      final KubernetesClient createClient = clientForDeadline(client, deadlineNanos);
      if (createClient == null) {
        return false;
      }
      lock.create(createClient, newLeaderElectionRecord);
      if (isDeadlineReached(deadlineNanos)) {
        return false;
      }
      updateObserved(newLeaderElectionRecord);
      return true;
    }
    final boolean isLeader = isLeader(oldLeaderElectionRecord);
    if (!isLeader) {
      updateObserved(oldLeaderElectionRecord);
      if (!canBecomeLeader(oldLeaderElectionRecord)) {
        logger.debug("Lock is held by {} and has not yet expired", oldLeaderElectionRecord.getHolderIdentity());
        return false;
      }
    }
    final LeaderElectionRecord newLeaderElectionRecord = new LeaderElectionRecord(
        lock.identity(),
        leaderElectionConfig.getLeaseDuration(),
        isLeader ? oldLeaderElectionRecord.getAcquireTime() : now,
        now,
        oldLeaderElectionRecord.getLeaderTransitions() + (isLeader ? 0 : 1));
    final KubernetesClient updateClient = clientForDeadline(client, deadlineNanos);
    if (updateClient == null) {
      return false;
    }
    lock.update(updateClient, newLeaderElectionRecord);
    if (isDeadlineReached(deadlineNanos)) {
      return false;
    }
    updateObserved(newLeaderElectionRecord);
    return true;
  }

  private KubernetesClient clientForDeadline(KubernetesClient client, long deadlineNanos) {
    if (deadlineNanos == Long.MAX_VALUE) {
      return client;
    }
    // StandardHttpClient may wait for up to twice the configured request timeout. Leave
    // this margin so each individual lock request (including a later update) fits in the
    // time remaining before renewDeadline.
    final long requestTimeoutMillis = TimeUnit.NANOSECONDS.toMillis(deadlineNanos - nanoTime.getAsLong()) / 2;
    if (requestTimeoutMillis < 1) {
      return null;
    }
    final RequestConfig current = effectiveRequestConfig(client);
    final int configuredRequestTimeout = current == null || current.getRequestTimeout() == null
        ? Config.DEFAULT_REQUEST_TIMEOUT
        : current.getRequestTimeout();
    final long requestTimeout = configuredRequestTimeout <= 0 ? requestTimeoutMillis
        : Math.min(requestTimeoutMillis, configuredRequestTimeout);
    // building from the current request config keeps every other field, impersonation included,
    // so that a field added to RequestConfig later is not silently dropped
    final RequestConfig bounded = new RequestConfigBuilder(current)
        .withRequestTimeout((int) Math.min(requestTimeout, Integer.MAX_VALUE))
        .withRequestRetryBackoffLimit(0)
        .build();
    return client.newClient(bounded).adapt(KubernetesClient.class);
  }

  /**
   * The effective {@link RequestConfig} of the client in use. A client created with
   * {@link Client#newClient(RequestConfig)} or via
   * {@link NamespacedKubernetesClient#withRequestConfig(RequestConfig)} still returns the base
   * {@link Config} from {@link Client#getConfiguration()}, so prefer the {@link RequestConfig}
   * tag that the derived HTTP client carries, falling back to the base configuration.
   */
  private static RequestConfig effectiveRequestConfig(KubernetesClient client) {
    final HttpClient httpClient = client.getHttpClient();
    if (httpClient instanceof StandardHttpClient) {
      final RequestConfig requestConfig = ((StandardHttpClient<?, ?, ?>) httpClient).getTag(RequestConfig.class);
      if (requestConfig != null) {
        return requestConfig;
      }
    }
    return client.getConfiguration().getRequestConfig();
  }

  private boolean isDeadlineReached(long deadlineNanos) {
    // compare the difference
    return deadlineNanos != Long.MAX_VALUE && nanoTime.getAsLong() - deadlineNanos >= 0;
  }

  private void updateObserved(LeaderElectionRecord leaderElectionRecord) {
    final LeaderElectionRecord current = observedRecord.getAndSet(leaderElectionRecord);
    if (!Objects.equals(leaderElectionRecord, current)) {
      final String currentLeader = current == null ? null : current.getHolderIdentity();
      final String newLeader = leaderElectionRecord.getHolderIdentity();
      if (!Objects.equals(newLeader, currentLeader)) {
        logger.debug("Leader changed from {} to {}", currentLeader, newLeader);
        // this will notify even if the newLeader is null or empty, which is the same behavior as the go client
        // but does not seem entirely correct
        leaderElectionConfig.getLeaderCallbacks().onNewLeader(newLeader);
        if (Objects.equals(currentLeader, leaderElectionConfig.getLock().identity())) {
          leaderElectionConfig.getLeaderCallbacks().onStopLeading();
        } else if (Objects.equals(newLeader, leaderElectionConfig.getLock().identity())) {
          logger.debug("Successfully Acquired leader lease '{}'", leaderElectionConfig.getLock().describe());
          leaderElectionConfig.getLeaderCallbacks().onStartLeading();
        }
      }
    }
  }

  protected final boolean isLeader(LeaderElectionRecord leaderElectionRecord) {
    return Objects.equals(leaderElectionConfig.getLock().identity(), leaderElectionRecord.getHolderIdentity());
  }

  protected final boolean canBecomeLeader(LeaderElectionRecord leaderElectionRecord) {
    return Utils.isNullOrEmpty(leaderElectionRecord.getHolderIdentity())
        || now().isAfter(leaderElectionRecord.getRenewTime().plus(leaderElectionRecord.getLeaseDuration()));
  }

  /**
   * Periodically (every provided period) runs the provided {@link Consumer} in a separate thread
   * until the supplied {@link CompletableFuture} is completed.
   *
   * @param consumer function to run in a separate thread
   * @param delaySupplier to schedule the run of the provided consumer
   * @return the future to be completed
   */
  protected static CompletableFuture<Void> loop(Consumer<CompletableFuture<?>> consumer, LongSupplier delaySupplier,
      Executor executor) {
    CompletableFuture<Void> completion = new CompletableFuture<>();
    Utils.scheduleWithVariableRate(completion, executor, () -> consumer.accept(completion), 0,
        delaySupplier,
        TimeUnit.MILLISECONDS);
    return completion;
  }

  protected static ZonedDateTime now() {
    return ZonedDateTime.now(ZoneOffset.UTC);
  }

  /**
   * Returns a {@link Duration} between the provided duration and (duration + maxFactor*duration)
   *
   * @param duration to apply jitter to
   * @param maxFactor for jitter
   * @return the jittered duration
   */
  protected static Duration jitter(Duration duration, double maxFactor) {
    maxFactor = maxFactor > 0 ? maxFactor : 1.0;
    return duration.plusMillis((long) (duration.toMillis() * Math.random() * maxFactor));
  }
}
