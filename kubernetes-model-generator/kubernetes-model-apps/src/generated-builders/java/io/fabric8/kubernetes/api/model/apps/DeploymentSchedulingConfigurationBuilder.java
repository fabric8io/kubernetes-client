package io.fabric8.kubernetes.api.model.apps;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class DeploymentSchedulingConfigurationBuilder extends DeploymentSchedulingConfigurationFluent<DeploymentSchedulingConfigurationBuilder> implements VisitableBuilder<DeploymentSchedulingConfiguration,DeploymentSchedulingConfigurationBuilder>{

  DeploymentSchedulingConfigurationFluent<?> fluent;

  public DeploymentSchedulingConfigurationBuilder() {
    this(new DeploymentSchedulingConfiguration());
  }
  
  public DeploymentSchedulingConfigurationBuilder(DeploymentSchedulingConfigurationFluent<?> fluent) {
    this(fluent, new DeploymentSchedulingConfiguration());
  }
  
  public DeploymentSchedulingConfigurationBuilder(DeploymentSchedulingConfiguration instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public DeploymentSchedulingConfigurationBuilder(DeploymentSchedulingConfigurationFluent<?> fluent,DeploymentSchedulingConfiguration instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public DeploymentSchedulingConfiguration build() {
    DeploymentSchedulingConfiguration buildable = new DeploymentSchedulingConfiguration(fluent.getDisruptionMode(), fluent.getResourceClaims(), fluent.getSchedulingConstraints(), fluent.getSchedulingPolicy());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}