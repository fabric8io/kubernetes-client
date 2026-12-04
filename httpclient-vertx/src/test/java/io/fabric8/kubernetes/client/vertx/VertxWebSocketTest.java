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
package io.fabric8.kubernetes.client.vertx;

import io.fabric8.kubernetes.client.http.WebSocket;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Duration;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VertxWebSocketTest {

  private io.vertx.core.http.WebSocket vertxWebSocket;
  private Vertx vertx;
  private VertxWebSocket webSocket;

  @BeforeEach
  void setUp() {
    vertxWebSocket = mock(io.vertx.core.http.WebSocket.class);
    vertx = mock(Vertx.class);
    webSocket = new VertxWebSocket(vertxWebSocket, new WebSocket.Listener() {
    });
  }

  @Test
  @DisplayName("startPings, each timer tick sends a ping while the WebSocket is open")
  void startPingsTickSendsPing() {
    final ArgumentCaptor<Handler<Long>> tick = ArgumentCaptor.captor();
    when(vertx.setPeriodic(eq(30_000L), tick.capture())).thenReturn(42L);
    webSocket.startPings(vertx, Duration.ofSeconds(30));

    tick.getValue().handle(42L);

    verify(vertxWebSocket).writePing(any());
    verify(vertx, never()).cancelTimer(42L);
  }

  @Test
  @DisplayName("startPings, closing the WebSocket cancels the ping timer")
  void startPingsCloseCancelsTimer() {
    final ArgumentCaptor<Handler<Void>> closeHandler = ArgumentCaptor.captor();
    when(vertx.setPeriodic(eq(30_000L), any())).thenReturn(42L);
    when(vertxWebSocket.closeHandler(closeHandler.capture())).thenReturn(vertxWebSocket);
    webSocket.startPings(vertx, Duration.ofSeconds(30));

    closeHandler.getValue().handle(null);

    verify(vertx).cancelTimer(42L);
  }

  @Test
  @DisplayName("startPings, a tick on an already closed WebSocket cancels the timer instead of pinging")
  void startPingsTickOnClosedWebSocketCancelsTimer() {
    final ArgumentCaptor<Handler<Long>> tick = ArgumentCaptor.captor();
    when(vertx.setPeriodic(eq(30_000L), tick.capture())).thenReturn(42L);
    when(vertxWebSocket.isClosed()).thenReturn(true);
    webSocket.startPings(vertx, Duration.ofSeconds(30));

    tick.getValue().handle(42L);

    verify(vertx).cancelTimer(42L);
    verify(vertxWebSocket, never()).writePing(any());
  }
}
