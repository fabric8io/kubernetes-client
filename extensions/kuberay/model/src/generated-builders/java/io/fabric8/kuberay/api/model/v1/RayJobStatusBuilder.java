package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayJobStatusBuilder extends RayJobStatusFluent<RayJobStatusBuilder> implements VisitableBuilder<RayJobStatus,RayJobStatusBuilder>{

  RayJobStatusFluent<?> fluent;

  public RayJobStatusBuilder() {
    this(new RayJobStatus());
  }
  
  public RayJobStatusBuilder(RayJobStatusFluent<?> fluent) {
    this(fluent, new RayJobStatus());
  }
  
  public RayJobStatusBuilder(RayJobStatus instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayJobStatusBuilder(RayJobStatusFluent<?> fluent,RayJobStatus instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayJobStatus build() {
    RayJobStatus buildable = new RayJobStatus(fluent.getDashboardURL(), fluent.getEndTime(), fluent.getFailed(), fluent.getJobDeploymentStatus(), fluent.getJobId(), fluent.getJobStatus(), fluent.getJobStatusCheckFailureStartTime(), fluent.getMessage(), fluent.getObservedGeneration(), fluent.getRayClusterName(), fluent.buildRayClusterStatus(), fluent.buildRayJobInfo(), fluent.getReason(), fluent.getStartTime(), fluent.getSucceeded());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}