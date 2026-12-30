package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class IngressOptionsBuilder extends IngressOptionsFluent<IngressOptionsBuilder> implements VisitableBuilder<IngressOptions,IngressOptionsBuilder>{

  IngressOptionsFluent<?> fluent;

  public IngressOptionsBuilder() {
    this(new IngressOptions());
  }
  
  public IngressOptionsBuilder(IngressOptionsFluent<?> fluent) {
    this(fluent, new IngressOptions());
  }
  
  public IngressOptionsBuilder(IngressOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public IngressOptionsBuilder(IngressOptionsFluent<?> fluent,IngressOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public IngressOptions build() {
    IngressOptions buildable = new IngressOptions(fluent.getHost(), fluent.getPath(), fluent.getPathType(), fluent.getTls());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}