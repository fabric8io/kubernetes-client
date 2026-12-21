package io.fabric8.kubernetes.api.model.resource.v1beta2;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.Quantity;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class CounterFluent<A extends io.fabric8.kubernetes.api.model.resource.v1beta2.CounterFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private CapacityRequestPolicyBuilder consumptionPolicy;
  private Quantity value;

  public CounterFluent() {
  }
  
  public CounterFluent(Counter instance) {
    this.copyInstance(instance);
  }

  public A addToAdditionalProperties(Map<String,Object> map) {
    if (this.additionalProperties == null && map != null) {
      this.additionalProperties = new LinkedHashMap();
    }
    if (map != null) {
      this.additionalProperties.putAll(map);
    }
    return (A) this;
  }
  
  public A addToAdditionalProperties(String key,Object value) {
    if (this.additionalProperties == null && key != null && value != null) {
      this.additionalProperties = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.additionalProperties.put(key, value);
    }
    return (A) this;
  }
  
  public CapacityRequestPolicy buildConsumptionPolicy() {
    return this.consumptionPolicy != null ? this.consumptionPolicy.build() : null;
  }
  
  protected void copyInstance(Counter instance) {
    instance = instance != null ? instance : new Counter();
    if (instance != null) {
        this.withConsumptionPolicy(instance.getConsumptionPolicy());
        this.withValue(instance.getValue());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ConsumptionPolicyNested<A> editConsumptionPolicy() {
    return this.withNewConsumptionPolicyLike(Optional.ofNullable(this.buildConsumptionPolicy()).orElse(null));
  }
  
  public ConsumptionPolicyNested<A> editOrNewConsumptionPolicy() {
    return this.withNewConsumptionPolicyLike(Optional.ofNullable(this.buildConsumptionPolicy()).orElse(new CapacityRequestPolicyBuilder().build()));
  }
  
  public ConsumptionPolicyNested<A> editOrNewConsumptionPolicyLike(CapacityRequestPolicy item) {
    return this.withNewConsumptionPolicyLike(Optional.ofNullable(this.buildConsumptionPolicy()).orElse(item));
  }
  
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || this.getClass() != o.getClass()) {
      return false;
    }
    if (!(super.equals(o))) {
      return false;
    }
    CounterFluent that = (CounterFluent) o;
    if (!(Objects.equals(consumptionPolicy, that.consumptionPolicy))) {
      return false;
    }
    if (!(Objects.equals(value, that.value))) {
      return false;
    }
    if (!(Objects.equals(additionalProperties, that.additionalProperties))) {
      return false;
    }
    return true;
  }
  
  public Map<String,Object> getAdditionalProperties() {
    return this.additionalProperties;
  }
  
  public Quantity getValue() {
    return this.value;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasConsumptionPolicy() {
    return this.consumptionPolicy != null;
  }
  
  public boolean hasValue() {
    return this.value != null;
  }
  
  public int hashCode() {
    return Objects.hash(consumptionPolicy, value, additionalProperties);
  }
  
  public A removeFromAdditionalProperties(String key) {
    if (this.additionalProperties == null) {
      return (A) this;
    }
    if (key != null && this.additionalProperties != null) {
      this.additionalProperties.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromAdditionalProperties(Map<String,Object> map) {
    if (this.additionalProperties == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.additionalProperties != null) {
          this.additionalProperties.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(consumptionPolicy == null)) {
        sb.append("consumptionPolicy:");
        sb.append(consumptionPolicy);
        sb.append(",");
    }
    if (!(value == null)) {
        sb.append("value:");
        sb.append(value);
        sb.append(",");
    }
    if (!(additionalProperties == null) && !(additionalProperties.isEmpty())) {
        sb.append("additionalProperties:");
        sb.append(additionalProperties);
    }
    sb.append("}");
    return sb.toString();
  }
  
  public <K,V>A withAdditionalProperties(Map<String,Object> additionalProperties) {
    if (additionalProperties == null) {
      this.additionalProperties = null;
    } else {
      this.additionalProperties = new LinkedHashMap(additionalProperties);
    }
    return (A) this;
  }
  
  public A withConsumptionPolicy(CapacityRequestPolicy consumptionPolicy) {
    this._visitables.remove("consumptionPolicy");
    if (consumptionPolicy != null) {
        this.consumptionPolicy = new CapacityRequestPolicyBuilder(consumptionPolicy);
        this._visitables.get("consumptionPolicy").add(this.consumptionPolicy);
    } else {
        this.consumptionPolicy = null;
        this._visitables.get("consumptionPolicy").remove(this.consumptionPolicy);
    }
    return (A) this;
  }
  
  public ConsumptionPolicyNested<A> withNewConsumptionPolicy() {
    return new ConsumptionPolicyNested(null);
  }
  
  public ConsumptionPolicyNested<A> withNewConsumptionPolicyLike(CapacityRequestPolicy item) {
    return new ConsumptionPolicyNested(item);
  }
  
  public A withNewValue(String amount) {
    return (A) this.withValue(new Quantity(amount));
  }
  
  public A withNewValue(String amount,String format) {
    return (A) this.withValue(new Quantity(amount, format));
  }
  
  public A withValue(Quantity value) {
    this.value = value;
    return (A) this;
  }
  public class ConsumptionPolicyNested<N> extends CapacityRequestPolicyFluent<ConsumptionPolicyNested<N>> implements Nested<N>{
  
    CapacityRequestPolicyBuilder builder;
  
    ConsumptionPolicyNested(CapacityRequestPolicy item) {
      this.builder = new CapacityRequestPolicyBuilder(this, item);
    }
  
    public N and() {
      return (N) CounterFluent.this.withConsumptionPolicy(builder.build());
    }
    
    public N endConsumptionPolicy() {
      return and();
    }
    
  }
}