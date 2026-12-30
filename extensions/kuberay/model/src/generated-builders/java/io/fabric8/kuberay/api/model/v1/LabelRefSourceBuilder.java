package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class LabelRefSourceBuilder extends LabelRefSourceFluent<LabelRefSourceBuilder> implements VisitableBuilder<LabelRefSource,LabelRefSourceBuilder>{

  LabelRefSourceFluent<?> fluent;

  public LabelRefSourceBuilder() {
    this(new LabelRefSource());
  }
  
  public LabelRefSourceBuilder(LabelRefSourceFluent<?> fluent) {
    this(fluent, new LabelRefSource());
  }
  
  public LabelRefSourceBuilder(LabelRefSource instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public LabelRefSourceBuilder(LabelRefSourceFluent<?> fluent,LabelRefSource instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public LabelRefSource build() {
    LabelRefSource buildable = new LabelRefSource(fluent.buildNodeRef());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}