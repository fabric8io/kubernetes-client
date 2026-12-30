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
package io.fabric8.kubernetes.client.impl;

import io.fabric8.kubernetes.api.model.scheduling.v1beta1.CompositePodGroup;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.CompositePodGroupList;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PodGroup;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PodGroupList;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PriorityClass;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PriorityClassList;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.Workload;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.WorkloadList;
import io.fabric8.kubernetes.client.dsl.MixedOperation;
import io.fabric8.kubernetes.client.dsl.NonNamespaceOperation;
import io.fabric8.kubernetes.client.dsl.Resource;
import io.fabric8.kubernetes.client.dsl.V1beta1SchedulingAPIGroupDSL;
import io.fabric8.kubernetes.client.extension.ClientAdapter;

public class V1beta1SchedulingAPIGroupClient extends ClientAdapter<V1beta1SchedulingAPIGroupClient>
    implements V1beta1SchedulingAPIGroupDSL {

  @Override
  public NonNamespaceOperation<PriorityClass, PriorityClassList, Resource<PriorityClass>> priorityClasses() {
    return resources(PriorityClass.class, PriorityClassList.class);
  }

  @Override
  public MixedOperation<PodGroup, PodGroupList, Resource<PodGroup>> podGroups() {
    return resources(PodGroup.class, PodGroupList.class);
  }

  @Override
  public MixedOperation<CompositePodGroup, CompositePodGroupList, Resource<CompositePodGroup>> compositePodGroups() {
    return resources(CompositePodGroup.class, CompositePodGroupList.class);
  }

  @Override
  public MixedOperation<Workload, WorkloadList, Resource<Workload>> workloads() {
    return resources(Workload.class, WorkloadList.class);
  }

  @Override
  public V1beta1SchedulingAPIGroupClient newInstance() {
    return new V1beta1SchedulingAPIGroupClient();
  }
}
