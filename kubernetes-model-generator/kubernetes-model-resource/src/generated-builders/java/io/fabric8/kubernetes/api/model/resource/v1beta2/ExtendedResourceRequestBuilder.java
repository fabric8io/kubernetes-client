package io.fabric8.kubernetes.api.model.resource.v1beta2;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ExtendedResourceRequestBuilder extends ExtendedResourceRequestFluent<ExtendedResourceRequestBuilder> implements VisitableBuilder<ExtendedResourceRequest,ExtendedResourceRequestBuilder>{

  ExtendedResourceRequestFluent<?> fluent;

  public ExtendedResourceRequestBuilder() {
    this(new ExtendedResourceRequest());
  }
  
  public ExtendedResourceRequestBuilder(ExtendedResourceRequestFluent<?> fluent) {
    this(fluent, new ExtendedResourceRequest());
  }
  
  public ExtendedResourceRequestBuilder(ExtendedResourceRequest instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ExtendedResourceRequestBuilder(ExtendedResourceRequestFluent<?> fluent,ExtendedResourceRequest instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ExtendedResourceRequest build() {
    ExtendedResourceRequest buildable = new ExtendedResourceRequest(fluent.buildCapacity());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}