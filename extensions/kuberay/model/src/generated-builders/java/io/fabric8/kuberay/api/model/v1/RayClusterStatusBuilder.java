package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayClusterStatusBuilder extends RayClusterStatusFluent<RayClusterStatusBuilder> implements VisitableBuilder<RayClusterStatus,RayClusterStatusBuilder>{

  RayClusterStatusFluent<?> fluent;

  public RayClusterStatusBuilder() {
    this(new RayClusterStatus());
  }
  
  public RayClusterStatusBuilder(RayClusterStatusFluent<?> fluent) {
    this(fluent, new RayClusterStatus());
  }
  
  public RayClusterStatusBuilder(RayClusterStatus instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayClusterStatusBuilder(RayClusterStatusFluent<?> fluent,RayClusterStatus instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayClusterStatus build() {
    RayClusterStatus buildable = new RayClusterStatus(fluent.getAvailableWorkerReplicas(), fluent.getConditions(), fluent.getDesiredCPU(), fluent.getDesiredGPU(), fluent.getDesiredMemory(), fluent.getDesiredTPU(), fluent.getDesiredWorkerReplicas(), fluent.getEndpoints(), fluent.buildHead(), fluent.getLastUpdateTime(), fluent.getMaxWorkerReplicas(), fluent.getMinWorkerReplicas(), fluent.getObservedGeneration(), fluent.getReadyWorkerReplicas(), fluent.getReason(), fluent.getState(), fluent.getStateTransitionTimes());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}