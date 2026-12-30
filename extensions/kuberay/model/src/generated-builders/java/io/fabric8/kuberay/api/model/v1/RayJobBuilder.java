package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayJobBuilder extends RayJobFluent<RayJobBuilder> implements VisitableBuilder<RayJob,RayJobBuilder>{

  RayJobFluent<?> fluent;

  public RayJobBuilder() {
    this(new RayJob());
  }
  
  public RayJobBuilder(RayJobFluent<?> fluent) {
    this(fluent, new RayJob());
  }
  
  public RayJobBuilder(RayJob instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayJobBuilder(RayJobFluent<?> fluent,RayJob instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayJob build() {
    RayJob buildable = new RayJob(fluent.getApiVersion(), fluent.getKind(), fluent.buildMetadata(), fluent.buildSpec(), fluent.buildStatus());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}