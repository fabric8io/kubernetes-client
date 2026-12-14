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

	def "#callback listener cleanup can wait for work on the originating event loop"() {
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
		def completed = new CompletableFuture<List>()
		def failure = new IllegalStateException("connection failed")

		and: "Listener cleanup needs the originating event loop to make progress"
		def finishCleanup = { List arguments ->
			try {
				def eventLoopProgress = new CompletableFuture<Void>()
				context.runOnContext { eventLoopProgress.complete(null) }
				eventLoopProgress.get(5, TimeUnit.SECONDS)
				completed.complete(arguments)
			} catch (Throwable cause) {
				completed.completeExceptionally(cause)
			}
		}
		WebSocketListener listener = new WebSocketListener() {
					@Override
					void onClosed(WebSocket socket, int code, String reason) {
						finishCleanup([socket, code, reason])
					}

					@Override
					void onFailure(WebSocket socket, Throwable cause, Response receivedResponse) {
						finishCleanup([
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
				failureHandler.handle(failure)
			}
		}

		then: "Cleanup finishes without blocking the event loop and retains its arguments"
		completed.get(10, TimeUnit.SECONDS) ==
				(callback == "onClosed" ? [mockSocket, 1000, "closed"] : [mockSocket, failure, response])

		where:
		callback << ["onClosed", "onFailure"]
	}
}
