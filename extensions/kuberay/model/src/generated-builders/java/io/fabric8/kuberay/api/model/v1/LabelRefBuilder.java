package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class LabelRefBuilder extends LabelRefFluent<LabelRefBuilder> implements VisitableBuilder<LabelRef,LabelRefBuilder>{

  LabelRefFluent<?> fluent;

  public LabelRefBuilder() {
    this(new LabelRef());
  }
  
  public LabelRefBuilder(LabelRefFluent<?> fluent) {
    this(fluent, new LabelRef());
  }
  
  public LabelRefBuilder(LabelRef instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public LabelRefBuilder(LabelRefFluent<?> fluent,LabelRef instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public LabelRef build() {
    LabelRef buildable = new LabelRef(fluent.getName(), fluent.buildValueFrom());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}