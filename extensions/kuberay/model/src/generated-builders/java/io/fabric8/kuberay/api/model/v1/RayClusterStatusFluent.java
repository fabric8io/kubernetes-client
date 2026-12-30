package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.Condition;
import io.fabric8.kubernetes.api.model.Quantity;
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
public class RayClusterStatusFluent<A extends io.fabric8.kuberay.api.model.v1.RayClusterStatusFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Integer availableWorkerReplicas;
  private List<Condition> conditions = new ArrayList<Condition>();
  private Quantity desiredCPU;
  private Quantity desiredGPU;
  private Quantity desiredMemory;
  private Quantity desiredTPU;
  private Integer desiredWorkerReplicas;
  private Map<String,String> endpoints;
  private HeadInfoBuilder head;
  private String lastUpdateTime;
  private Integer maxWorkerReplicas;
  private Integer minWorkerReplicas;
  private Long observedGeneration;
  private Integer readyWorkerReplicas;
  private String reason;
  private String state;
  private Map<String,String> stateTransitionTimes;

  public RayClusterStatusFluent() {
  }
  
  public RayClusterStatusFluent(RayClusterStatus instance) {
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
  
  public A addToEndpoints(Map<String,String> map) {
    if (this.endpoints == null && map != null) {
      this.endpoints = new LinkedHashMap();
    }
    if (map != null) {
      this.endpoints.putAll(map);
    }
    return (A) this;
  }
  
  public A addToEndpoints(String key,String value) {
    if (this.endpoints == null && key != null && value != null) {
      this.endpoints = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.endpoints.put(key, value);
    }
    return (A) this;
  }
  
  public A addToStateTransitionTimes(Map<String,String> map) {
    if (this.stateTransitionTimes == null && map != null) {
      this.stateTransitionTimes = new LinkedHashMap();
    }
    if (map != null) {
      this.stateTransitionTimes.putAll(map);
    }
    return (A) this;
  }
  
  public A addToStateTransitionTimes(String key,String value) {
    if (this.stateTransitionTimes == null && key != null && value != null) {
      this.stateTransitionTimes = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.stateTransitionTimes.put(key, value);
    }
    return (A) this;
  }
  
  public HeadInfo buildHead() {
    return this.head != null ? this.head.build() : null;
  }
  
  protected void copyInstance(RayClusterStatus instance) {
    instance = instance != null ? instance : new RayClusterStatus();
    if (instance != null) {
        this.withAvailableWorkerReplicas(instance.getAvailableWorkerReplicas());
        this.withConditions(instance.getConditions());
        this.withDesiredCPU(instance.getDesiredCPU());
        this.withDesiredGPU(instance.getDesiredGPU());
        this.withDesiredMemory(instance.getDesiredMemory());
        this.withDesiredTPU(instance.getDesiredTPU());
        this.withDesiredWorkerReplicas(instance.getDesiredWorkerReplicas());
        this.withEndpoints(instance.getEndpoints());
        this.withHead(instance.getHead());
        this.withLastUpdateTime(instance.getLastUpdateTime());
        this.withMaxWorkerReplicas(instance.getMaxWorkerReplicas());
        this.withMinWorkerReplicas(instance.getMinWorkerReplicas());
        this.withObservedGeneration(instance.getObservedGeneration());
        this.withReadyWorkerReplicas(instance.getReadyWorkerReplicas());
        this.withReason(instance.getReason());
        this.withState(instance.getState());
        this.withStateTransitionTimes(instance.getStateTransitionTimes());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public HeadNested<A> editHead() {
    return this.withNewHeadLike(Optional.ofNullable(this.buildHead()).orElse(null));
  }
  
  public HeadNested<A> editOrNewHead() {
    return this.withNewHeadLike(Optional.ofNullable(this.buildHead()).orElse(new HeadInfoBuilder().build()));
  }
  
  public HeadNested<A> editOrNewHeadLike(HeadInfo item) {
    return this.withNewHeadLike(Optional.ofNullable(this.buildHead()).orElse(item));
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
    RayClusterStatusFluent that = (RayClusterStatusFluent) o;
    if (!(Objects.equals(availableWorkerReplicas, that.availableWorkerReplicas))) {
      return false;
    }
    if (!(Objects.equals(conditions, that.conditions))) {
      return false;
    }
    if (!(Objects.equals(desiredCPU, that.desiredCPU))) {
      return false;
    }
    if (!(Objects.equals(desiredGPU, that.desiredGPU))) {
      return false;
    }
    if (!(Objects.equals(desiredMemory, that.desiredMemory))) {
      return false;
    }
    if (!(Objects.equals(desiredTPU, that.desiredTPU))) {
      return false;
    }
    if (!(Objects.equals(desiredWorkerReplicas, that.desiredWorkerReplicas))) {
      return false;
    }
    if (!(Objects.equals(endpoints, that.endpoints))) {
      return false;
    }
    if (!(Objects.equals(head, that.head))) {
      return false;
    }
    if (!(Objects.equals(lastUpdateTime, that.lastUpdateTime))) {
      return false;
    }
    if (!(Objects.equals(maxWorkerReplicas, that.maxWorkerReplicas))) {
      return false;
    }
    if (!(Objects.equals(minWorkerReplicas, that.minWorkerReplicas))) {
      return false;
    }
    if (!(Objects.equals(observedGeneration, that.observedGeneration))) {
      return false;
    }
    if (!(Objects.equals(readyWorkerReplicas, that.readyWorkerReplicas))) {
      return false;
    }
    if (!(Objects.equals(reason, that.reason))) {
      return false;
    }
    if (!(Objects.equals(state, that.state))) {
      return false;
    }
    if (!(Objects.equals(stateTransitionTimes, that.stateTransitionTimes))) {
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
  
  public Integer getAvailableWorkerReplicas() {
    return this.availableWorkerReplicas;
  }
  
  public Condition getCondition(int index) {
    return this.conditions.get(index);
  }
  
  public List<Condition> getConditions() {
    return this.conditions;
  }
  
  public Quantity getDesiredCPU() {
    return this.desiredCPU;
  }
  
  public Quantity getDesiredGPU() {
    return this.desiredGPU;
  }
  
  public Quantity getDesiredMemory() {
    return this.desiredMemory;
  }
  
  public Quantity getDesiredTPU() {
    return this.desiredTPU;
  }
  
  public Integer getDesiredWorkerReplicas() {
    return this.desiredWorkerReplicas;
  }
  
  public Map<String,String> getEndpoints() {
    return this.endpoints;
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
  
  public Integer getMaxWorkerReplicas() {
    return this.maxWorkerReplicas;
  }
  
  public Integer getMinWorkerReplicas() {
    return this.minWorkerReplicas;
  }
  
  public Long getObservedGeneration() {
    return this.observedGeneration;
  }
  
  public Integer getReadyWorkerReplicas() {
    return this.readyWorkerReplicas;
  }
  
  public String getReason() {
    return this.reason;
  }
  
  public String getState() {
    return this.state;
  }
  
  public Map<String,String> getStateTransitionTimes() {
    return this.stateTransitionTimes;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasAvailableWorkerReplicas() {
    return this.availableWorkerReplicas != null;
  }
  
  public boolean hasConditions() {
    return this.conditions != null && !(this.conditions.isEmpty());
  }
  
  public boolean hasDesiredCPU() {
    return this.desiredCPU != null;
  }
  
  public boolean hasDesiredGPU() {
    return this.desiredGPU != null;
  }
  
  public boolean hasDesiredMemory() {
    return this.desiredMemory != null;
  }
  
  public boolean hasDesiredTPU() {
    return this.desiredTPU != null;
  }
  
  public boolean hasDesiredWorkerReplicas() {
    return this.desiredWorkerReplicas != null;
  }
  
  public boolean hasEndpoints() {
    return this.endpoints != null;
  }
  
  public boolean hasHead() {
    return this.head != null;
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
  
  public boolean hasMaxWorkerReplicas() {
    return this.maxWorkerReplicas != null;
  }
  
  public boolean hasMinWorkerReplicas() {
    return this.minWorkerReplicas != null;
  }
  
  public boolean hasObservedGeneration() {
    return this.observedGeneration != null;
  }
  
  public boolean hasReadyWorkerReplicas() {
    return this.readyWorkerReplicas != null;
  }
  
  public boolean hasReason() {
    return this.reason != null;
  }
  
  public boolean hasState() {
    return this.state != null;
  }
  
  public boolean hasStateTransitionTimes() {
    return this.stateTransitionTimes != null;
  }
  
  public int hashCode() {
    return Objects.hash(availableWorkerReplicas, conditions, desiredCPU, desiredGPU, desiredMemory, desiredTPU, desiredWorkerReplicas, endpoints, head, lastUpdateTime, maxWorkerReplicas, minWorkerReplicas, observedGeneration, readyWorkerReplicas, reason, state, stateTransitionTimes, additionalProperties);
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
  
  public A removeFromEndpoints(String key) {
    if (this.endpoints == null) {
      return (A) this;
    }
    if (key != null && this.endpoints != null) {
      this.endpoints.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromEndpoints(Map<String,String> map) {
    if (this.endpoints == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.endpoints != null) {
          this.endpoints.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromStateTransitionTimes(String key) {
    if (this.stateTransitionTimes == null) {
      return (A) this;
    }
    if (key != null && this.stateTransitionTimes != null) {
      this.stateTransitionTimes.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromStateTransitionTimes(Map<String,String> map) {
    if (this.stateTransitionTimes == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.stateTransitionTimes != null) {
          this.stateTransitionTimes.remove(key);
        }
      }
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
    if (!(availableWorkerReplicas == null)) {
        sb.append("availableWorkerReplicas:");
        sb.append(availableWorkerReplicas);
        sb.append(",");
    }
    if (!(conditions == null) && !(conditions.isEmpty())) {
        sb.append("conditions:");
        sb.append(conditions);
        sb.append(",");
    }
    if (!(desiredCPU == null)) {
        sb.append("desiredCPU:");
        sb.append(desiredCPU);
        sb.append(",");
    }
    if (!(desiredGPU == null)) {
        sb.append("desiredGPU:");
        sb.append(desiredGPU);
        sb.append(",");
    }
    if (!(desiredMemory == null)) {
        sb.append("desiredMemory:");
        sb.append(desiredMemory);
        sb.append(",");
    }
    if (!(desiredTPU == null)) {
        sb.append("desiredTPU:");
        sb.append(desiredTPU);
        sb.append(",");
    }
    if (!(desiredWorkerReplicas == null)) {
        sb.append("desiredWorkerReplicas:");
        sb.append(desiredWorkerReplicas);
        sb.append(",");
    }
    if (!(endpoints == null) && !(endpoints.isEmpty())) {
        sb.append("endpoints:");
        sb.append(endpoints);
        sb.append(",");
    }
    if (!(head == null)) {
        sb.append("head:");
        sb.append(head);
        sb.append(",");
    }
    if (!(lastUpdateTime == null)) {
        sb.append("lastUpdateTime:");
        sb.append(lastUpdateTime);
        sb.append(",");
    }
    if (!(maxWorkerReplicas == null)) {
        sb.append("maxWorkerReplicas:");
        sb.append(maxWorkerReplicas);
        sb.append(",");
    }
    if (!(minWorkerReplicas == null)) {
        sb.append("minWorkerReplicas:");
        sb.append(minWorkerReplicas);
        sb.append(",");
    }
    if (!(observedGeneration == null)) {
        sb.append("observedGeneration:");
        sb.append(observedGeneration);
        sb.append(",");
    }
    if (!(readyWorkerReplicas == null)) {
        sb.append("readyWorkerReplicas:");
        sb.append(readyWorkerReplicas);
        sb.append(",");
    }
    if (!(reason == null)) {
        sb.append("reason:");
        sb.append(reason);
        sb.append(",");
    }
    if (!(state == null)) {
        sb.append("state:");
        sb.append(state);
        sb.append(",");
    }
    if (!(stateTransitionTimes == null) && !(stateTransitionTimes.isEmpty())) {
        sb.append("stateTransitionTimes:");
        sb.append(stateTransitionTimes);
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
  
  public A withAvailableWorkerReplicas(Integer availableWorkerReplicas) {
    this.availableWorkerReplicas = availableWorkerReplicas;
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
  
  public A withDesiredCPU(Quantity desiredCPU) {
    this.desiredCPU = desiredCPU;
    return (A) this;
  }
  
  public A withDesiredGPU(Quantity desiredGPU) {
    this.desiredGPU = desiredGPU;
    return (A) this;
  }
  
  public A withDesiredMemory(Quantity desiredMemory) {
    this.desiredMemory = desiredMemory;
    return (A) this;
  }
  
  public A withDesiredTPU(Quantity desiredTPU) {
    this.desiredTPU = desiredTPU;
    return (A) this;
  }
  
  public A withDesiredWorkerReplicas(Integer desiredWorkerReplicas) {
    this.desiredWorkerReplicas = desiredWorkerReplicas;
    return (A) this;
  }
  
  public <K,V>A withEndpoints(Map<String,String> endpoints) {
    if (endpoints == null) {
      this.endpoints = null;
    } else {
      this.endpoints = new LinkedHashMap(endpoints);
    }
    return (A) this;
  }
  
  public A withHead(HeadInfo head) {
    this._visitables.remove("head");
    if (head != null) {
        this.head = new HeadInfoBuilder(head);
        this._visitables.get("head").add(this.head);
    } else {
        this.head = null;
        this._visitables.get("head").remove(this.head);
    }
    return (A) this;
  }
  
  public A withLastUpdateTime(String lastUpdateTime) {
    this.lastUpdateTime = lastUpdateTime;
    return (A) this;
  }
  
  public A withMaxWorkerReplicas(Integer maxWorkerReplicas) {
    this.maxWorkerReplicas = maxWorkerReplicas;
    return (A) this;
  }
  
  public A withMinWorkerReplicas(Integer minWorkerReplicas) {
    this.minWorkerReplicas = minWorkerReplicas;
    return (A) this;
  }
  
  public A withNewDesiredCPU(String amount) {
    return (A) this.withDesiredCPU(new Quantity(amount));
  }
  
  public A withNewDesiredCPU(String amount,String format) {
    return (A) this.withDesiredCPU(new Quantity(amount, format));
  }
  
  public A withNewDesiredGPU(String amount) {
    return (A) this.withDesiredGPU(new Quantity(amount));
  }
  
  public A withNewDesiredGPU(String amount,String format) {
    return (A) this.withDesiredGPU(new Quantity(amount, format));
  }
  
  public A withNewDesiredMemory(String amount) {
    return (A) this.withDesiredMemory(new Quantity(amount));
  }
  
  public A withNewDesiredMemory(String amount,String format) {
    return (A) this.withDesiredMemory(new Quantity(amount, format));
  }
  
  public A withNewDesiredTPU(String amount) {
    return (A) this.withDesiredTPU(new Quantity(amount));
  }
  
  public A withNewDesiredTPU(String amount,String format) {
    return (A) this.withDesiredTPU(new Quantity(amount, format));
  }
  
  public HeadNested<A> withNewHead() {
    return new HeadNested(null);
  }
  
  public A withNewHead(String podIP,String podName,String serviceIP,String serviceName) {
    return (A) this.withHead(new HeadInfo(podIP, podName, serviceIP, serviceName));
  }
  
  public HeadNested<A> withNewHeadLike(HeadInfo item) {
    return new HeadNested(item);
  }
  
  public A withObservedGeneration(Long observedGeneration) {
    this.observedGeneration = observedGeneration;
    return (A) this;
  }
  
  public A withReadyWorkerReplicas(Integer readyWorkerReplicas) {
    this.readyWorkerReplicas = readyWorkerReplicas;
    return (A) this;
  }
  
  public A withReason(String reason) {
    this.reason = reason;
    return (A) this;
  }
  
  public A withState(String state) {
    this.state = state;
    return (A) this;
  }
  
  public <K,V>A withStateTransitionTimes(Map<String,String> stateTransitionTimes) {
    if (stateTransitionTimes == null) {
      this.stateTransitionTimes = null;
    } else {
      this.stateTransitionTimes = new LinkedHashMap(stateTransitionTimes);
    }
    return (A) this;
  }
  public class HeadNested<N> extends HeadInfoFluent<HeadNested<N>> implements Nested<N>{
  
    HeadInfoBuilder builder;
  
    HeadNested(HeadInfo item) {
      this.builder = new HeadInfoBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterStatusFluent.this.withHead(builder.build());
    }
    
    public N endHead() {
      return and();
    }
    
  }
}