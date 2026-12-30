package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class GatewayReferenceBuilder extends GatewayReferenceFluent<GatewayReferenceBuilder> implements VisitableBuilder<GatewayReference,GatewayReferenceBuilder>{

  GatewayReferenceFluent<?> fluent;

  public GatewayReferenceBuilder() {
    this(new GatewayReference());
  }
  
  public GatewayReferenceBuilder(GatewayReferenceFluent<?> fluent) {
    this(fluent, new GatewayReference());
  }
  
  public GatewayReferenceBuilder(GatewayReference instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public GatewayReferenceBuilder(GatewayReferenceFluent<?> fluent,GatewayReference instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public GatewayReference build() {
    GatewayReference buildable = new GatewayReference(fluent.getName(), fluent.getNamespace(), fluent.getPort(), fluent.getSectionName());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}