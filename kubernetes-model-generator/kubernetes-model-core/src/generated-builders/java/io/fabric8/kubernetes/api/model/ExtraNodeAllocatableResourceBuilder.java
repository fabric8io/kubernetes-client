package io.fabric8.kubernetes.api.model;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ExtraNodeAllocatableResourceBuilder extends ExtraNodeAllocatableResourceFluent<ExtraNodeAllocatableResourceBuilder> implements VisitableBuilder<ExtraNodeAllocatableResource,ExtraNodeAllocatableResourceBuilder>{

  ExtraNodeAllocatableResourceFluent<?> fluent;

  public ExtraNodeAllocatableResourceBuilder() {
    this(new ExtraNodeAllocatableResource());
  }
  
  public ExtraNodeAllocatableResourceBuilder(ExtraNodeAllocatableResourceFluent<?> fluent) {
    this(fluent, new ExtraNodeAllocatableResource());
  }
  
  public ExtraNodeAllocatableResourceBuilder(ExtraNodeAllocatableResource instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ExtraNodeAllocatableResourceBuilder(ExtraNodeAllocatableResourceFluent<?> fluent,ExtraNodeAllocatableResource instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ExtraNodeAllocatableResource build() {
    ExtraNodeAllocatableResource buildable = new ExtraNodeAllocatableResource(fluent.getContainerName(), fluent.getLimits(), fluent.getRequests());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}