package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Object;
import java.lang.RuntimeException;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class DeletionStrategyFluent<A extends io.fabric8.kuberay.api.model.v1.DeletionStrategyFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private ArrayList<DeletionRuleBuilder> deletionRules = new ArrayList<DeletionRuleBuilder>();
  private DeletionPolicyBuilder onFailure;
  private DeletionPolicyBuilder onSuccess;

  public DeletionStrategyFluent() {
  }
  
  public DeletionStrategyFluent(DeletionStrategy instance) {
    this.copyInstance(instance);
  }

  public A addAllToDeletionRules(Collection<DeletionRule> items) {
    if (this.deletionRules == null) {
      this.deletionRules = new ArrayList();
    }
    for (DeletionRule item : items) {
        DeletionRuleBuilder builder = new DeletionRuleBuilder(item);
        _visitables.get("deletionRules").add(builder);
        this.deletionRules.add(builder);
    }
    return (A) this;
  }
  
  public DeletionRulesNested<A> addNewDeletionRule() {
    return new DeletionRulesNested(-1, null);
  }
  
  public DeletionRulesNested<A> addNewDeletionRuleLike(DeletionRule item) {
    return new DeletionRulesNested(-1, item);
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
  
  public A addToDeletionRules(DeletionRule... items) {
    if (this.deletionRules == null) {
      this.deletionRules = new ArrayList();
    }
    for (DeletionRule item : items) {
        DeletionRuleBuilder builder = new DeletionRuleBuilder(item);
        _visitables.get("deletionRules").add(builder);
        this.deletionRules.add(builder);
    }
    return (A) this;
  }
  
  public A addToDeletionRules(int index,DeletionRule item) {
    if (this.deletionRules == null) {
      this.deletionRules = new ArrayList();
    }
    DeletionRuleBuilder builder = new DeletionRuleBuilder(item);
    if (index < 0 || index >= deletionRules.size()) {
        _visitables.get("deletionRules").add(builder);
        deletionRules.add(builder);
    } else {
        _visitables.get("deletionRules").add(builder);
        deletionRules.add(index, builder);
    }
    return (A) this;
  }
  
  public DeletionRule buildDeletionRule(int index) {
    return this.deletionRules.get(index).build();
  }
  
  public List<DeletionRule> buildDeletionRules() {
    return this.deletionRules != null ? build(deletionRules) : null;
  }
  
  public DeletionRule buildFirstDeletionRule() {
    return this.deletionRules.get(0).build();
  }
  
  public DeletionRule buildLastDeletionRule() {
    return this.deletionRules.get(deletionRules.size() - 1).build();
  }
  
  public DeletionRule buildMatchingDeletionRule(Predicate<DeletionRuleBuilder> predicate) {
      for (DeletionRuleBuilder item : deletionRules) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public DeletionPolicy buildOnFailure() {
    return this.onFailure != null ? this.onFailure.build() : null;
  }
  
  public DeletionPolicy buildOnSuccess() {
    return this.onSuccess != null ? this.onSuccess.build() : null;
  }
  
  protected void copyInstance(DeletionStrategy instance) {
    instance = instance != null ? instance : new DeletionStrategy();
    if (instance != null) {
        this.withDeletionRules(instance.getDeletionRules());
        this.withOnFailure(instance.getOnFailure());
        this.withOnSuccess(instance.getOnSuccess());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public DeletionRulesNested<A> editDeletionRule(int index) {
    if (deletionRules.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "deletionRules"));
    }
    return this.setNewDeletionRuleLike(index, this.buildDeletionRule(index));
  }
  
  public DeletionRulesNested<A> editFirstDeletionRule() {
    if (deletionRules.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "deletionRules"));
    }
    return this.setNewDeletionRuleLike(0, this.buildDeletionRule(0));
  }
  
  public DeletionRulesNested<A> editLastDeletionRule() {
    int index = deletionRules.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "deletionRules"));
    }
    return this.setNewDeletionRuleLike(index, this.buildDeletionRule(index));
  }
  
  public DeletionRulesNested<A> editMatchingDeletionRule(Predicate<DeletionRuleBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < deletionRules.size();i++) {
      if (predicate.test(deletionRules.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "deletionRules"));
    }
    return this.setNewDeletionRuleLike(index, this.buildDeletionRule(index));
  }
  
  public OnFailureNested<A> editOnFailure() {
    return this.withNewOnFailureLike(Optional.ofNullable(this.buildOnFailure()).orElse(null));
  }
  
  public OnSuccessNested<A> editOnSuccess() {
    return this.withNewOnSuccessLike(Optional.ofNullable(this.buildOnSuccess()).orElse(null));
  }
  
  public OnFailureNested<A> editOrNewOnFailure() {
    return this.withNewOnFailureLike(Optional.ofNullable(this.buildOnFailure()).orElse(new DeletionPolicyBuilder().build()));
  }
  
  public OnFailureNested<A> editOrNewOnFailureLike(DeletionPolicy item) {
    return this.withNewOnFailureLike(Optional.ofNullable(this.buildOnFailure()).orElse(item));
  }
  
  public OnSuccessNested<A> editOrNewOnSuccess() {
    return this.withNewOnSuccessLike(Optional.ofNullable(this.buildOnSuccess()).orElse(new DeletionPolicyBuilder().build()));
  }
  
  public OnSuccessNested<A> editOrNewOnSuccessLike(DeletionPolicy item) {
    return this.withNewOnSuccessLike(Optional.ofNullable(this.buildOnSuccess()).orElse(item));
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
    DeletionStrategyFluent that = (DeletionStrategyFluent) o;
    if (!(Objects.equals(deletionRules, that.deletionRules))) {
      return false;
    }
    if (!(Objects.equals(onFailure, that.onFailure))) {
      return false;
    }
    if (!(Objects.equals(onSuccess, that.onSuccess))) {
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
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasDeletionRules() {
    return this.deletionRules != null && !(this.deletionRules.isEmpty());
  }
  
  public boolean hasMatchingDeletionRule(Predicate<DeletionRuleBuilder> predicate) {
      for (DeletionRuleBuilder item : deletionRules) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasOnFailure() {
    return this.onFailure != null;
  }
  
  public boolean hasOnSuccess() {
    return this.onSuccess != null;
  }
  
  public int hashCode() {
    return Objects.hash(deletionRules, onFailure, onSuccess, additionalProperties);
  }
  
  public A removeAllFromDeletionRules(Collection<DeletionRule> items) {
    if (this.deletionRules == null) {
      return (A) this;
    }
    for (DeletionRule item : items) {
        DeletionRuleBuilder builder = new DeletionRuleBuilder(item);
        _visitables.get("deletionRules").remove(builder);
        this.deletionRules.remove(builder);
    }
    return (A) this;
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
  
  public A removeFromDeletionRules(DeletionRule... items) {
    if (this.deletionRules == null) {
      return (A) this;
    }
    for (DeletionRule item : items) {
        DeletionRuleBuilder builder = new DeletionRuleBuilder(item);
        _visitables.get("deletionRules").remove(builder);
        this.deletionRules.remove(builder);
    }
    return (A) this;
  }
  
  public A removeMatchingFromDeletionRules(Predicate<DeletionRuleBuilder> predicate) {
    if (deletionRules == null) {
      return (A) this;
    }
    Iterator<DeletionRuleBuilder> each = deletionRules.iterator();
    List visitables = _visitables.get("deletionRules");
    while (each.hasNext()) {
        DeletionRuleBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public DeletionRulesNested<A> setNewDeletionRuleLike(int index,DeletionRule item) {
    return new DeletionRulesNested(index, item);
  }
  
  public A setToDeletionRules(int index,DeletionRule item) {
    if (this.deletionRules == null) {
      this.deletionRules = new ArrayList();
    }
    DeletionRuleBuilder builder = new DeletionRuleBuilder(item);
    if (index < 0 || index >= deletionRules.size()) {
        _visitables.get("deletionRules").add(builder);
        deletionRules.add(builder);
    } else {
        _visitables.get("deletionRules").add(builder);
        deletionRules.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(deletionRules == null) && !(deletionRules.isEmpty())) {
        sb.append("deletionRules:");
        sb.append(deletionRules);
        sb.append(",");
    }
    if (!(onFailure == null)) {
        sb.append("onFailure:");
        sb.append(onFailure);
        sb.append(",");
    }
    if (!(onSuccess == null)) {
        sb.append("onSuccess:");
        sb.append(onSuccess);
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
  
  public A withDeletionRules(List<DeletionRule> deletionRules) {
    if (this.deletionRules != null) {
      this._visitables.get("deletionRules").clear();
    }
    if (deletionRules != null) {
        this.deletionRules = new ArrayList();
        for (DeletionRule item : deletionRules) {
          this.addToDeletionRules(item);
        }
    } else {
      this.deletionRules = null;
    }
    return (A) this;
  }
  
  public A withDeletionRules(DeletionRule... deletionRules) {
    if (this.deletionRules != null) {
        this.deletionRules.clear();
        _visitables.remove("deletionRules");
    }
    if (deletionRules != null) {
      for (DeletionRule item : deletionRules) {
        this.addToDeletionRules(item);
      }
    }
    return (A) this;
  }
  
  public OnFailureNested<A> withNewOnFailure() {
    return new OnFailureNested(null);
  }
  
  public A withNewOnFailure(String policy) {
    return (A) this.withOnFailure(new DeletionPolicy(policy));
  }
  
  public OnFailureNested<A> withNewOnFailureLike(DeletionPolicy item) {
    return new OnFailureNested(item);
  }
  
  public OnSuccessNested<A> withNewOnSuccess() {
    return new OnSuccessNested(null);
  }
  
  public A withNewOnSuccess(String policy) {
    return (A) this.withOnSuccess(new DeletionPolicy(policy));
  }
  
  public OnSuccessNested<A> withNewOnSuccessLike(DeletionPolicy item) {
    return new OnSuccessNested(item);
  }
  
  public A withOnFailure(DeletionPolicy onFailure) {
    this._visitables.remove("onFailure");
    if (onFailure != null) {
        this.onFailure = new DeletionPolicyBuilder(onFailure);
        this._visitables.get("onFailure").add(this.onFailure);
    } else {
        this.onFailure = null;
        this._visitables.get("onFailure").remove(this.onFailure);
    }
    return (A) this;
  }
  
  public A withOnSuccess(DeletionPolicy onSuccess) {
    this._visitables.remove("onSuccess");
    if (onSuccess != null) {
        this.onSuccess = new DeletionPolicyBuilder(onSuccess);
        this._visitables.get("onSuccess").add(this.onSuccess);
    } else {
        this.onSuccess = null;
        this._visitables.get("onSuccess").remove(this.onSuccess);
    }
    return (A) this;
  }
  public class DeletionRulesNested<N> extends DeletionRuleFluent<DeletionRulesNested<N>> implements Nested<N>{
  
    DeletionRuleBuilder builder;
    int index;
  
    DeletionRulesNested(int index,DeletionRule item) {
      this.index = index;
      this.builder = new DeletionRuleBuilder(this, item);
    }
  
    public N and() {
      return (N) DeletionStrategyFluent.this.setToDeletionRules(index, builder.build());
    }
    
    public N endDeletionRule() {
      return and();
    }
    
  }
  public class OnFailureNested<N> extends DeletionPolicyFluent<OnFailureNested<N>> implements Nested<N>{
  
    DeletionPolicyBuilder builder;
  
    OnFailureNested(DeletionPolicy item) {
      this.builder = new DeletionPolicyBuilder(this, item);
    }
  
    public N and() {
      return (N) DeletionStrategyFluent.this.withOnFailure(builder.build());
    }
    
    public N endOnFailure() {
      return and();
    }
    
  }
  public class OnSuccessNested<N> extends DeletionPolicyFluent<OnSuccessNested<N>> implements Nested<N>{
  
    DeletionPolicyBuilder builder;
  
    OnSuccessNested(DeletionPolicy item) {
      this.builder = new DeletionPolicyBuilder(this, item);
    }
  
    public N and() {
      return (N) DeletionStrategyFluent.this.withOnSuccess(builder.build());
    }
    
    public N endOnSuccess() {
      return and();
    }
    
  }
}