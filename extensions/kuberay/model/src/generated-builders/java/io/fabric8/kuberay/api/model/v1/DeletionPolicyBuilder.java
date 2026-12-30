package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class DeletionPolicyBuilder extends DeletionPolicyFluent<DeletionPolicyBuilder> implements VisitableBuilder<DeletionPolicy,DeletionPolicyBuilder>{

  DeletionPolicyFluent<?> fluent;

  public DeletionPolicyBuilder() {
    this(new DeletionPolicy());
  }
  
  public DeletionPolicyBuilder(DeletionPolicyFluent<?> fluent) {
    this(fluent, new DeletionPolicy());
  }
  
  public DeletionPolicyBuilder(DeletionPolicy instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public DeletionPolicyBuilder(DeletionPolicyFluent<?> fluent,DeletionPolicy instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public DeletionPolicy build() {
    DeletionPolicy buildable = new DeletionPolicy(fluent.getPolicy());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}