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
public class NetworkPolicyConfigFluent<A extends io.fabric8.kuberay.api.model.v1.NetworkPolicyConfigFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private NetworkPolicyRulesBuilder head;
  private String mode;
  private NetworkPolicyRulesBuilder worker;
  private ArrayList<WorkerGroupNetworkPolicyRulesBuilder> workerGroups = new ArrayList<WorkerGroupNetworkPolicyRulesBuilder>();

  public NetworkPolicyConfigFluent() {
  }
  
  public NetworkPolicyConfigFluent(NetworkPolicyConfig instance) {
    this.copyInstance(instance);
  }

  public A addAllToWorkerGroups(Collection<WorkerGroupNetworkPolicyRules> items) {
    if (this.workerGroups == null) {
      this.workerGroups = new ArrayList();
    }
    for (WorkerGroupNetworkPolicyRules item : items) {
        WorkerGroupNetworkPolicyRulesBuilder builder = new WorkerGroupNetworkPolicyRulesBuilder(item);
        _visitables.get("workerGroups").add(builder);
        this.workerGroups.add(builder);
    }
    return (A) this;
  }
  
  public WorkerGroupsNested<A> addNewWorkerGroup() {
    return new WorkerGroupsNested(-1, null);
  }
  
  public WorkerGroupsNested<A> addNewWorkerGroupLike(WorkerGroupNetworkPolicyRules item) {
    return new WorkerGroupsNested(-1, item);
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
  
  public A addToWorkerGroups(WorkerGroupNetworkPolicyRules... items) {
    if (this.workerGroups == null) {
      this.workerGroups = new ArrayList();
    }
    for (WorkerGroupNetworkPolicyRules item : items) {
        WorkerGroupNetworkPolicyRulesBuilder builder = new WorkerGroupNetworkPolicyRulesBuilder(item);
        _visitables.get("workerGroups").add(builder);
        this.workerGroups.add(builder);
    }
    return (A) this;
  }
  
  public A addToWorkerGroups(int index,WorkerGroupNetworkPolicyRules item) {
    if (this.workerGroups == null) {
      this.workerGroups = new ArrayList();
    }
    WorkerGroupNetworkPolicyRulesBuilder builder = new WorkerGroupNetworkPolicyRulesBuilder(item);
    if (index < 0 || index >= workerGroups.size()) {
        _visitables.get("workerGroups").add(builder);
        workerGroups.add(builder);
    } else {
        _visitables.get("workerGroups").add(builder);
        workerGroups.add(index, builder);
    }
    return (A) this;
  }
  
  public WorkerGroupNetworkPolicyRules buildFirstWorkerGroup() {
    return this.workerGroups.get(0).build();
  }
  
  public NetworkPolicyRules buildHead() {
    return this.head != null ? this.head.build() : null;
  }
  
  public WorkerGroupNetworkPolicyRules buildLastWorkerGroup() {
    return this.workerGroups.get(workerGroups.size() - 1).build();
  }
  
  public WorkerGroupNetworkPolicyRules buildMatchingWorkerGroup(Predicate<WorkerGroupNetworkPolicyRulesBuilder> predicate) {
      for (WorkerGroupNetworkPolicyRulesBuilder item : workerGroups) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public NetworkPolicyRules buildWorker() {
    return this.worker != null ? this.worker.build() : null;
  }
  
  public WorkerGroupNetworkPolicyRules buildWorkerGroup(int index) {
    return this.workerGroups.get(index).build();
  }
  
  public List<WorkerGroupNetworkPolicyRules> buildWorkerGroups() {
    return this.workerGroups != null ? build(workerGroups) : null;
  }
  
  protected void copyInstance(NetworkPolicyConfig instance) {
    instance = instance != null ? instance : new NetworkPolicyConfig();
    if (instance != null) {
        this.withHead(instance.getHead());
        this.withMode(instance.getMode());
        this.withWorker(instance.getWorker());
        this.withWorkerGroups(instance.getWorkerGroups());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public WorkerGroupsNested<A> editFirstWorkerGroup() {
    if (workerGroups.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "workerGroups"));
    }
    return this.setNewWorkerGroupLike(0, this.buildWorkerGroup(0));
  }
  
  public HeadNested<A> editHead() {
    return this.withNewHeadLike(Optional.ofNullable(this.buildHead()).orElse(null));
  }
  
  public WorkerGroupsNested<A> editLastWorkerGroup() {
    int index = workerGroups.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "workerGroups"));
    }
    return this.setNewWorkerGroupLike(index, this.buildWorkerGroup(index));
  }
  
  public WorkerGroupsNested<A> editMatchingWorkerGroup(Predicate<WorkerGroupNetworkPolicyRulesBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < workerGroups.size();i++) {
      if (predicate.test(workerGroups.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "workerGroups"));
    }
    return this.setNewWorkerGroupLike(index, this.buildWorkerGroup(index));
  }
  
  public HeadNested<A> editOrNewHead() {
    return this.withNewHeadLike(Optional.ofNullable(this.buildHead()).orElse(new NetworkPolicyRulesBuilder().build()));
  }
  
  public HeadNested<A> editOrNewHeadLike(NetworkPolicyRules item) {
    return this.withNewHeadLike(Optional.ofNullable(this.buildHead()).orElse(item));
  }
  
  public WorkerNested<A> editOrNewWorker() {
    return this.withNewWorkerLike(Optional.ofNullable(this.buildWorker()).orElse(new NetworkPolicyRulesBuilder().build()));
  }
  
  public WorkerNested<A> editOrNewWorkerLike(NetworkPolicyRules item) {
    return this.withNewWorkerLike(Optional.ofNullable(this.buildWorker()).orElse(item));
  }
  
  public WorkerNested<A> editWorker() {
    return this.withNewWorkerLike(Optional.ofNullable(this.buildWorker()).orElse(null));
  }
  
  public WorkerGroupsNested<A> editWorkerGroup(int index) {
    if (workerGroups.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "workerGroups"));
    }
    return this.setNewWorkerGroupLike(index, this.buildWorkerGroup(index));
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
    NetworkPolicyConfigFluent that = (NetworkPolicyConfigFluent) o;
    if (!(Objects.equals(head, that.head))) {
      return false;
    }
    if (!(Objects.equals(mode, that.mode))) {
      return false;
    }
    if (!(Objects.equals(worker, that.worker))) {
      return false;
    }
    if (!(Objects.equals(workerGroups, that.workerGroups))) {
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
  
  public String getMode() {
    return this.mode;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasHead() {
    return this.head != null;
  }
  
  public boolean hasMatchingWorkerGroup(Predicate<WorkerGroupNetworkPolicyRulesBuilder> predicate) {
      for (WorkerGroupNetworkPolicyRulesBuilder item : workerGroups) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasMode() {
    return this.mode != null;
  }
  
  public boolean hasWorker() {
    return this.worker != null;
  }
  
  public boolean hasWorkerGroups() {
    return this.workerGroups != null && !(this.workerGroups.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(head, mode, worker, workerGroups, additionalProperties);
  }
  
  public A removeAllFromWorkerGroups(Collection<WorkerGroupNetworkPolicyRules> items) {
    if (this.workerGroups == null) {
      return (A) this;
    }
    for (WorkerGroupNetworkPolicyRules item : items) {
        WorkerGroupNetworkPolicyRulesBuilder builder = new WorkerGroupNetworkPolicyRulesBuilder(item);
        _visitables.get("workerGroups").remove(builder);
        this.workerGroups.remove(builder);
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
  
  public A removeFromWorkerGroups(WorkerGroupNetworkPolicyRules... items) {
    if (this.workerGroups == null) {
      return (A) this;
    }
    for (WorkerGroupNetworkPolicyRules item : items) {
        WorkerGroupNetworkPolicyRulesBuilder builder = new WorkerGroupNetworkPolicyRulesBuilder(item);
        _visitables.get("workerGroups").remove(builder);
        this.workerGroups.remove(builder);
    }
    return (A) this;
  }
  
  public A removeMatchingFromWorkerGroups(Predicate<WorkerGroupNetworkPolicyRulesBuilder> predicate) {
    if (workerGroups == null) {
      return (A) this;
    }
    Iterator<WorkerGroupNetworkPolicyRulesBuilder> each = workerGroups.iterator();
    List visitables = _visitables.get("workerGroups");
    while (each.hasNext()) {
        WorkerGroupNetworkPolicyRulesBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public WorkerGroupsNested<A> setNewWorkerGroupLike(int index,WorkerGroupNetworkPolicyRules item) {
    return new WorkerGroupsNested(index, item);
  }
  
  public A setToWorkerGroups(int index,WorkerGroupNetworkPolicyRules item) {
    if (this.workerGroups == null) {
      this.workerGroups = new ArrayList();
    }
    WorkerGroupNetworkPolicyRulesBuilder builder = new WorkerGroupNetworkPolicyRulesBuilder(item);
    if (index < 0 || index >= workerGroups.size()) {
        _visitables.get("workerGroups").add(builder);
        workerGroups.add(builder);
    } else {
        _visitables.get("workerGroups").add(builder);
        workerGroups.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(head == null)) {
        sb.append("head:");
        sb.append(head);
        sb.append(",");
    }
    if (!(mode == null)) {
        sb.append("mode:");
        sb.append(mode);
        sb.append(",");
    }
    if (!(worker == null)) {
        sb.append("worker:");
        sb.append(worker);
        sb.append(",");
    }
    if (!(workerGroups == null) && !(workerGroups.isEmpty())) {
        sb.append("workerGroups:");
        sb.append(workerGroups);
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
  
  public A withHead(NetworkPolicyRules head) {
    this._visitables.remove("head");
    if (head != null) {
        this.head = new NetworkPolicyRulesBuilder(head);
        this._visitables.get("head").add(this.head);
    } else {
        this.head = null;
        this._visitables.get("head").remove(this.head);
    }
    return (A) this;
  }
  
  public A withMode(String mode) {
    this.mode = mode;
    return (A) this;
  }
  
  public HeadNested<A> withNewHead() {
    return new HeadNested(null);
  }
  
  public HeadNested<A> withNewHeadLike(NetworkPolicyRules item) {
    return new HeadNested(item);
  }
  
  public WorkerNested<A> withNewWorker() {
    return new WorkerNested(null);
  }
  
  public WorkerNested<A> withNewWorkerLike(NetworkPolicyRules item) {
    return new WorkerNested(item);
  }
  
  public A withWorker(NetworkPolicyRules worker) {
    this._visitables.remove("worker");
    if (worker != null) {
        this.worker = new NetworkPolicyRulesBuilder(worker);
        this._visitables.get("worker").add(this.worker);
    } else {
        this.worker = null;
        this._visitables.get("worker").remove(this.worker);
    }
    return (A) this;
  }
  
  public A withWorkerGroups(List<WorkerGroupNetworkPolicyRules> workerGroups) {
    if (this.workerGroups != null) {
      this._visitables.get("workerGroups").clear();
    }
    if (workerGroups != null) {
        this.workerGroups = new ArrayList();
        for (WorkerGroupNetworkPolicyRules item : workerGroups) {
          this.addToWorkerGroups(item);
        }
    } else {
      this.workerGroups = null;
    }
    return (A) this;
  }
  
  public A withWorkerGroups(WorkerGroupNetworkPolicyRules... workerGroups) {
    if (this.workerGroups != null) {
        this.workerGroups.clear();
        _visitables.remove("workerGroups");
    }
    if (workerGroups != null) {
      for (WorkerGroupNetworkPolicyRules item : workerGroups) {
        this.addToWorkerGroups(item);
      }
    }
    return (A) this;
  }
  public class HeadNested<N> extends NetworkPolicyRulesFluent<HeadNested<N>> implements Nested<N>{
  
    NetworkPolicyRulesBuilder builder;
  
    HeadNested(NetworkPolicyRules item) {
      this.builder = new NetworkPolicyRulesBuilder(this, item);
    }
  
    public N and() {
      return (N) NetworkPolicyConfigFluent.this.withHead(builder.build());
    }
    
    public N endHead() {
      return and();
    }
    
  }
  public class WorkerGroupsNested<N> extends WorkerGroupNetworkPolicyRulesFluent<WorkerGroupsNested<N>> implements Nested<N>{
  
    WorkerGroupNetworkPolicyRulesBuilder builder;
    int index;
  
    WorkerGroupsNested(int index,WorkerGroupNetworkPolicyRules item) {
      this.index = index;
      this.builder = new WorkerGroupNetworkPolicyRulesBuilder(this, item);
    }
  
    public N and() {
      return (N) NetworkPolicyConfigFluent.this.setToWorkerGroups(index, builder.build());
    }
    
    public N endWorkerGroup() {
      return and();
    }
    
  }
  public class WorkerNested<N> extends NetworkPolicyRulesFluent<WorkerNested<N>> implements Nested<N>{
  
    NetworkPolicyRulesBuilder builder;
  
    WorkerNested(NetworkPolicyRules item) {
      this.builder = new NetworkPolicyRulesBuilder(this, item);
    }
  
    public N and() {
      return (N) NetworkPolicyConfigFluent.this.withWorker(builder.build());
    }
    
    public N endWorker() {
      return and();
    }
    
  }
}