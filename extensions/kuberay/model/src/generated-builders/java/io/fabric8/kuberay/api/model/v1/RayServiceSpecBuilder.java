package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayServiceSpecBuilder extends RayServiceSpecFluent<RayServiceSpecBuilder> implements VisitableBuilder<RayServiceSpec,RayServiceSpecBuilder>{

  RayServiceSpecFluent<?> fluent;

  public RayServiceSpecBuilder() {
    this(new RayServiceSpec());
  }
  
  public RayServiceSpecBuilder(RayServiceSpecFluent<?> fluent) {
    this(fluent, new RayServiceSpec());
  }
  
  public RayServiceSpecBuilder(RayServiceSpec instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayServiceSpecBuilder(RayServiceSpecFluent<?> fluent,RayServiceSpec instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayServiceSpec build() {
    RayServiceSpec buildable = new RayServiceSpec(fluent.getDeploymentUnhealthySecondThreshold(), fluent.getExcludeHeadPodFromServeSvc(), fluent.getManagedBy(), fluent.buildRayClusterConfig(), fluent.getRayClusterDeletionDelaySeconds(), fluent.getServeConfigV2(), fluent.getServeService(), fluent.getServiceUnhealthySecondThreshold(), fluent.getSuspend(), fluent.buildUpgradeStrategy());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}