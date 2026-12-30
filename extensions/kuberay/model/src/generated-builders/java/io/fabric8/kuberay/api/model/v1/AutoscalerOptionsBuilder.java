package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class AutoscalerOptionsBuilder extends AutoscalerOptionsFluent<AutoscalerOptionsBuilder> implements VisitableBuilder<AutoscalerOptions,AutoscalerOptionsBuilder>{

  AutoscalerOptionsFluent<?> fluent;

  public AutoscalerOptionsBuilder() {
    this(new AutoscalerOptions());
  }
  
  public AutoscalerOptionsBuilder(AutoscalerOptionsFluent<?> fluent) {
    this(fluent, new AutoscalerOptions());
  }
  
  public AutoscalerOptionsBuilder(AutoscalerOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public AutoscalerOptionsBuilder(AutoscalerOptionsFluent<?> fluent,AutoscalerOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public AutoscalerOptions build() {
    AutoscalerOptions buildable = new AutoscalerOptions(fluent.getArgs(), fluent.getCommand(), fluent.buildEnv(), fluent.getEnvFrom(), fluent.getIdleTimeoutSeconds(), fluent.getImage(), fluent.getImagePullPolicy(), fluent.buildResources(), fluent.getSecurityContext(), fluent.getUpscalingMode(), fluent.getVersion(), fluent.buildVolumeMounts());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}