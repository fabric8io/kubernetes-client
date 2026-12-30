package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayServiceUpgradeStrategyBuilder extends RayServiceUpgradeStrategyFluent<RayServiceUpgradeStrategyBuilder> implements VisitableBuilder<RayServiceUpgradeStrategy,RayServiceUpgradeStrategyBuilder>{

  RayServiceUpgradeStrategyFluent<?> fluent;

  public RayServiceUpgradeStrategyBuilder() {
    this(new RayServiceUpgradeStrategy());
  }
  
  public RayServiceUpgradeStrategyBuilder(RayServiceUpgradeStrategyFluent<?> fluent) {
    this(fluent, new RayServiceUpgradeStrategy());
  }
  
  public RayServiceUpgradeStrategyBuilder(RayServiceUpgradeStrategy instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayServiceUpgradeStrategyBuilder(RayServiceUpgradeStrategyFluent<?> fluent,RayServiceUpgradeStrategy instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayServiceUpgradeStrategy build() {
    RayServiceUpgradeStrategy buildable = new RayServiceUpgradeStrategy(fluent.buildClusterUpgradeOptions(), fluent.getType());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}