package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ScaleGateBuilder extends ScaleGateFluent<ScaleGateBuilder> implements VisitableBuilder<ScaleGate,ScaleGateBuilder>{

  ScaleGateFluent<?> fluent;

  public ScaleGateBuilder() {
    this(new ScaleGate());
  }
  
  public ScaleGateBuilder(ScaleGateFluent<?> fluent) {
    this(fluent, new ScaleGate());
  }
  
  public ScaleGateBuilder(ScaleGate instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ScaleGateBuilder(ScaleGateFluent<?> fluent,ScaleGate instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ScaleGate build() {
    ScaleGate buildable = new ScaleGate(fluent.getType());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}