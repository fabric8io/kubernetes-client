package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class IdleTerminationOptionsBuilder extends IdleTerminationOptionsFluent<IdleTerminationOptionsBuilder> implements VisitableBuilder<IdleTerminationOptions,IdleTerminationOptionsBuilder>{

  IdleTerminationOptionsFluent<?> fluent;

  public IdleTerminationOptionsBuilder() {
    this(new IdleTerminationOptions());
  }
  
  public IdleTerminationOptionsBuilder(IdleTerminationOptionsFluent<?> fluent) {
    this(fluent, new IdleTerminationOptions());
  }
  
  public IdleTerminationOptionsBuilder(IdleTerminationOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public IdleTerminationOptionsBuilder(IdleTerminationOptionsFluent<?> fluent,IdleTerminationOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public IdleTerminationOptions build() {
    IdleTerminationOptions buildable = new IdleTerminationOptions(fluent.getPolicy(), fluent.getTimeoutSeconds());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}