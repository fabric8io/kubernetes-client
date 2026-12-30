package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class HeadGroupSpecBuilder extends HeadGroupSpecFluent<HeadGroupSpecBuilder> implements VisitableBuilder<HeadGroupSpec,HeadGroupSpecBuilder>{

  HeadGroupSpecFluent<?> fluent;

  public HeadGroupSpecBuilder() {
    this(new HeadGroupSpec());
  }
  
  public HeadGroupSpecBuilder(HeadGroupSpecFluent<?> fluent) {
    this(fluent, new HeadGroupSpec());
  }
  
  public HeadGroupSpecBuilder(HeadGroupSpec instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public HeadGroupSpecBuilder(HeadGroupSpecFluent<?> fluent,HeadGroupSpec instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public HeadGroupSpec build() {
    HeadGroupSpec buildable = new HeadGroupSpec(fluent.getEnableIngress(), fluent.getHeadService(), fluent.buildIngressOptions(), fluent.getLabels(), fluent.getRayStartParams(), fluent.getResources(), fluent.getServiceType(), fluent.buildTemplate());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}