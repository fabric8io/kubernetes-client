package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayClusterSpecBuilder extends RayClusterSpecFluent<RayClusterSpecBuilder> implements VisitableBuilder<RayClusterSpec,RayClusterSpecBuilder>{

  RayClusterSpecFluent<?> fluent;

  public RayClusterSpecBuilder() {
    this(new RayClusterSpec());
  }
  
  public RayClusterSpecBuilder(RayClusterSpecFluent<?> fluent) {
    this(fluent, new RayClusterSpec());
  }
  
  public RayClusterSpecBuilder(RayClusterSpec instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayClusterSpecBuilder(RayClusterSpecFluent<?> fluent,RayClusterSpec instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayClusterSpec build() {
    RayClusterSpec buildable = new RayClusterSpec(fluent.buildAuthOptions(), fluent.buildAutoscalerOptions(), fluent.getEnableInTreeAutoscaling(), fluent.buildGcsFaultToleranceOptions(), fluent.buildHeadGroupSpec(), fluent.getHeadServiceAnnotations(), fluent.buildHistoryServerOptions(), fluent.getIdleSuspend(), fluent.buildIdleTerminationOptions(), fluent.getManagedBy(), fluent.buildNetworkPolicy(), fluent.getRayVersion(), fluent.getSuspend(), fluent.buildTlsOptions(), fluent.buildUpgradeStrategy(), fluent.buildWorkerGroupSpecs());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}