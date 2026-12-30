package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Boolean;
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
public class SubjectAccessReviewStatusFluent<A extends io.fabric8.kubernetes.api.model.authorization.v1.SubjectAccessReviewStatusFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Boolean allowed;
  private ConditionsAwareDecisionBuilder conditionalDecision;
  private Boolean denied;
  private String evaluationError;
  private String reason;

  public SubjectAccessReviewStatusFluent() {
  }
  
  public SubjectAccessReviewStatusFluent(SubjectAccessReviewStatus instance) {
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
  
  public ConditionsAwareDecision buildConditionalDecision() {
    return this.conditionalDecision != null ? this.conditionalDecision.build() : null;
  }
  
  protected void copyInstance(SubjectAccessReviewStatus instance) {
    instance = instance != null ? instance : new SubjectAccessReviewStatus();
    if (instance != null) {
        this.withAllowed(instance.getAllowed());
        this.withConditionalDecision(instance.getConditionalDecision());
        this.withDenied(instance.getDenied());
        this.withEvaluationError(instance.getEvaluationError());
        this.withReason(instance.getReason());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ConditionalDecisionNested<A> editConditionalDecision() {
    return this.withNewConditionalDecisionLike(Optional.ofNullable(this.buildConditionalDecision()).orElse(null));
  }
  
  public ConditionalDecisionNested<A> editOrNewConditionalDecision() {
    return this.withNewConditionalDecisionLike(Optional.ofNullable(this.buildConditionalDecision()).orElse(new ConditionsAwareDecisionBuilder().build()));
  }
  
  public ConditionalDecisionNested<A> editOrNewConditionalDecisionLike(ConditionsAwareDecision item) {
    return this.withNewConditionalDecisionLike(Optional.ofNullable(this.buildConditionalDecision()).orElse(item));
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
    SubjectAccessReviewStatusFluent that = (SubjectAccessReviewStatusFluent) o;
    if (!(Objects.equals(allowed, that.allowed))) {
      return false;
    }
    if (!(Objects.equals(conditionalDecision, that.conditionalDecision))) {
      return false;
    }
    if (!(Objects.equals(denied, that.denied))) {
      return false;
    }
    if (!(Objects.equals(evaluationError, that.evaluationError))) {
      return false;
    }
    if (!(Objects.equals(reason, that.reason))) {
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
  
  public Boolean getAllowed() {
    return this.allowed;
  }
  
  public Boolean getDenied() {
    return this.denied;
  }
  
  public String getEvaluationError() {
    return this.evaluationError;
  }
  
  public String getReason() {
    return this.reason;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasAllowed() {
    return this.allowed != null;
  }
  
  public boolean hasConditionalDecision() {
    return this.conditionalDecision != null;
  }
  
  public boolean hasDenied() {
    return this.denied != null;
  }
  
  public boolean hasEvaluationError() {
    return this.evaluationError != null;
  }
  
  public boolean hasReason() {
    return this.reason != null;
  }
  
  public int hashCode() {
    return Objects.hash(allowed, conditionalDecision, denied, evaluationError, reason, additionalProperties);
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
    if (!(allowed == null)) {
        sb.append("allowed:");
        sb.append(allowed);
        sb.append(",");
    }
    if (!(conditionalDecision == null)) {
        sb.append("conditionalDecision:");
        sb.append(conditionalDecision);
        sb.append(",");
    }
    if (!(denied == null)) {
        sb.append("denied:");
        sb.append(denied);
        sb.append(",");
    }
    if (!(evaluationError == null)) {
        sb.append("evaluationError:");
        sb.append(evaluationError);
        sb.append(",");
    }
    if (!(reason == null)) {
        sb.append("reason:");
        sb.append(reason);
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
  
  public A withAllowed() {
    return withAllowed(true);
  }
  
  public A withAllowed(Boolean allowed) {
    this.allowed = allowed;
    return (A) this;
  }
  
  public A withConditionalDecision(ConditionsAwareDecision conditionalDecision) {
    this._visitables.remove("conditionalDecision");
    if (conditionalDecision != null) {
        this.conditionalDecision = new ConditionsAwareDecisionBuilder(conditionalDecision);
        this._visitables.get("conditionalDecision").add(this.conditionalDecision);
    } else {
        this.conditionalDecision = null;
        this._visitables.get("conditionalDecision").remove(this.conditionalDecision);
    }
    return (A) this;
  }
  
  public A withDenied() {
    return withDenied(true);
  }
  
  public A withDenied(Boolean denied) {
    this.denied = denied;
    return (A) this;
  }
  
  public A withEvaluationError(String evaluationError) {
    this.evaluationError = evaluationError;
    return (A) this;
  }
  
  public ConditionalDecisionNested<A> withNewConditionalDecision() {
    return new ConditionalDecisionNested(null);
  }
  
  public ConditionalDecisionNested<A> withNewConditionalDecisionLike(ConditionsAwareDecision item) {
    return new ConditionalDecisionNested(item);
  }
  
  public A withReason(String reason) {
    this.reason = reason;
    return (A) this;
  }
  public class ConditionalDecisionNested<N> extends ConditionsAwareDecisionFluent<ConditionalDecisionNested<N>> implements Nested<N>{
  
    ConditionsAwareDecisionBuilder builder;
  
    ConditionalDecisionNested(ConditionsAwareDecision item) {
      this.builder = new ConditionsAwareDecisionBuilder(this, item);
    }
  
    public N and() {
      return (N) SubjectAccessReviewStatusFluent.this.withConditionalDecision(builder.build());
    }
    
    public N endConditionalDecision() {
      return and();
    }
    
  }
}