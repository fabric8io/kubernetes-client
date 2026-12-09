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
package io.fabric8.kubernetes.client.jetty;

import org.eclipse.jetty.client.HttpClient;
import org.eclipse.jetty.client.HttpDestination;
import org.eclipse.jetty.client.HttpProxy;
import org.eclipse.jetty.client.Origin;
import org.eclipse.jetty.client.ProxyAuthenticationProtocolHandler;
import org.eclipse.jetty.client.ProxyConfiguration;
import org.eclipse.jetty.client.api.Request;
import org.eclipse.jetty.client.api.Response;

import java.util.List;

/**
 * Answers a 407 only when the HTTP proxy sent it, like Jetty 12: for the CONNECT that opens a tunnel, or for a request
 * the proxy reads. Jetty 11's handler answers any 407, also one the server sends through the tunnel (e.g. through
 * pods/proxy), with the proxy credentials, which then reach that server.
 */
final class TunnelAwareProxyAuthenticationProtocolHandler extends ProxyAuthenticationProtocolHandler {

  TunnelAwareProxyAuthenticationProtocolHandler(HttpClient client) {
    super(client);
  }

  @Override
  public boolean accept(Request request, Response response) {
    return super.accept(request, response) && isSentToProxy(request);
  }

  private boolean isSentToProxy(Request request) {
    if (request instanceof HttpProxy.TunnelRequest) {
      return true;
    }
    final HttpDestination destination = (HttpDestination) getHttpClient().resolveDestination(request);
    final ProxyConfiguration.Proxy proxy = destination.getProxy();
    return proxy instanceof HttpProxy && !requiresTunnel((HttpProxy) proxy, destination.getOrigin());
  }

  /**
   * Jetty 11's package-private {@code HttpProxy#requiresTunnel}, which {@code HttpConnection#normalizeRequest} uses to
   * send a request to the proxy, or through a tunnel.
   */
  private static boolean requiresTunnel(HttpProxy proxy, Origin serverOrigin) {
    if (HttpClient.isSchemeSecure(serverOrigin.getScheme())) {
      return true;
    }
    final Origin.Protocol serverProtocol = serverOrigin.getProtocol();
    if (serverProtocol == null) {
      return true;
    }
    final List<String> serverProtocols = serverProtocol.getProtocols();
    return proxy.getProtocol().getProtocols().stream().noneMatch(p -> protocolMatches(p, serverProtocols));
  }

  private static boolean protocolMatches(String protocol, List<String> protocols) {
    return protocols.stream().anyMatch(p -> protocol.equalsIgnoreCase(p) || (isHttp2(p) && isHttp2(protocol)));
  }

  private static boolean isHttp2(String protocol) {
    return "h2".equalsIgnoreCase(protocol) || "h2c".equalsIgnoreCase(protocol);
  }
}
