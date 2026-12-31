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
package io.fabric8.kubernetes.client.server.mock;

import io.fabric8.kubernetes.api.model.APIGroupListBuilder;
import io.fabric8.kubernetes.api.model.APIResource;
import io.fabric8.kubernetes.api.model.APIResourceBuilder;
import io.fabric8.kubernetes.api.model.APIResourceListBuilder;
import io.fabric8.kubernetes.api.model.APIVersionsBuilder;
import io.fabric8.kubernetes.api.model.GroupVersionForDiscovery;
import io.fabric8.kubernetes.api.model.GroupVersionForDiscoveryBuilder;
import io.fabric8.kubernetes.api.model.HasMetadata;
import io.fabric8.kubernetes.api.model.KubernetesResource;
import io.fabric8.kubernetes.api.model.KubernetesResourceList;
import io.fabric8.kubernetes.client.dsl.base.CustomResourceDefinitionContext;
import io.fabric8.kubernetes.client.utils.ApiVersionUtil;
import io.fabric8.kubernetes.client.utils.KubernetesVersionPriority;
import io.fabric8.kubernetes.client.utils.Serialization;
import io.fabric8.kubernetes.client.utils.Utils;
import io.fabric8.mockwebserver.http.MockResponse;

import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.TreeMap;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

final class KubernetesDiscovery {
  private static final String DISCOVERY_GROUP = "apidiscovery.k8s.io";
  private static final String DISCOVERY_KIND = "APIGroupDiscoveryList";
  private static final Pattern RESOURCE_PATH = Pattern
      .compile("/api/(?<coreVersion>[^/]+)|/apis/(?<group>[^/]+)/(?<version>[^/]+)");
  private static final List<String> CRUD_VERBS = List.of("create", "delete", "deletecollection", "get",
      "list", "patch", "update", "watch");

  private final CustomResourceDefinitionProcessor crds;

  KubernetesDiscovery(CustomResourceDefinitionProcessor crds) {
    this.crds = crds;
  }

  String aggregatedVersion(String accept) {
    if (accept == null) {
      return null;
    }
    double selectedQuality = 0;
    String selectedVersion = null;
    for (String mediaType : accept.split(",")) {
      String[] parts = mediaType.split(";");
      String type = parts[0].trim();
      if (!"application/json".equalsIgnoreCase(type) && !"application/*".equalsIgnoreCase(type)
          && !"*/*".equals(type)) {
        continue;
      }
      Map<String, String> parameters = mediaTypeParameters(parts);
      String version = parameters.get("v");
      boolean aggregated = "application/json".equalsIgnoreCase(type)
          && DISCOVERY_GROUP.equals(parameters.get("g")) && DISCOVERY_KIND.equals(parameters.get("as"))
          && ("v2".equals(version) || "v2beta1".equals(version));
      double quality = quality(parameters.get("q"));
      if ((aggregated || !parameters.containsKey("as")) && quality > selectedQuality) {
        selectedQuality = quality;
        selectedVersion = aggregated ? version : null;
      }
    }
    return selectedVersion;
  }

  private static Map<String, String> mediaTypeParameters(String[] parts) {
    Map<String, String> parameters = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    for (int index = 1; index < parts.length; index++) {
      String[] pair = parts[index].trim().split("=", 2);
      if (pair.length == 2) {
        parameters.put(pair[0].trim(), pair[1].trim().replace("\"", ""));
      }
    }
    return parameters;
  }

  private static double quality(String value) {
    if (value == null) {
      return 1;
    }
    try {
      double quality = Double.parseDouble(value);
      return quality > 0 && quality <= 1 ? quality : 0;
    } catch (NumberFormatException ignored) {
      return 0;
    }
  }

