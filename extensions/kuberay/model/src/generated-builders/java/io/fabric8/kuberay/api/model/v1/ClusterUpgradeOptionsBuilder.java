package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ClusterUpgradeOptionsBuilder extends ClusterUpgradeOptionsFluent<ClusterUpgradeOptionsBuilder> implements VisitableBuilder<ClusterUpgradeOptions,ClusterUpgradeOptionsBuilder>{

  ClusterUpgradeOptionsFluent<?> fluent;

  public ClusterUpgradeOptionsBuilder() {
    this(new ClusterUpgradeOptions());
  }
  
  public ClusterUpgradeOptionsBuilder(ClusterUpgradeOptionsFluent<?> fluent) {
    this(fluent, new ClusterUpgradeOptions());
  }
  
  public ClusterUpgradeOptionsBuilder(ClusterUpgradeOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ClusterUpgradeOptionsBuilder(ClusterUpgradeOptionsFluent<?> fluent,ClusterUpgradeOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ClusterUpgradeOptions build() {
    ClusterUpgradeOptions buildable = new ClusterUpgradeOptions(fluent.getGatewayClassName(), fluent.buildGatewayRef(), fluent.getIntervalSeconds(), fluent.getMaxSurgePercent(), fluent.getStepSizePercent());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}