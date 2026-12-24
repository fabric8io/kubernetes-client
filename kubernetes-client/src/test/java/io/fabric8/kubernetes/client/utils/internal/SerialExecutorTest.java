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
package io.fabric8.kubernetes.client.utils.internal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;

class SerialExecutorTest {

  @Test
  @DisplayName("A failing task's interrupt flag is cleared before the next queued task runs")
  void clearInterrupt() throws InterruptedException {
    final RuntimeException failure = new RuntimeException();
    final AtomicReference<Throwable> uncaught = new AtomicReference<>();
    final AtomicReference<Boolean> interrupted = new AtomicReference<>();
    final Thread worker = new Thread(() -> {
      // A thread pool can clear the interrupt flag between tasks and hide a missing clear in SerialExecutor.
      final SerialExecutor serialExecutor = new SerialExecutor(Runnable::run);
      serialExecutor.execute(() -> {
        Thread.currentThread().interrupt();
        serialExecutor.execute(() -> interrupted.set(Thread.currentThread().isInterrupted()));
        throw failure;
      });
    });
    worker.setUncaughtExceptionHandler((thread, error) -> uncaught.set(error));
    worker.start();
    worker.join();

    assertThat(uncaught).hasValue(failure);
    assertThat(interrupted).hasValue(false);
  }

  @Test
  void executeAfterShutdownDoesNothing() {
    final AtomicInteger underlyingExecutions = new AtomicInteger();
    final AtomicInteger taskRuns = new AtomicInteger();
    final SerialExecutor se = new SerialExecutor(r -> {
      underlyingExecutions.incrementAndGet();
      r.run();
    });
    se.shutdownNow();
    se.execute(taskRuns::incrementAndGet);
    assertThat(taskRuns).hasValue(0);
    assertThat(underlyingExecutions).hasValue(0);
  }

  @Test
  void taskExecutedInOrderOfInsertion() throws InterruptedException {
    final ExecutorService es = Executors.newSingleThreadExecutor();
    try {
      final StringBuffer sb = new StringBuffer();
      final SerialExecutor se = new SerialExecutor(es);
      final CountDownLatch start = new CountDownLatch(1);
      final CountDownLatch done = new CountDownLatch(1);
      se.execute(() -> {
        sb.append("1");
        try {
          start.await();
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          throw new RuntimeException(e);
        }
      });
      se.execute(() -> sb.append("2"));
      se.execute(() -> sb.append("3"));
      se.execute(() -> sb.append("4"));
      se.execute(() -> sb.append("5"));
      se.execute(done::countDown);
      start.countDown();
      assertThat(done.await(5L, TimeUnit.SECONDS)).isTrue();
      assertThat(sb).hasToString("12345");
    } finally {
      es.shutdownNow();
    }
  }

}
