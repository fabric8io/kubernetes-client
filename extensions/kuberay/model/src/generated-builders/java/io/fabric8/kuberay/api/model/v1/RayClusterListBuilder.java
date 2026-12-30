package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayClusterListBuilder extends RayClusterListFluent<RayClusterListBuilder> implements VisitableBuilder<RayClusterList,RayClusterListBuilder>{

  RayClusterListFluent<?> fluent;

  public RayClusterListBuilder() {
    this(new RayClusterList());
  }
  
  public RayClusterListBuilder(RayClusterListFluent<?> fluent) {
    this(fluent, new RayClusterList());
  }
  
  public RayClusterListBuilder(RayClusterList instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayClusterListBuilder(RayClusterListFluent<?> fluent,RayClusterList instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayClusterList build() {
    RayClusterList buildable = new RayClusterList(fluent.getApiVersion(), fluent.buildItems(), fluent.getKind(), fluent.getMetadata());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}