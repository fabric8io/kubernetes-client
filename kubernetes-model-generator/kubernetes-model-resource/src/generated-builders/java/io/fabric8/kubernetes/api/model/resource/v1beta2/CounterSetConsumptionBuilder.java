package io.fabric8.kubernetes.api.model.resource.v1beta2;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class CounterSetConsumptionBuilder extends CounterSetConsumptionFluent<CounterSetConsumptionBuilder> implements VisitableBuilder<CounterSetConsumption,CounterSetConsumptionBuilder>{

  CounterSetConsumptionFluent<?> fluent;

  public CounterSetConsumptionBuilder() {
    this(new CounterSetConsumption());
  }
  
  public CounterSetConsumptionBuilder(CounterSetConsumptionFluent<?> fluent) {
    this(fluent, new CounterSetConsumption());
  }
  
  public CounterSetConsumptionBuilder(CounterSetConsumption instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public CounterSetConsumptionBuilder(CounterSetConsumptionFluent<?> fluent,CounterSetConsumption instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public CounterSetConsumption build() {
    CounterSetConsumption buildable = new CounterSetConsumption(fluent.getCounterSet(), fluent.getCounters());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}