  MockResponse get(String requestPath, String aggregatedVersion) {
    String path = normalizeDiscoveryPath(requestPath);
    if ("/api".equals(path) || "/apis".equals(path)) {
      boolean core = "/api".equals(path);
      var groups = resourcesByGroup();
      if (aggregatedVersion != null) {
        String apiVersion = DISCOVERY_GROUP + "/" + aggregatedVersion;
        var items = groups.entrySet().stream()
            .filter(group -> core == group.getKey().isEmpty())
            .map(group -> Map.of("metadata", Map.of("name", group.getKey()), "versions", versions(group.getValue())
                .stream().map(version -> Map.of("version", version, "freshness", "Current", "resources",
                    group.getValue().get(version).values().stream()
                        .map(resource -> aggregatedResource(group.getKey(), version, resource)).toList()))
                .toList()))
            .toList();
        return json(Map.of("apiVersion", apiVersion, "kind", DISCOVERY_KIND, "items", items))
            .setHeader("Content-Type", "application/json;g=" + DISCOVERY_GROUP + ";v=" + aggregatedVersion
                + ";as=" + DISCOVERY_KIND)
            .setHeader("Vary", "Accept");
      }
      if (core) {
        return json(new APIVersionsBuilder().withVersions(versions(groups.getOrDefault("", Map.of()))).build())
            .setHeader("Vary", "Accept");
      }
      var response = new APIGroupListBuilder();
      groups.forEach((group, resources) -> {
        if (!group.isEmpty()) {
          List<GroupVersionForDiscovery> versions = versions(resources).stream()
              .map(version -> new GroupVersionForDiscoveryBuilder().withVersion(version)
                  .withGroupVersion(ApiVersionUtil.joinApiGroupAndVersion(group, version)).build())
              .toList();
          response.addNewGroup().withName(group).withVersions(versions).withPreferredVersion(versions.get(0)).endGroup();
        }
      });
      return json(response.build()).setHeader("Vary", "Accept");
    }

    var matcher = RESOURCE_PATH.matcher(path);
    if (aggregatedVersion != null || !matcher.matches()) {
      return null;
    }
    String group = matcher.group("group");
    String version = matcher.group(group == null ? "coreVersion" : "version");
    var resources = resourcesByGroup().getOrDefault(group == null ? "" : group, Map.of())
        .getOrDefault(version, Map.of());
    return json(new APIResourceListBuilder().withGroupVersion(ApiVersionUtil.joinApiGroupAndVersion(group, version))
        .withResources(List.copyOf(resources.values())).build());
  }

  private static String normalizeDiscoveryPath(String requestPath) {
    int queryStart = requestPath.indexOf('?');
    int pathEnd = queryStart < 0 ? requestPath.length() : queryStart;
    while (pathEnd > 0 && requestPath.charAt(pathEnd - 1) == '/') {
      pathEnd--;
    }
    return requestPath.substring(0, pathEnd);
  }

  private static List<String> versions(Map<String, ?> group) {
    return KubernetesVersionPriority.sortByPriority(List.copyOf(group.keySet()), version -> version);
  }

  private Map<String, Map<String, Map<String, APIResource>>> resourcesByGroup() {
    Map<String, Map<String, Map<String, APIResource>>> groups = new TreeMap<>();
    ModelResources.ALL.forEach((group, versions) -> {
      Map<String, Map<String, APIResource>> copy = new TreeMap<>();
      versions.forEach((version, resources) -> copy.put(version, new TreeMap<>(resources)));
      groups.put(group, copy);
    });
    for (CustomResourceDefinitionContext crd : crds.getContexts()) {
      if (crd.getVersion() != null && crd.getKind() != null) {
        addResource(groups, crd.getGroup(), crd.getVersion(), new APIResourceBuilder()
            .withName(crd.getPlural()).withKind(crd.getKind()).withNamespaced(crd.isNamespaceScoped())
            .withVerbs(CRUD_VERBS).build());
      }
    }
    return groups;
  }

  private static void addResource(Map<String, Map<String, Map<String, APIResource>>> groups, String group, String version,
      APIResource resource) {
    groups.computeIfAbsent(group == null ? "" : group, ignored -> new TreeMap<>())
        .computeIfAbsent(version, ignored -> new TreeMap<>()).put(resource.getName(), resource);
  }

  private static Map<String, Object> aggregatedResource(String group, String version, APIResource resource) {
    return Map.of("resource", resource.getName(), "singularResource", resource.getSingularName() == null ? ""
        : resource.getSingularName(), "scope", Boolean.TRUE.equals(resource.getNamespaced()) ? "Namespaced" : "Cluster",
        "responseKind", Map.of("group", group, "version", version, "kind", resource.getKind()),
        "verbs", resource.getVerbs());
  }

  private static MockResponse json(Object response) {
    return new MockResponse().setResponseCode(HttpURLConnection.HTTP_OK)
        .setHeader("Content-Type", "application/json").setBody(Serialization.asJson(response));
  }

  private static final class ModelResources {
    private static final Map<String, Map<String, Map<String, APIResource>>> ALL = load();

    private static Map<String, Map<String, Map<String, APIResource>>> load() {
      var providers = ServiceLoader.load(KubernetesResource.class).stream().map(ServiceLoader.Provider::type).toList();
      var listTypes = providers.stream().filter(KubernetesResourceList.class::isAssignableFrom)
          .map(Class::getName).collect(Collectors.toSet());
      Map<String, Map<String, Map<String, APIResource>>> groups = new TreeMap<>();
      for (var type : providers) {
        String version = HasMetadata.getVersion(type);
        if (version != null && HasMetadata.class.isAssignableFrom(type) && listTypes.contains(type.getName() + "List")) {
          addResource(groups, HasMetadata.getGroup(type), version, new APIResourceBuilder()
              .withName(HasMetadata.getPlural(type)).withSingularName(HasMetadata.getSingular(type))
              .withKind(HasMetadata.getKind(type)).withNamespaced(Utils.isResourceNamespaced(type))
              .withVerbs(CRUD_VERBS).build());
        }
      }
      return groups;
    }
  }
}
