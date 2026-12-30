package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class HeadInfoBuilder extends HeadInfoFluent<HeadInfoBuilder> implements VisitableBuilder<HeadInfo,HeadInfoBuilder>{

  HeadInfoFluent<?> fluent;

  public HeadInfoBuilder() {
    this(new HeadInfo());
  }
  
  public HeadInfoBuilder(HeadInfoFluent<?> fluent) {
    this(fluent, new HeadInfo());
  }
  
  public HeadInfoBuilder(HeadInfo instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public HeadInfoBuilder(HeadInfoFluent<?> fluent,HeadInfo instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public HeadInfo build() {
    HeadInfo buildable = new HeadInfo(fluent.getPodIP(), fluent.getPodName(), fluent.getServiceIP(), fluent.getServiceName());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}