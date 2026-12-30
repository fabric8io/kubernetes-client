package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayClusterUpgradeStrategyBuilder extends RayClusterUpgradeStrategyFluent<RayClusterUpgradeStrategyBuilder> implements VisitableBuilder<RayClusterUpgradeStrategy,RayClusterUpgradeStrategyBuilder>{

  RayClusterUpgradeStrategyFluent<?> fluent;

  public RayClusterUpgradeStrategyBuilder() {
    this(new RayClusterUpgradeStrategy());
  }
  
  public RayClusterUpgradeStrategyBuilder(RayClusterUpgradeStrategyFluent<?> fluent) {
    this(fluent, new RayClusterUpgradeStrategy());
  }
  
  public RayClusterUpgradeStrategyBuilder(RayClusterUpgradeStrategy instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayClusterUpgradeStrategyBuilder(RayClusterUpgradeStrategyFluent<?> fluent,RayClusterUpgradeStrategy instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayClusterUpgradeStrategy build() {
    RayClusterUpgradeStrategy buildable = new RayClusterUpgradeStrategy(fluent.getType());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}