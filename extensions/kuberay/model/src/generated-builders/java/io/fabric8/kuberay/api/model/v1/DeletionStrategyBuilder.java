package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class DeletionStrategyBuilder extends DeletionStrategyFluent<DeletionStrategyBuilder> implements VisitableBuilder<DeletionStrategy,DeletionStrategyBuilder>{

  DeletionStrategyFluent<?> fluent;

  public DeletionStrategyBuilder() {
    this(new DeletionStrategy());
  }
  
  public DeletionStrategyBuilder(DeletionStrategyFluent<?> fluent) {
    this(fluent, new DeletionStrategy());
  }
  
  public DeletionStrategyBuilder(DeletionStrategy instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public DeletionStrategyBuilder(DeletionStrategyFluent<?> fluent,DeletionStrategy instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public DeletionStrategy build() {
    DeletionStrategy buildable = new DeletionStrategy(fluent.buildDeletionRules(), fluent.buildOnFailure(), fluent.buildOnSuccess());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}