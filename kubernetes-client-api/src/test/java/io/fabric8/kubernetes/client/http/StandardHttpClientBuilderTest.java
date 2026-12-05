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
package io.fabric8.kubernetes.client.http;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

class StandardHttpClientBuilderTest {

  @ParameterizedTest(name = "{0}")
  @CsvSource({ "0", "-1" })
  @DisplayName("websocketPingInterval, zero or negative disables WebSocket pings")
  void websocketPingIntervalNotPositiveDisablesPings(long interval) {
    final TestStandardHttpClientBuilder builder = new TestStandardHttpClientFactory().newBuilder()
        .websocketPingInterval(5, TimeUnit.SECONDS)
        .websocketPingInterval(interval, TimeUnit.SECONDS);
    assertThat(builder.getWebsocketPingInterval()).isNull();
  }

  @Test
  @DisplayName("websocketPingInterval, a sub-millisecond interval is raised to 1ms instead of a zero delay that would flood the socket")
  void websocketPingIntervalSubMillisecondIsOneMillisecond() {
    final TestStandardHttpClientBuilder builder = new TestStandardHttpClientFactory().newBuilder()
        .websocketPingInterval(500, TimeUnit.MICROSECONDS);
    assertThat(builder.getWebsocketPingInterval()).isEqualTo(Duration.ofMillis(1));
  }

  @Test
  @DisplayName("websocketPingInterval, is kept by builders derived with copy")
  void websocketPingIntervalSurvivesCopy() {
    final TestStandardHttpClientBuilder builder = new TestStandardHttpClientFactory().newBuilder()
        .websocketPingInterval(2, TimeUnit.SECONDS);
    assertThat(builder.copy(null).getWebsocketPingInterval()).isEqualTo(Duration.ofSeconds(2));
  }
}
