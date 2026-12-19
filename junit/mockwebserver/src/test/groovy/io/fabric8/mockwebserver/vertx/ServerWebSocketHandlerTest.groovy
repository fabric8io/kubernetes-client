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
package io.fabric8.mockwebserver.vertx

import io.fabric8.mockwebserver.http.Response
import io.fabric8.mockwebserver.http.WebSocket
import io.fabric8.mockwebserver.http.WebSocketListener
import io.vertx.core.Context
import io.vertx.core.Handler
import io.vertx.core.Vertx
import io.vertx.core.VertxOptions
import io.vertx.core.http.ServerWebSocket
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import spock.lang.Specification

class ServerWebSocketHandlerTest extends Specification {

	private Vertx vertx

	def setup() {
		vertx = Vertx.vertx(new VertxOptions().setEventLoopPoolSize(1))
	}

	def cleanup() {
		vertx.close().toCompletionStage().toCompletableFuture().get(10, TimeUnit.SECONDS)
	}

	def "#callback runs on the event loop and reports errors thrown by the listener"() {
		given: "Terminal callbacks registered on a WebSocket"
		Handler<Void> closedHandler
		Handler<Throwable> failureHandler
		ServerWebSocket serverSocket = Mock(ServerWebSocket) {
			endHandler(_) >> { Handler<Void> handler ->
				closedHandler = handler
				null
			}
			exceptionHandler(_) >> { Handler<Throwable> handler ->
				failureHandler = handler
				null
			}
			closeStatusCode() >> Short.valueOf((short) 1000)
			closeReason() >> "closed"
		}
		def mockSocket = new VertxMockWebSocket(null, serverSocket)
		def response = Stub(Response)
		def context = vertx.getOrCreateContext()
		def received = new CompletableFuture<List>()
		def reported = new CompletableFuture<Throwable>()
		def transportFailure = new IllegalStateException("connection failed")
		def listenerFailure = new AssertionError((Object) "terminal listener failed")
		context.exceptionHandler { reported.complete(it) }

		and: "The listener throws after receiving the terminal event"
		def recordAndFail = { List arguments ->
			received.complete([
				Context.isOnEventLoopThread(),
				arguments
			])
			throw listenerFailure
		}
		WebSocketListener listener = new WebSocketListener() {
					@Override
					void onClosed(WebSocket socket, int code, String reason) {
						recordAndFail([socket, code, reason])
					}

					@Override
					void onFailure(WebSocket socket, Throwable cause, Response receivedResponse) {
						recordAndFail([
							socket,
							cause,
							receivedResponse
						])
					}
				}
		new ServerWebSocketHandler(null, response).configureWebSocket(serverSocket, mockSocket, listener)

		when: "Vert.x invokes the terminal callback on the event loop"
		context.runOnContext {
			if (callback == "onClosed") {
				closedHandler.handle(null)
			} else {
				failureHandler.handle(transportFailure)
			}
		}

		then: "The listener received the event on the event loop and Vert.x surfaced the assertion"
		received.get(10, TimeUnit.SECONDS) == [
			true,
			(callback == "onClosed" ? [mockSocket, 1000, "closed"] : [
				mockSocket,
				transportFailure,
				response
			])
		]
		reported.get(10, TimeUnit.SECONDS).is(listenerFailure)

		where:
		callback << ["onClosed", "onFailure"]
	}
}
