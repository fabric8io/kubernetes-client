package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayServiceBuilder extends RayServiceFluent<RayServiceBuilder> implements VisitableBuilder<RayService,RayServiceBuilder>{

  RayServiceFluent<?> fluent;

  public RayServiceBuilder() {
    this(new RayService());
  }
  
  public RayServiceBuilder(RayServiceFluent<?> fluent) {
    this(fluent, new RayService());
  }
  
  public RayServiceBuilder(RayService instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayServiceBuilder(RayServiceFluent<?> fluent,RayService instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayService build() {
    RayService buildable = new RayService(fluent.getApiVersion(), fluent.getKind(), fluent.buildMetadata(), fluent.buildSpec(), fluent.buildStatus());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}