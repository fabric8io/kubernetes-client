package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.Condition;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collection;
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
public class RayServiceStatusesFluent<A extends io.fabric8.kuberay.api.model.v1.RayServiceStatusesFluent<A>> extends BaseFluent<A>{

  private RayServiceStatusBuilder activeServiceStatus;
  private Map<String,Object> additionalProperties;
  private List<Condition> conditions = new ArrayList<Condition>();
  private String lastUpdateTime;
  private Integer numServeEndpoints;
  private Long observedGeneration;
  private RayServiceStatusBuilder pendingServiceStatus;
  private String serviceStatus;

  public RayServiceStatusesFluent() {
  }
  
  public RayServiceStatusesFluent(RayServiceStatuses instance) {
    this.copyInstance(instance);
  }

  public A addAllToConditions(Collection<Condition> items) {
    if (this.conditions == null) {
      this.conditions = new ArrayList();
    }
    for (Condition item : items) {
      this.conditions.add(item);
    }
    return (A) this;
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
  
  public A addToConditions(Condition... items) {
    if (this.conditions == null) {
      this.conditions = new ArrayList();
    }
    for (Condition item : items) {
      this.conditions.add(item);
    }
    return (A) this;
  }
  
  public A addToConditions(int index,Condition item) {
    if (this.conditions == null) {
      this.conditions = new ArrayList();
    }
    this.conditions.add(index, item);
    return (A) this;
  }
  
  public RayServiceStatus buildActiveServiceStatus() {
    return this.activeServiceStatus != null ? this.activeServiceStatus.build() : null;
  }
  
  public RayServiceStatus buildPendingServiceStatus() {
    return this.pendingServiceStatus != null ? this.pendingServiceStatus.build() : null;
  }
  
  protected void copyInstance(RayServiceStatuses instance) {
    instance = instance != null ? instance : new RayServiceStatuses();
    if (instance != null) {
        this.withActiveServiceStatus(instance.getActiveServiceStatus());
        this.withConditions(instance.getConditions());
        this.withLastUpdateTime(instance.getLastUpdateTime());
        this.withNumServeEndpoints(instance.getNumServeEndpoints());
        this.withObservedGeneration(instance.getObservedGeneration());
        this.withPendingServiceStatus(instance.getPendingServiceStatus());
        this.withServiceStatus(instance.getServiceStatus());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ActiveServiceStatusNested<A> editActiveServiceStatus() {
    return this.withNewActiveServiceStatusLike(Optional.ofNullable(this.buildActiveServiceStatus()).orElse(null));
  }
  
  public ActiveServiceStatusNested<A> editOrNewActiveServiceStatus() {
    return this.withNewActiveServiceStatusLike(Optional.ofNullable(this.buildActiveServiceStatus()).orElse(new RayServiceStatusBuilder().build()));
  }
  
  public ActiveServiceStatusNested<A> editOrNewActiveServiceStatusLike(RayServiceStatus item) {
    return this.withNewActiveServiceStatusLike(Optional.ofNullable(this.buildActiveServiceStatus()).orElse(item));
  }
  
  public PendingServiceStatusNested<A> editOrNewPendingServiceStatus() {
    return this.withNewPendingServiceStatusLike(Optional.ofNullable(this.buildPendingServiceStatus()).orElse(new RayServiceStatusBuilder().build()));
  }
  
  public PendingServiceStatusNested<A> editOrNewPendingServiceStatusLike(RayServiceStatus item) {
    return this.withNewPendingServiceStatusLike(Optional.ofNullable(this.buildPendingServiceStatus()).orElse(item));
  }
  
  public PendingServiceStatusNested<A> editPendingServiceStatus() {
    return this.withNewPendingServiceStatusLike(Optional.ofNullable(this.buildPendingServiceStatus()).orElse(null));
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
    RayServiceStatusesFluent that = (RayServiceStatusesFluent) o;
    if (!(Objects.equals(activeServiceStatus, that.activeServiceStatus))) {
      return false;
    }
    if (!(Objects.equals(conditions, that.conditions))) {
      return false;
    }
    if (!(Objects.equals(lastUpdateTime, that.lastUpdateTime))) {
      return false;
    }
    if (!(Objects.equals(numServeEndpoints, that.numServeEndpoints))) {
      return false;
    }
    if (!(Objects.equals(observedGeneration, that.observedGeneration))) {
      return false;
    }
    if (!(Objects.equals(pendingServiceStatus, that.pendingServiceStatus))) {
      return false;
    }
    if (!(Objects.equals(serviceStatus, that.serviceStatus))) {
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
  
  public Condition getCondition(int index) {
    return this.conditions.get(index);
  }
  
  public List<Condition> getConditions() {
    return this.conditions;
  }
  
  public Condition getFirstCondition() {
    return this.conditions.get(0);
  }
  
  public Condition getLastCondition() {
    return this.conditions.get(conditions.size() - 1);
  }
  
  public String getLastUpdateTime() {
    return this.lastUpdateTime;
  }
  
  public Condition getMatchingCondition(Predicate<Condition> predicate) {
      for (Condition item : conditions) {
        if (predicate.test(item)) {
          return item;
        }
      }
      return null;
  }
  
  public Integer getNumServeEndpoints() {
    return this.numServeEndpoints;
  }
  
  public Long getObservedGeneration() {
    return this.observedGeneration;
  }
  
  public String getServiceStatus() {
    return this.serviceStatus;
  }
  
  public boolean hasActiveServiceStatus() {
    return this.activeServiceStatus != null;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasConditions() {
    return this.conditions != null && !(this.conditions.isEmpty());
  }
  
  public boolean hasLastUpdateTime() {
    return this.lastUpdateTime != null;
  }
  
  public boolean hasMatchingCondition(Predicate<Condition> predicate) {
      for (Condition item : conditions) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasNumServeEndpoints() {
    return this.numServeEndpoints != null;
  }
  
  public boolean hasObservedGeneration() {
    return this.observedGeneration != null;
  }
  
  public boolean hasPendingServiceStatus() {
    return this.pendingServiceStatus != null;
  }
  
  public boolean hasServiceStatus() {
    return this.serviceStatus != null;
  }
  
  public int hashCode() {
    return Objects.hash(activeServiceStatus, conditions, lastUpdateTime, numServeEndpoints, observedGeneration, pendingServiceStatus, serviceStatus, additionalProperties);
  }
  
  public A removeAllFromConditions(Collection<Condition> items) {
    if (this.conditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
      this.conditions.remove(item);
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
  
  public A removeFromConditions(Condition... items) {
    if (this.conditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
      this.conditions.remove(item);
    }
    return (A) this;
  }
  
  public A setToConditions(int index,Condition item) {
    if (this.conditions == null) {
      this.conditions = new ArrayList();
    }
    this.conditions.set(index, item);
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(activeServiceStatus == null)) {
        sb.append("activeServiceStatus:");
        sb.append(activeServiceStatus);
        sb.append(",");
    }
    if (!(conditions == null) && !(conditions.isEmpty())) {
        sb.append("conditions:");
        sb.append(conditions);
        sb.append(",");
    }
    if (!(lastUpdateTime == null)) {
        sb.append("lastUpdateTime:");
        sb.append(lastUpdateTime);
        sb.append(",");
    }
    if (!(numServeEndpoints == null)) {
        sb.append("numServeEndpoints:");
        sb.append(numServeEndpoints);
        sb.append(",");
    }
    if (!(observedGeneration == null)) {
        sb.append("observedGeneration:");
        sb.append(observedGeneration);
        sb.append(",");
    }
    if (!(pendingServiceStatus == null)) {
        sb.append("pendingServiceStatus:");
        sb.append(pendingServiceStatus);
        sb.append(",");
    }
    if (!(serviceStatus == null)) {
        sb.append("serviceStatus:");
        sb.append(serviceStatus);
        sb.append(",");
    }
    if (!(additionalProperties == null) && !(additionalProperties.isEmpty())) {
        sb.append("additionalProperties:");
        sb.append(additionalProperties);
    }
    sb.append("}");
    return sb.toString();
  }
  
  public A withActiveServiceStatus(RayServiceStatus activeServiceStatus) {
    this._visitables.remove("activeServiceStatus");
    if (activeServiceStatus != null) {
        this.activeServiceStatus = new RayServiceStatusBuilder(activeServiceStatus);
        this._visitables.get("activeServiceStatus").add(this.activeServiceStatus);
    } else {
        this.activeServiceStatus = null;
        this._visitables.get("activeServiceStatus").remove(this.activeServiceStatus);
    }
    return (A) this;
  }
  
  public <K,V>A withAdditionalProperties(Map<String,Object> additionalProperties) {
    if (additionalProperties == null) {
      this.additionalProperties = null;
    } else {
      this.additionalProperties = new LinkedHashMap(additionalProperties);
    }
    return (A) this;
  }
  
  public A withConditions(List<Condition> conditions) {
    if (conditions != null) {
        this.conditions = new ArrayList();
        for (Condition item : conditions) {
          this.addToConditions(item);
        }
    } else {
      this.conditions = null;
    }
    return (A) this;
  }
  
  public A withConditions(Condition... conditions) {
    if (this.conditions != null) {
        this.conditions.clear();
        _visitables.remove("conditions");
    }
    if (conditions != null) {
      for (Condition item : conditions) {
        this.addToConditions(item);
      }
    }
    return (A) this;
  }
  
  public A withLastUpdateTime(String lastUpdateTime) {
    this.lastUpdateTime = lastUpdateTime;
    return (A) this;
  }
  
  public ActiveServiceStatusNested<A> withNewActiveServiceStatus() {
    return new ActiveServiceStatusNested(null);
  }
  
  public ActiveServiceStatusNested<A> withNewActiveServiceStatusLike(RayServiceStatus item) {
    return new ActiveServiceStatusNested(item);
  }
  
  public PendingServiceStatusNested<A> withNewPendingServiceStatus() {
    return new PendingServiceStatusNested(null);
  }
  
  public PendingServiceStatusNested<A> withNewPendingServiceStatusLike(RayServiceStatus item) {
    return new PendingServiceStatusNested(item);
  }
  
  public A withNumServeEndpoints(Integer numServeEndpoints) {
    this.numServeEndpoints = numServeEndpoints;
    return (A) this;
  }
  
  public A withObservedGeneration(Long observedGeneration) {
    this.observedGeneration = observedGeneration;
    return (A) this;
  }
  
  public A withPendingServiceStatus(RayServiceStatus pendingServiceStatus) {
    this._visitables.remove("pendingServiceStatus");
    if (pendingServiceStatus != null) {
        this.pendingServiceStatus = new RayServiceStatusBuilder(pendingServiceStatus);
        this._visitables.get("pendingServiceStatus").add(this.pendingServiceStatus);
    } else {
        this.pendingServiceStatus = null;
        this._visitables.get("pendingServiceStatus").remove(this.pendingServiceStatus);
    }
    return (A) this;
  }
  
  public A withServiceStatus(String serviceStatus) {
    this.serviceStatus = serviceStatus;
    return (A) this;
  }
  public class ActiveServiceStatusNested<N> extends RayServiceStatusFluent<ActiveServiceStatusNested<N>> implements Nested<N>{
  
    RayServiceStatusBuilder builder;
  
    ActiveServiceStatusNested(RayServiceStatus item) {
      this.builder = new RayServiceStatusBuilder(this, item);
    }
  
    public N and() {
      return (N) RayServiceStatusesFluent.this.withActiveServiceStatus(builder.build());
    }
    
    public N endActiveServiceStatus() {
      return and();
    }
    
  }
  public class PendingServiceStatusNested<N> extends RayServiceStatusFluent<PendingServiceStatusNested<N>> implements Nested<N>{
  
    RayServiceStatusBuilder builder;
  
    PendingServiceStatusNested(RayServiceStatus item) {
      this.builder = new RayServiceStatusBuilder(this, item);
    }
  
    public N and() {
      return (N) RayServiceStatusesFluent.this.withPendingServiceStatus(builder.build());
    }
    
    public N endPendingServiceStatus() {
      return and();
    }
    
  }
}