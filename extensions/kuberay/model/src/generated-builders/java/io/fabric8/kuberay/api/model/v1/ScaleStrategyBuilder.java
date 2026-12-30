package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ScaleStrategyBuilder extends ScaleStrategyFluent<ScaleStrategyBuilder> implements VisitableBuilder<ScaleStrategy,ScaleStrategyBuilder>{

  ScaleStrategyFluent<?> fluent;

  public ScaleStrategyBuilder() {
    this(new ScaleStrategy());
  }
  
  public ScaleStrategyBuilder(ScaleStrategyFluent<?> fluent) {
    this(fluent, new ScaleStrategy());
  }
  
  public ScaleStrategyBuilder(ScaleStrategy instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ScaleStrategyBuilder(ScaleStrategyFluent<?> fluent,ScaleStrategy instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ScaleStrategy build() {
    ScaleStrategy buildable = new ScaleStrategy(fluent.buildScaleGate(), fluent.getWorkersToDelete());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}