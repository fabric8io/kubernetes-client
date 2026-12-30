package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class TLSOptionsBuilder extends TLSOptionsFluent<TLSOptionsBuilder> implements VisitableBuilder<TLSOptions,TLSOptionsBuilder>{

  TLSOptionsFluent<?> fluent;

  public TLSOptionsBuilder() {
    this(new TLSOptions());
  }
  
  public TLSOptionsBuilder(TLSOptionsFluent<?> fluent) {
    this(fluent, new TLSOptions());
  }
  
  public TLSOptionsBuilder(TLSOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public TLSOptionsBuilder(TLSOptionsFluent<?> fluent,TLSOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public TLSOptions build() {
    TLSOptions buildable = new TLSOptions(fluent.getEnabled());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}