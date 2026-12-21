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
package io.fabric8.kubernetes.client.dsl;

import io.fabric8.kubernetes.api.model.scheduling.v1beta1.CompositePodGroup;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.CompositePodGroupList;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PodGroup;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PodGroupList;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PriorityClass;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.PriorityClassList;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.Workload;
import io.fabric8.kubernetes.api.model.scheduling.v1beta1.WorkloadList;
import io.fabric8.kubernetes.client.Client;

public interface V1beta1SchedulingAPIGroupDSL extends Client {
  NonNamespaceOperation<PriorityClass, PriorityClassList, Resource<PriorityClass>> priorityClasses();

  /**
   * API entrypoint for scheduling.k8s.io/v1beta1 PodGroup (namespaced)
   *
   * @return {@link MixedOperation} for PodGroup
   */
  MixedOperation<PodGroup, PodGroupList, Resource<PodGroup>> podGroups();

  /**
   * Operations for namespaced {@code scheduling.k8s.io/v1beta1} CompositePodGroups.
   * Use {@link AnyNamespaceable#inAnyNamespace()} to list or watch across namespaces.
   * The cluster must enable the {@code CompositePodGroup} feature gate and serve this API version.
   *
   * @return {@link MixedOperation} for CompositePodGroup
   */
  MixedOperation<CompositePodGroup, CompositePodGroupList, Resource<CompositePodGroup>> compositePodGroups();

  /**
   * API entrypoint for scheduling.k8s.io/v1beta1 Workload (namespaced)
   *
   * @return {@link MixedOperation} for Workload
   */
  MixedOperation<Workload, WorkloadList, Resource<Workload>> workloads();
}
