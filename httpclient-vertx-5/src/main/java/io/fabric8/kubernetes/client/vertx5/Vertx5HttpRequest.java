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
package io.fabric8.kubernetes.client.vertx5;

import io.fabric8.kubernetes.client.http.AsyncBody;
import io.fabric8.kubernetes.client.http.HttpResponse;
import io.fabric8.kubernetes.client.http.StandardHttpRequest;
import io.fabric8.kubernetes.client.http.StandardHttpRequest.BodyContent;
import io.vertx.core.Handler;
import io.vertx.core.MultiMap;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpClient;
import io.vertx.core.http.HttpClientRequest;
import io.vertx.core.http.HttpClientResponse;
import io.vertx.core.http.HttpClosedException;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.RequestOptions;
import io.vertx.core.streams.ReadStream;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Vert.x HTTP request implementation that bridges Fabric8's StandardHttpRequest to Vert.x HttpClient.
 * Handles various body content types and provides async response processing with back-pressure control.
 */
class Vertx5HttpRequest {

  /** Vert.x instance for async operations */
  final Vertx vertx;
  /** HTTP request options including URL, method, headers */
  private final RequestOptions options;
  /** Source request containing body and metadata */
  private final StandardHttpRequest request;

  /**
   * Creates a new Vert.x HTTP request wrapper.
   * 
   * @param vertx Vert.x instance for async operations
   * @param options HTTP request options (URL, method, headers)
   * @param request source request with body and metadata
   */
  public Vertx5HttpRequest(Vertx vertx, RequestOptions options, StandardHttpRequest request) {
    this.vertx = vertx;
    this.options = options;
    this.request = request;
  }

  /**
   * Executes the HTTP request asynchronously and returns a response with streaming body support.
   *
   * <p>
   * This method sets up response handlers BEFORE sending the request body to avoid a race condition
   * where the response body could be consumed and the response ended before handlers are attached.
   * This is critical in Vert.x 5 where responses with small/empty bodies can complete very quickly.
   *
   * @param client HTTP client to use for the request
   * @param consumer consumer for processing response body chunks
   * @return CompletableFuture containing the HTTP response with async body
   */
  public CompletableFuture<HttpResponse<AsyncBody>> consumeBytes(HttpClient client,
      AsyncBody.Consumer<List<ByteBuffer>> consumer) {
    return client.request(options)
        .compose(req -> {
          final Promise<HttpResponse<AsyncBody>> promise = Promise.promise();

          // Set up response handler BEFORE sending the request body.
          // This ensures we can pause the response and set up handlers before any body data arrives.
          // Using req.response() instead of req.send().map() avoids the race condition where
          // the response body could be consumed before the map transformation runs.
          req.response()
              .onSuccess(resp -> {
                resp.pause(); // Immediately pause to prevent body consumption before handlers are set
                promise.complete(toFabricResponse(resp, consumer));
              })
              .onFailure(promise::tryFail);

          // Framing has to be set before the head is written: setChunked() throws once writeHead() has flushed it.
          prepareFraming(req, request.body());

          // A failed write fails the request: when the connection closes before the request is created, Vert.x drops the
          // close and never completes response(). Once the response arrived, a failed write doesn't replace it.
          final Handler<Throwable> onWriteFailure = t -> promise
              .tryFail(t instanceof IOException ? t : new IOException(t.getMessage(), t));

          // The body is always sent right after the headers, without waiting for a 100-continue
          // acknowledgement, even when the request carries the Expect header: servers and proxies
          // may send the interim 100 response zero or multiple times, and Vert.x fires the
          // continueHandler for each one. Gating the body on it hangs requests that never get a
          // 100 and writes the (single-use InputStream) body again for every extra one, failing
          // with 'Request already complete'. Sending the body unconditionally is valid HTTP and
          // matches the Vert.x 4 client behavior; Vert.x itself consumes interim 1xx responses,
          // so the Expect header staying on the wire is harmless.
          writeBody(req, request.body(), onWriteFailure);

          return promise.future();
        })
        .recover(t -> t instanceof HttpClosedException
            ? io.vertx.core.Future.failedFuture(new IOException(t.getMessage(), t))
            : io.vertx.core.Future.failedFuture(t))
        .toCompletionStage()
        .toCompletableFuture();
  }

