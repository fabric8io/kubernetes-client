package io.fabric8.kubernetes.api.model;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class PodVolumeStatusBuilder extends PodVolumeStatusFluent<PodVolumeStatusBuilder> implements VisitableBuilder<PodVolumeStatus,PodVolumeStatusBuilder>{

  PodVolumeStatusFluent<?> fluent;

  public PodVolumeStatusBuilder() {
    this(new PodVolumeStatus());
  }
  
  public PodVolumeStatusBuilder(PodVolumeStatusFluent<?> fluent) {
    this(fluent, new PodVolumeStatus());
  }
  
  public PodVolumeStatusBuilder(PodVolumeStatus instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public PodVolumeStatusBuilder(PodVolumeStatusFluent<?> fluent,PodVolumeStatus instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public PodVolumeStatus build() {
    PodVolumeStatus buildable = new PodVolumeStatus(fluent.buildHealthStatus(), fluent.getHostPhase(), fluent.getName());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}