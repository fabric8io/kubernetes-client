package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Integer;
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
public class DeletionRuleFluent<A extends io.fabric8.kuberay.api.model.v1.DeletionRuleFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private DeletionConditionBuilder condition;
  private String policy;

  public DeletionRuleFluent() {
  }
  
  public DeletionRuleFluent(DeletionRule instance) {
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
  
  public DeletionCondition buildCondition() {
    return this.condition != null ? this.condition.build() : null;
  }
  
  protected void copyInstance(DeletionRule instance) {
    instance = instance != null ? instance : new DeletionRule();
    if (instance != null) {
        this.withCondition(instance.getCondition());
        this.withPolicy(instance.getPolicy());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ConditionNested<A> editCondition() {
    return this.withNewConditionLike(Optional.ofNullable(this.buildCondition()).orElse(null));
  }
  
  public ConditionNested<A> editOrNewCondition() {
    return this.withNewConditionLike(Optional.ofNullable(this.buildCondition()).orElse(new DeletionConditionBuilder().build()));
  }
  
  public ConditionNested<A> editOrNewConditionLike(DeletionCondition item) {
    return this.withNewConditionLike(Optional.ofNullable(this.buildCondition()).orElse(item));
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
    DeletionRuleFluent that = (DeletionRuleFluent) o;
    if (!(Objects.equals(condition, that.condition))) {
      return false;
    }
    if (!(Objects.equals(policy, that.policy))) {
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
  
  public String getPolicy() {
    return this.policy;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasCondition() {
    return this.condition != null;
  }
  
  public boolean hasPolicy() {
    return this.policy != null;
  }
  
  public int hashCode() {
    return Objects.hash(condition, policy, additionalProperties);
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
    if (!(condition == null)) {
        sb.append("condition:");
        sb.append(condition);
        sb.append(",");
    }
    if (!(policy == null)) {
        sb.append("policy:");
        sb.append(policy);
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
  
  public A withCondition(DeletionCondition condition) {
    this._visitables.remove("condition");
    if (condition != null) {
        this.condition = new DeletionConditionBuilder(condition);
        this._visitables.get("condition").add(this.condition);
    } else {
        this.condition = null;
        this._visitables.get("condition").remove(this.condition);
    }
    return (A) this;
  }
  
  public ConditionNested<A> withNewCondition() {
    return new ConditionNested(null);
  }
  
  public A withNewCondition(String jobDeploymentStatus,String jobStatus,Integer ttlSeconds) {
    return (A) this.withCondition(new DeletionCondition(jobDeploymentStatus, jobStatus, ttlSeconds));
  }
  
  public ConditionNested<A> withNewConditionLike(DeletionCondition item) {
    return new ConditionNested(item);
  }
  
  public A withPolicy(String policy) {
    this.policy = policy;
    return (A) this;
  }
  public class ConditionNested<N> extends DeletionConditionFluent<ConditionNested<N>> implements Nested<N>{
  
    DeletionConditionBuilder builder;
  
    ConditionNested(DeletionCondition item) {
      this.builder = new DeletionConditionBuilder(this, item);
    }
  
    public N and() {
      return (N) DeletionRuleFluent.this.withCondition(builder.build());
    }
    
    public N endCondition() {
      return and();
    }
    
  }
}