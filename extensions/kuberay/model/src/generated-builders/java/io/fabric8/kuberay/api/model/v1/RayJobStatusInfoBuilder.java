package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayJobStatusInfoBuilder extends RayJobStatusInfoFluent<RayJobStatusInfoBuilder> implements VisitableBuilder<RayJobStatusInfo,RayJobStatusInfoBuilder>{

  RayJobStatusInfoFluent<?> fluent;

  public RayJobStatusInfoBuilder() {
    this(new RayJobStatusInfo());
  }
  
  public RayJobStatusInfoBuilder(RayJobStatusInfoFluent<?> fluent) {
    this(fluent, new RayJobStatusInfo());
  }
  
  public RayJobStatusInfoBuilder(RayJobStatusInfo instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayJobStatusInfoBuilder(RayJobStatusInfoFluent<?> fluent,RayJobStatusInfo instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayJobStatusInfo build() {
    RayJobStatusInfo buildable = new RayJobStatusInfo(fluent.getEndTime(), fluent.getStartTime());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}