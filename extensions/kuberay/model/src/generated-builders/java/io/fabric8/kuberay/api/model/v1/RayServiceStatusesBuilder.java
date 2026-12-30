package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayServiceStatusesBuilder extends RayServiceStatusesFluent<RayServiceStatusesBuilder> implements VisitableBuilder<RayServiceStatuses,RayServiceStatusesBuilder>{

  RayServiceStatusesFluent<?> fluent;

  public RayServiceStatusesBuilder() {
    this(new RayServiceStatuses());
  }
  
  public RayServiceStatusesBuilder(RayServiceStatusesFluent<?> fluent) {
    this(fluent, new RayServiceStatuses());
  }
  
  public RayServiceStatusesBuilder(RayServiceStatuses instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayServiceStatusesBuilder(RayServiceStatusesFluent<?> fluent,RayServiceStatuses instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayServiceStatuses build() {
    RayServiceStatuses buildable = new RayServiceStatuses(fluent.buildActiveServiceStatus(), fluent.getConditions(), fluent.getLastUpdateTime(), fluent.getNumServeEndpoints(), fluent.getObservedGeneration(), fluent.buildPendingServiceStatus(), fluent.getServiceStatus());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}