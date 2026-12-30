package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class DeletionConditionBuilder extends DeletionConditionFluent<DeletionConditionBuilder> implements VisitableBuilder<DeletionCondition,DeletionConditionBuilder>{

  DeletionConditionFluent<?> fluent;

  public DeletionConditionBuilder() {
    this(new DeletionCondition());
  }
  
  public DeletionConditionBuilder(DeletionConditionFluent<?> fluent) {
    this(fluent, new DeletionCondition());
  }
  
  public DeletionConditionBuilder(DeletionCondition instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public DeletionConditionBuilder(DeletionConditionFluent<?> fluent,DeletionCondition instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public DeletionCondition build() {
    DeletionCondition buildable = new DeletionCondition(fluent.getJobDeploymentStatus(), fluent.getJobStatus(), fluent.getTtlSeconds());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}