package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class SubmitterConfigBuilder extends SubmitterConfigFluent<SubmitterConfigBuilder> implements VisitableBuilder<SubmitterConfig,SubmitterConfigBuilder>{

  SubmitterConfigFluent<?> fluent;

  public SubmitterConfigBuilder() {
    this(new SubmitterConfig());
  }
  
  public SubmitterConfigBuilder(SubmitterConfigFluent<?> fluent) {
    this(fluent, new SubmitterConfig());
  }
  
  public SubmitterConfigBuilder(SubmitterConfig instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public SubmitterConfigBuilder(SubmitterConfigFluent<?> fluent,SubmitterConfig instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public SubmitterConfig build() {
    SubmitterConfig buildable = new SubmitterConfig(fluent.getBackoffLimit());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}