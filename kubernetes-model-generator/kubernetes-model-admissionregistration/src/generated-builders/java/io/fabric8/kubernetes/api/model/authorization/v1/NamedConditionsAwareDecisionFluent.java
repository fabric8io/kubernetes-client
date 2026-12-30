package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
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
public class NamedConditionsAwareDecisionFluent<A extends io.fabric8.kubernetes.api.model.authorization.v1.NamedConditionsAwareDecisionFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String authorizerName;
  private ConditionsAwareDecisionBuilder decision;

  public NamedConditionsAwareDecisionFluent() {
  }
  
  public NamedConditionsAwareDecisionFluent(NamedConditionsAwareDecision instance) {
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
  
  public ConditionsAwareDecision buildDecision() {
    return this.decision != null ? this.decision.build() : null;
  }
  
  protected void copyInstance(NamedConditionsAwareDecision instance) {
    instance = instance != null ? instance : new NamedConditionsAwareDecision();
    if (instance != null) {
        this.withAuthorizerName(instance.getAuthorizerName());
        this.withDecision(instance.getDecision());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public DecisionNested<A> editDecision() {
    return this.withNewDecisionLike(Optional.ofNullable(this.buildDecision()).orElse(null));
  }
  
  public DecisionNested<A> editOrNewDecision() {
    return this.withNewDecisionLike(Optional.ofNullable(this.buildDecision()).orElse(new ConditionsAwareDecisionBuilder().build()));
  }
  
  public DecisionNested<A> editOrNewDecisionLike(ConditionsAwareDecision item) {
    return this.withNewDecisionLike(Optional.ofNullable(this.buildDecision()).orElse(item));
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
    NamedConditionsAwareDecisionFluent that = (NamedConditionsAwareDecisionFluent) o;
    if (!(Objects.equals(authorizerName, that.authorizerName))) {
      return false;
    }
    if (!(Objects.equals(decision, that.decision))) {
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
  
  public String getAuthorizerName() {
    return this.authorizerName;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasAuthorizerName() {
    return this.authorizerName != null;
  }
  
  public boolean hasDecision() {
    return this.decision != null;
  }
  
  public int hashCode() {
    return Objects.hash(authorizerName, decision, additionalProperties);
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
    if (!(authorizerName == null)) {
        sb.append("authorizerName:");
        sb.append(authorizerName);
        sb.append(",");
    }
    if (!(decision == null)) {
        sb.append("decision:");
        sb.append(decision);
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
  
  public A withAuthorizerName(String authorizerName) {
    this.authorizerName = authorizerName;
    return (A) this;
  }
  
  public A withDecision(ConditionsAwareDecision decision) {
    this._visitables.remove("decision");
    if (decision != null) {
        this.decision = new ConditionsAwareDecisionBuilder(decision);
        this._visitables.get("decision").add(this.decision);
    } else {
        this.decision = null;
        this._visitables.get("decision").remove(this.decision);
    }
    return (A) this;
  }
  
  public DecisionNested<A> withNewDecision() {
    return new DecisionNested(null);
  }
  
  public DecisionNested<A> withNewDecisionLike(ConditionsAwareDecision item) {
    return new DecisionNested(item);
  }
  public class DecisionNested<N> extends ConditionsAwareDecisionFluent<DecisionNested<N>> implements Nested<N>{
  
    ConditionsAwareDecisionBuilder builder;
  
    DecisionNested(ConditionsAwareDecision item) {
      this.builder = new ConditionsAwareDecisionBuilder(this, item);
    }
  
    public N and() {
      return (N) NamedConditionsAwareDecisionFluent.this.withDecision(builder.build());
    }
    
    public N endDecision() {
      return and();
    }
    
  }
}