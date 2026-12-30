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
package io.fabric8.kubeapitest.process;

import com.sun.net.httpserver.HttpServer;
import io.fabric8.kubeapitest.KubeAPITestException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static io.fabric8.kubeapitest.process.ProcessReadinessChecker.POLLING_INTERVAL;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProcessReadinessCheckerTest {

  private static final int TIMEOUT_MILLIS = 2 * POLLING_INTERVAL;
  // Probe immediately, at each interval through the deadline, and once more after it.
  private static final int EXPECTED_TIMEOUT_PROBES = 4;

  private final AtomicInteger probes = new AtomicInteger();
  private long elapsedMillis;
  private HttpServer httpServer;
  private int port;
  private ProcessReadinessChecker checker;

  @BeforeEach
  void setUp() throws IOException {
    httpServer = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    httpServer.createContext("/readyz-ok", exchange -> {
      probes.incrementAndGet();
      exchange.sendResponseHeaders(200, -1);
      exchange.close();
    });
    httpServer.createContext("/readyz-not-ready", exchange -> {
      int probe = probes.incrementAndGet();
      // If the test clock stalls, a late 200 ends the wait and fails the timeout assertion.
      exchange.sendResponseHeaders(probe <= EXPECTED_TIMEOUT_PROBES ? 503 : 200, -1);
      exchange.close();
    });
    httpServer.start();
    port = httpServer.getAddress().getPort();
    // Start away from zero so comparing the clock directly to the timeout would fail.
    final long startNanos = TimeUnit.SECONDS.toNanos(1);
    checker = new ProcessReadinessChecker(() -> startNanos + TimeUnit.MILLISECONDS.toNanos(elapsedMillis), millis -> {
      assertThat(millis).isEqualTo(POLLING_INTERVAL);
      assertThat(elapsedMillis).as("unexpected sleep past the deadline").isLessThanOrEqualTo(TIMEOUT_MILLIS);
      elapsedMillis += millis;
    });
  }

  @AfterEach
  void tearDown() {
    httpServer.stop(0);
  }

  @Test
  @DisplayName("Aborts before sending another probe when the process exits after a failed probe")
  void waitUntilReadyAbortsWhenAbortCheckFlips() {
    assertThatThrownBy(() -> checker.waitUntilReady(
        port, "readyz-not-ready", "test-process", false, TIMEOUT_MILLIS, null, () -> probes.get() > 0))
        .isInstanceOf(KubeAPITestException.class)
        .hasMessageContaining("test-process")
        .hasMessageContaining("exited");
    assertThat(probes).hasValue(1);
    assertThat(elapsedMillis).isEqualTo(POLLING_INTERVAL);
  }

  @Test
  @DisplayName("Returns without sleeping when the first readiness probe succeeds")
  void waitUntilReadyReturnsNormallyOnHealthyResponse() {
    checker.waitUntilReady(port, "readyz-ok", "test-process", false, TIMEOUT_MILLIS, null, () -> false);

    assertThat(probes).hasValue(1);
    assertThat(elapsedMillis).isZero();
  }

  @Test
  @DisplayName("Without an abort check, times out on the first failed probe strictly past the deadline")
  void waitUntilReadyTimesOutWhenAbortCheckNullAndNotReady() {
    assertThatThrownBy(() -> checker.waitUntilReady(
        port, "readyz-not-ready", "test-process", false, TIMEOUT_MILLIS, null, null))
        .isInstanceOf(KubeAPITestException.class)
        .hasMessageContaining("test-process")
        .hasMessageContaining("did not start properly");
    assertThat(probes).hasValue(EXPECTED_TIMEOUT_PROBES);
    assertThat(elapsedMillis).isEqualTo(TIMEOUT_MILLIS + POLLING_INTERVAL);
  }
}
