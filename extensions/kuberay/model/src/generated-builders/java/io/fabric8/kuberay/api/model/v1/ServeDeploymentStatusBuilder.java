package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ServeDeploymentStatusBuilder extends ServeDeploymentStatusFluent<ServeDeploymentStatusBuilder> implements VisitableBuilder<ServeDeploymentStatus,ServeDeploymentStatusBuilder>{

  ServeDeploymentStatusFluent<?> fluent;

  public ServeDeploymentStatusBuilder() {
    this(new ServeDeploymentStatus());
  }
  
  public ServeDeploymentStatusBuilder(ServeDeploymentStatusFluent<?> fluent) {
    this(fluent, new ServeDeploymentStatus());
  }
  
  public ServeDeploymentStatusBuilder(ServeDeploymentStatus instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ServeDeploymentStatusBuilder(ServeDeploymentStatusFluent<?> fluent,ServeDeploymentStatus instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ServeDeploymentStatus build() {
    ServeDeploymentStatus buildable = new ServeDeploymentStatus(fluent.getMessage(), fluent.getStatus());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}