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
public class CounterRequirementFluent<A extends io.fabric8.kubernetes.api.model.resource.v1beta2.CounterRequirementFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Quantity value;
  private CounterValueFromBuilder valueFrom;

  public CounterRequirementFluent() {
  }
  
  public CounterRequirementFluent(CounterRequirement instance) {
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
  
  public CounterValueFrom buildValueFrom() {
    return this.valueFrom != null ? this.valueFrom.build() : null;
  }
  
  protected void copyInstance(CounterRequirement instance) {
    instance = instance != null ? instance : new CounterRequirement();
    if (instance != null) {
        this.withValue(instance.getValue());
        this.withValueFrom(instance.getValueFrom());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ValueFromNested<A> editOrNewValueFrom() {
    return this.withNewValueFromLike(Optional.ofNullable(this.buildValueFrom()).orElse(new CounterValueFromBuilder().build()));
  }
  
  public ValueFromNested<A> editOrNewValueFromLike(CounterValueFrom item) {
    return this.withNewValueFromLike(Optional.ofNullable(this.buildValueFrom()).orElse(item));
  }
  
  public ValueFromNested<A> editValueFrom() {
    return this.withNewValueFromLike(Optional.ofNullable(this.buildValueFrom()).orElse(null));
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
    CounterRequirementFluent that = (CounterRequirementFluent) o;
    if (!(Objects.equals(value, that.value))) {
      return false;
    }
    if (!(Objects.equals(valueFrom, that.valueFrom))) {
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
  
  public boolean hasValue() {
    return this.value != null;
  }
  
  public boolean hasValueFrom() {
    return this.valueFrom != null;
  }
  
  public int hashCode() {
    return Objects.hash(value, valueFrom, additionalProperties);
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
    if (!(value == null)) {
        sb.append("value:");
        sb.append(value);
        sb.append(",");
    }
    if (!(valueFrom == null)) {
        sb.append("valueFrom:");
        sb.append(valueFrom);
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
  
  public A withNewValue(String amount) {
    return (A) this.withValue(new Quantity(amount));
  }
  
  public A withNewValue(String amount,String format) {
    return (A) this.withValue(new Quantity(amount, format));
  }
  
  public ValueFromNested<A> withNewValueFrom() {
    return new ValueFromNested(null);
  }
  
  public A withNewValueFrom(String capacityName) {
    return (A) this.withValueFrom(new CounterValueFrom(capacityName));
  }
  
  public ValueFromNested<A> withNewValueFromLike(CounterValueFrom item) {
    return new ValueFromNested(item);
  }
  
  public A withValue(Quantity value) {
    this.value = value;
    return (A) this;
  }
  
  public A withValueFrom(CounterValueFrom valueFrom) {
    this._visitables.remove("valueFrom");
    if (valueFrom != null) {
        this.valueFrom = new CounterValueFromBuilder(valueFrom);
        this._visitables.get("valueFrom").add(this.valueFrom);
    } else {
        this.valueFrom = null;
        this._visitables.get("valueFrom").remove(this.valueFrom);
    }
    return (A) this;
  }
  public class ValueFromNested<N> extends CounterValueFromFluent<ValueFromNested<N>> implements Nested<N>{
  
    CounterValueFromBuilder builder;
  
    ValueFromNested(CounterValueFrom item) {
      this.builder = new CounterValueFromBuilder(this, item);
    }
  
    public N and() {
      return (N) CounterRequirementFluent.this.withValueFrom(builder.build());
    }
    
    public N endValueFrom() {
      return and();
    }
    
  }
}