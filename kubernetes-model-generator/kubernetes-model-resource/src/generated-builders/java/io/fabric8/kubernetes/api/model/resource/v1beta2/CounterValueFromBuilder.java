package io.fabric8.kubernetes.api.model.resource.v1beta2;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class CounterValueFromBuilder extends CounterValueFromFluent<CounterValueFromBuilder> implements VisitableBuilder<CounterValueFrom,CounterValueFromBuilder>{

  CounterValueFromFluent<?> fluent;

  public CounterValueFromBuilder() {
    this(new CounterValueFrom());
  }
  
  public CounterValueFromBuilder(CounterValueFromFluent<?> fluent) {
    this(fluent, new CounterValueFrom());
  }
  
  public CounterValueFromBuilder(CounterValueFrom instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public CounterValueFromBuilder(CounterValueFromFluent<?> fluent,CounterValueFrom instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public CounterValueFrom build() {
    CounterValueFrom buildable = new CounterValueFrom(fluent.getCapacityName());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}