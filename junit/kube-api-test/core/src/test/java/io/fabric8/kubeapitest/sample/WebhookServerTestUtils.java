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
package io.fabric8.kubeapitest.sample;

import io.fabric8.kubernetes.api.model.HasMetadata;
import io.fabric8.kubernetes.api.model.admission.v1.AdmissionRequest;
import io.fabric8.kubernetes.api.model.admission.v1.AdmissionReview;
import io.fabric8.kubernetes.client.utils.Serialization;
import io.fabric8.mockwebserver.http.MockResponse;
import io.fabric8.mockwebserver.http.RecordedRequest;
import org.awaitility.Awaitility;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Base64;
import java.util.Objects;
import java.util.function.BooleanSupplier;

/**
 * Utility methods for webhook testing.
 * These methods help with common webhook operations like parsing requests and creating responses.
 */
public final class WebhookServerTestUtils {

  private WebhookServerTestUtils() {
    // Utility class
  }

  /**
   * Creates a JSON MockResponse from an object.
   *
   * @param responseObject the object to serialize as JSON
   * @return a MockResponse with JSON content type and serialized body
   */
  public static MockResponse createJsonResponse(Object responseObject) {
    return new MockResponse()
        .setResponseCode(200)
        .setHeader("Content-Type", "application/json")
        .setBody(Serialization.asJson(responseObject));
  }

  /**
   * Extracts the resource object from an AdmissionRequest, handling DELETE operations.
   *
   * @param admissionRequest the admission request
   * @return the resource object (oldObject for DELETE, object for other operations)
   */
  public static Object getResourceFromAdmissionRequest(AdmissionRequest admissionRequest) {
    return Objects.equals("DELETE", admissionRequest.getOperation())
        ? admissionRequest.getOldObject()
        : admissionRequest.getObject();
  }

  /**
   * Deserializes an AdmissionReview from the request body.
   *
   * @param request the recorded HTTP request
   * @return the deserialized AdmissionReview
   */
  public static AdmissionReview parseAdmissionReview(RecordedRequest request) {
    String body = request.getUtf8Body();
    return Serialization.unmarshal(body, AdmissionReview.class);
  }

  /**
   * Casts a resource to HasMetadata if possible.
   *
   * @param resource the resource object
   * @return the resource as HasMetadata, or null if not applicable
   */
  public static HasMetadata asHasMetadata(Object resource) {
    return resource instanceof HasMetadata ? (HasMetadata) resource : null;
  }

  /**
   * Reads the certificate from the given path and returns it as a Base64-encoded string
   * suitable for use in webhook configurations.
   *
   * @param certPath the path to the PEM certificate file
   * @return Base64-encoded certificate string
   */
  public static String getEncodedCertificate(String certPath) throws IOException {
    String cert = Files.readString(Path.of(certPath), StandardCharsets.UTF_8);
    return Base64.getEncoder().encodeToString(cert.getBytes(StandardCharsets.UTF_8));
  }

  /**
   * Waits until a just-registered admission webhook handles requests.
   * <p>
   * kube-apiserver reads webhook configurations from an informer cache that the configuration
   * write reaches asynchronously, and it exposes no signal for when a configuration is active
   * (the upstream e2e suite polls a marker request for the same reason). Once a probe sees the
   * webhook, every later request does too, as long as the configuration is not changed.
   *
   * @param webhookHandled a side-effect-free (dry-run) request that returns true once the webhook handled it
   */
  public static void awaitWebhookActive(BooleanSupplier webhookHandled) {
    Awaitility.await("webhook configuration active")
        .atMost(Duration.ofSeconds(30))
        .pollDelay(Duration.ZERO)
        .pollInterval(Duration.ofMillis(50))
        .until(webhookHandled::getAsBoolean);
  }
}
