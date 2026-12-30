package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class AppStatusBuilder extends AppStatusFluent<AppStatusBuilder> implements VisitableBuilder<AppStatus,AppStatusBuilder>{

  AppStatusFluent<?> fluent;

  public AppStatusBuilder() {
    this(new AppStatus());
  }
  
  public AppStatusBuilder(AppStatusFluent<?> fluent) {
    this(fluent, new AppStatus());
  }
  
  public AppStatusBuilder(AppStatus instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public AppStatusBuilder(AppStatusFluent<?> fluent,AppStatus instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public AppStatus build() {
    AppStatus buildable = new AppStatus(fluent.getMessage(), fluent.getServeDeploymentStatuses(), fluent.getStatus());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}