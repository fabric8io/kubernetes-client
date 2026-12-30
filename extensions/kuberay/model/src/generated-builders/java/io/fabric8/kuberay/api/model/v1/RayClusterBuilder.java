package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayClusterBuilder extends RayClusterFluent<RayClusterBuilder> implements VisitableBuilder<RayCluster,RayClusterBuilder>{

  RayClusterFluent<?> fluent;

  public RayClusterBuilder() {
    this(new RayCluster());
  }
  
  public RayClusterBuilder(RayClusterFluent<?> fluent) {
    this(fluent, new RayCluster());
  }
  
  public RayClusterBuilder(RayCluster instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayClusterBuilder(RayClusterFluent<?> fluent,RayCluster instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayCluster build() {
    RayCluster buildable = new RayCluster(fluent.getApiVersion(), fluent.getKind(), fluent.buildMetadata(), fluent.buildSpec(), fluent.buildStatus());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}