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
package io.fabric8.kuberay.client;

import io.fabric8.kuberay.api.model.v1.RayCluster;
import io.fabric8.kuberay.api.model.v1.RayClusterList;
import io.fabric8.kuberay.api.model.v1.RayJob;
import io.fabric8.kuberay.api.model.v1.RayJobList;
import io.fabric8.kuberay.api.model.v1.RayService;
import io.fabric8.kuberay.api.model.v1.RayServiceList;
import io.fabric8.kubernetes.client.Client;
import io.fabric8.kubernetes.client.Config;
import io.fabric8.kubernetes.client.RequestConfig;
import io.fabric8.kubernetes.client.WithRequestCallable;
import io.fabric8.kubernetes.client.dsl.FunctionCallable;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.fabric8.kubernetes.client.extension.ExtensionRootClientAdapter;

public class DefaultKubeRayClient extends ExtensionRootClientAdapter<DefaultKubeRayClient>
    implements NamespacedKubeRayClient {

  public DefaultKubeRayClient() {
    super();
  }

  public DefaultKubeRayClient(Config configuration) {
    super(configuration);
  }

  public DefaultKubeRayClient(Client client) {
    super(client);
  }

  @Override
  protected DefaultKubeRayClient newInstance(Client client) {
    return new DefaultKubeRayClient(client);
  }

  @Override
  public FunctionCallable<NamespacedKubeRayClient> withRequestConfig(RequestConfig requestConfig) {
    return new WithRequestCallable<>(this, requestConfig);
  }

  @Override
  public MixedOperation<RayCluster, RayClusterList, Resource<RayCluster>> rayClusters() {
    return resources(RayCluster.class, RayClusterList.class);
  }

  @Override
  public MixedOperation<RayJob, RayJobList, Resource<RayJob>> rayJobs() {
    return resources(RayJob.class, RayJobList.class);
  }

  @Override
  public MixedOperation<RayService, RayServiceList, Resource<RayService>> rayServices() {
    return resources(RayService.class, RayServiceList.class);
  }
}
