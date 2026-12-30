package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayJobListBuilder extends RayJobListFluent<RayJobListBuilder> implements VisitableBuilder<RayJobList,RayJobListBuilder>{

  RayJobListFluent<?> fluent;

  public RayJobListBuilder() {
    this(new RayJobList());
  }
  
  public RayJobListBuilder(RayJobListFluent<?> fluent) {
    this(fluent, new RayJobList());
  }
  
  public RayJobListBuilder(RayJobList instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayJobListBuilder(RayJobListFluent<?> fluent,RayJobList instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayJobList build() {
    RayJobList buildable = new RayJobList(fluent.getApiVersion(), fluent.buildItems(), fluent.getKind(), fluent.getMetadata());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}