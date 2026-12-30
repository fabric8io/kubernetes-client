package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayServiceStatusBuilder extends RayServiceStatusFluent<RayServiceStatusBuilder> implements VisitableBuilder<RayServiceStatus,RayServiceStatusBuilder>{

  RayServiceStatusFluent<?> fluent;

  public RayServiceStatusBuilder() {
    this(new RayServiceStatus());
  }
  
  public RayServiceStatusBuilder(RayServiceStatusFluent<?> fluent) {
    this(fluent, new RayServiceStatus());
  }
  
  public RayServiceStatusBuilder(RayServiceStatus instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayServiceStatusBuilder(RayServiceStatusFluent<?> fluent,RayServiceStatus instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayServiceStatus build() {
    RayServiceStatus buildable = new RayServiceStatus(fluent.getApplicationStatuses(), fluent.getLastTrafficMigratedTime(), fluent.getRayClusterName(), fluent.buildRayClusterStatus(), fluent.getTargetCapacity(), fluent.getTrafficRoutedPercent());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}