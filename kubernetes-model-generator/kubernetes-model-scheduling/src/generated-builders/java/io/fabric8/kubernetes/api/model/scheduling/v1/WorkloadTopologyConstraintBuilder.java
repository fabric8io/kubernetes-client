package io.fabric8.kubernetes.api.model.scheduling.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class WorkloadTopologyConstraintBuilder extends WorkloadTopologyConstraintFluent<WorkloadTopologyConstraintBuilder> implements VisitableBuilder<WorkloadTopologyConstraint,WorkloadTopologyConstraintBuilder>{

  WorkloadTopologyConstraintFluent<?> fluent;

  public WorkloadTopologyConstraintBuilder() {
    this(new WorkloadTopologyConstraint());
  }
  
  public WorkloadTopologyConstraintBuilder(WorkloadTopologyConstraintFluent<?> fluent) {
    this(fluent, new WorkloadTopologyConstraint());
  }
  
  public WorkloadTopologyConstraintBuilder(WorkloadTopologyConstraint instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public WorkloadTopologyConstraintBuilder(WorkloadTopologyConstraintFluent<?> fluent,WorkloadTopologyConstraint instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public WorkloadTopologyConstraint build() {
    WorkloadTopologyConstraint buildable = new WorkloadTopologyConstraint(fluent.getKey());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}