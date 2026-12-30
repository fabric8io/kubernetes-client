package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class CollectorOptionsBuilder extends CollectorOptionsFluent<CollectorOptionsBuilder> implements VisitableBuilder<CollectorOptions,CollectorOptionsBuilder>{

  CollectorOptionsFluent<?> fluent;

  public CollectorOptionsBuilder() {
    this(new CollectorOptions());
  }
  
  public CollectorOptionsBuilder(CollectorOptionsFluent<?> fluent) {
    this(fluent, new CollectorOptions());
  }
  
  public CollectorOptionsBuilder(CollectorOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public CollectorOptionsBuilder(CollectorOptionsFluent<?> fluent,CollectorOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public CollectorOptions build() {
    CollectorOptions buildable = new CollectorOptions(fluent.buildEnv(), fluent.getImage(), fluent.getImagePullPolicy(), fluent.buildResources(), fluent.getSecurityContext());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}