  /**
   * Writes the request body to the HTTP request.
   * For simple body types (null, String, byte[]), uses req.end() directly.
   * For InputStream bodies, pipes the stream into the request with the framing set by
   * {@link #prepareFraming(HttpClientRequest, BodyContent)}. The response is handled by the
   * response() future set up in consumeBytes().
   *
   * @param req the Vert.x HTTP client request
   * @param body the body content to send, or null for no body
   * @param onWriteFailure notified if the request can't be written
   */
  private void writeBody(HttpClientRequest req, BodyContent body, Handler<Throwable> onWriteFailure) {
    if (body == null) {
      req.end().onFailure(onWriteFailure);
      return;
    }

    if (body instanceof StandardHttpRequest.StringBodyContent) {
      StandardHttpRequest.StringBodyContent s = (StandardHttpRequest.StringBodyContent) body;
      req.end(Buffer.buffer(s.getContent())).onFailure(onWriteFailure);
      return;
    }
    if (body instanceof StandardHttpRequest.ByteArrayBodyContent) {
      StandardHttpRequest.ByteArrayBodyContent b = (StandardHttpRequest.ByteArrayBodyContent) body;
      req.end(Buffer.buffer(b.getContent())).onFailure(onWriteFailure);
      return;
    }
    if (body instanceof StandardHttpRequest.InputStreamBodyContent) {
      StandardHttpRequest.InputStreamBodyContent i = (StandardHttpRequest.InputStreamBodyContent) body;
      InputStream is = i.getContent();
      ReadStream<Buffer> stream = new InputStreamReadStream(this, is, req);
      // Use pipeTo which only streams the body data and calls end().
      stream.pipeTo(req).onFailure(onWriteFailure);
      return;
    }
    req.reset(0L, new IllegalArgumentException("Unsupported body content: " + body.getClass()));
  }

  /**
   * Sets the request framing before any part of the request is written: Content-Length when the InputStream length
   * is known, chunked otherwise. String and byte[] bodies need nothing: Vert.x sets Content-Length on end(Buffer),
   * or switches to chunked when writeHead() came first.
   *
   * @param req the Vert.x HTTP client request
   * @param body the body content to send, or null for no body
   */
  private static void prepareFraming(HttpClientRequest req, BodyContent body) {
    if (body instanceof StandardHttpRequest.InputStreamBodyContent) {
      final long length = ((StandardHttpRequest.InputStreamBodyContent) body).getLength();
      if (length >= 0) {
        req.putHeader(HttpHeaders.CONTENT_LENGTH, Long.toString(length));
      } else {
        req.setChunked(true);
      }
    }
  }

  /**
   * Converts a Vert.x HTTP response to Fabric8's HttpResponse with async body support.
   * Note: The response must already be paused before calling this method.
   *
   * @param resp the Vert.x HTTP response (must be paused)
   * @param consumer consumer for processing response body chunks
   * @return HttpResponse with async body bridge
   */
  private HttpResponse<AsyncBody> toFabricResponse(HttpClientResponse resp,
      AsyncBody.Consumer<List<ByteBuffer>> consumer) {
    Vertx5AsyncBody asyncBody = new Vertx5AsyncBody(resp, consumer);
    return new Vertx5HttpResponse(asyncBody, resp, request);
  }

  /**
   * Converts Vert.x MultiMap headers to standard Map<String, List<String>> format.
   * Preserves multiple values for the same header key.
   * 
   * @param multiMap Vert.x MultiMap containing headers
   * @return Map with header names as keys and value lists
   */
  static Map<String, List<String>> toHeadersMap(MultiMap multiMap) {
    Map<String, List<String>> headers = new LinkedHashMap<>();
    multiMap.names().forEach(k -> headers.put(k, multiMap.getAll(k)));
    return headers;
  }
}
