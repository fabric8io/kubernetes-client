package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class WorkerGroupSpecBuilder extends WorkerGroupSpecFluent<WorkerGroupSpecBuilder> implements VisitableBuilder<WorkerGroupSpec,WorkerGroupSpecBuilder>{

  WorkerGroupSpecFluent<?> fluent;

  public WorkerGroupSpecBuilder() {
    this(new WorkerGroupSpec());
  }
  
  public WorkerGroupSpecBuilder(WorkerGroupSpecFluent<?> fluent) {
    this(fluent, new WorkerGroupSpec());
  }
  
  public WorkerGroupSpecBuilder(WorkerGroupSpec instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public WorkerGroupSpecBuilder(WorkerGroupSpecFluent<?> fluent,WorkerGroupSpec instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public WorkerGroupSpec build() {
    WorkerGroupSpec buildable = new WorkerGroupSpec(fluent.getGroupName(), fluent.getIdleTimeoutSeconds(), fluent.buildLabelRefs(), fluent.getLabels(), fluent.getMaxReplicas(), fluent.getMinReplicas(), fluent.getNumOfHosts(), fluent.getPriority(), fluent.getRayStartParams(), fluent.getReplicas(), fluent.getResources(), fluent.buildScaleStrategy(), fluent.getSuspend(), fluent.buildTemplate());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}