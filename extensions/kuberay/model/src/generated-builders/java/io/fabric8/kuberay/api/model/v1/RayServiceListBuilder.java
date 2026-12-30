package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayServiceListBuilder extends RayServiceListFluent<RayServiceListBuilder> implements VisitableBuilder<RayServiceList,RayServiceListBuilder>{

  RayServiceListFluent<?> fluent;

  public RayServiceListBuilder() {
    this(new RayServiceList());
  }
  
  public RayServiceListBuilder(RayServiceListFluent<?> fluent) {
    this(fluent, new RayServiceList());
  }
  
  public RayServiceListBuilder(RayServiceList instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayServiceListBuilder(RayServiceListFluent<?> fluent,RayServiceList instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayServiceList build() {
    RayServiceList buildable = new RayServiceList(fluent.getApiVersion(), fluent.buildItems(), fluent.getKind(), fluent.getMetadata());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}