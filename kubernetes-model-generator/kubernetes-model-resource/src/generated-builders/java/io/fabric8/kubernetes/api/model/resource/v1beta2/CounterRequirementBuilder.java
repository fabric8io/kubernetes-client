package io.fabric8.kubernetes.api.model.resource.v1beta2;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class CounterRequirementBuilder extends CounterRequirementFluent<CounterRequirementBuilder> implements VisitableBuilder<CounterRequirement,CounterRequirementBuilder>{

  CounterRequirementFluent<?> fluent;

  public CounterRequirementBuilder() {
    this(new CounterRequirement());
  }
  
  public CounterRequirementBuilder(CounterRequirementFluent<?> fluent) {
    this(fluent, new CounterRequirement());
  }
  
  public CounterRequirementBuilder(CounterRequirement instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public CounterRequirementBuilder(CounterRequirementFluent<?> fluent,CounterRequirement instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public CounterRequirement build() {
    CounterRequirement buildable = new CounterRequirement(fluent.getValue(), fluent.buildValueFrom());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}