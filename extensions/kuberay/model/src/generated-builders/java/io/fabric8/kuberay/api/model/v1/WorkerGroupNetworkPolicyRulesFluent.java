package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.model.networking.v1.NetworkPolicyEgressRule;
import io.fabric8.kubernetes.api.model.networking.v1.NetworkPolicyIngressRule;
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
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class WorkerGroupNetworkPolicyRulesFluent<A extends io.fabric8.kuberay.api.model.v1.WorkerGroupNetworkPolicyRulesFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private List<NetworkPolicyEgressRule> egressRules = new ArrayList<NetworkPolicyEgressRule>();
  private String groupName;
  private List<NetworkPolicyIngressRule> ingressRules = new ArrayList<NetworkPolicyIngressRule>();

  public WorkerGroupNetworkPolicyRulesFluent() {
  }
  
  public WorkerGroupNetworkPolicyRulesFluent(WorkerGroupNetworkPolicyRules instance) {
    this.copyInstance(instance);
  }

  public A addAllToEgressRules(Collection<NetworkPolicyEgressRule> items) {
    if (this.egressRules == null) {
      this.egressRules = new ArrayList();
    }
    for (NetworkPolicyEgressRule item : items) {
      this.egressRules.add(item);
    }
    return (A) this;
  }
  
  public A addAllToIngressRules(Collection<NetworkPolicyIngressRule> items) {
    if (this.ingressRules == null) {
      this.ingressRules = new ArrayList();
    }
    for (NetworkPolicyIngressRule item : items) {
      this.ingressRules.add(item);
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
  
  public A addToEgressRules(NetworkPolicyEgressRule... items) {
    if (this.egressRules == null) {
      this.egressRules = new ArrayList();
    }
    for (NetworkPolicyEgressRule item : items) {
      this.egressRules.add(item);
    }
    return (A) this;
  }
  
  public A addToEgressRules(int index,NetworkPolicyEgressRule item) {
    if (this.egressRules == null) {
      this.egressRules = new ArrayList();
    }
    this.egressRules.add(index, item);
    return (A) this;
  }
  
  public A addToIngressRules(NetworkPolicyIngressRule... items) {
    if (this.ingressRules == null) {
      this.ingressRules = new ArrayList();
    }
    for (NetworkPolicyIngressRule item : items) {
      this.ingressRules.add(item);
    }
    return (A) this;
  }
  
  public A addToIngressRules(int index,NetworkPolicyIngressRule item) {
    if (this.ingressRules == null) {
      this.ingressRules = new ArrayList();
    }
    this.ingressRules.add(index, item);
    return (A) this;
  }
  
  protected void copyInstance(WorkerGroupNetworkPolicyRules instance) {
    instance = instance != null ? instance : new WorkerGroupNetworkPolicyRules();
    if (instance != null) {
        this.withEgressRules(instance.getEgressRules());
        this.withGroupName(instance.getGroupName());
        this.withIngressRules(instance.getIngressRules());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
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
    WorkerGroupNetworkPolicyRulesFluent that = (WorkerGroupNetworkPolicyRulesFluent) o;
    if (!(Objects.equals(egressRules, that.egressRules))) {
      return false;
    }
    if (!(Objects.equals(groupName, that.groupName))) {
      return false;
    }
    if (!(Objects.equals(ingressRules, that.ingressRules))) {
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
  
  public NetworkPolicyEgressRule getEgressRule(int index) {
    return this.egressRules.get(index);
  }
  
  public List<NetworkPolicyEgressRule> getEgressRules() {
    return this.egressRules;
  }
  
  public NetworkPolicyEgressRule getFirstEgressRule() {
    return this.egressRules.get(0);
  }
  
  public NetworkPolicyIngressRule getFirstIngressRule() {
    return this.ingressRules.get(0);
  }
  
  public String getGroupName() {
    return this.groupName;
  }
  
  public NetworkPolicyIngressRule getIngressRule(int index) {
    return this.ingressRules.get(index);
  }
  
  public List<NetworkPolicyIngressRule> getIngressRules() {
    return this.ingressRules;
  }
  
  public NetworkPolicyEgressRule getLastEgressRule() {
    return this.egressRules.get(egressRules.size() - 1);
  }
  
  public NetworkPolicyIngressRule getLastIngressRule() {
    return this.ingressRules.get(ingressRules.size() - 1);
  }
  
  public NetworkPolicyEgressRule getMatchingEgressRule(Predicate<NetworkPolicyEgressRule> predicate) {
      for (NetworkPolicyEgressRule item : egressRules) {
        if (predicate.test(item)) {
          return item;
        }
      }
      return null;
  }
  
  public NetworkPolicyIngressRule getMatchingIngressRule(Predicate<NetworkPolicyIngressRule> predicate) {
      for (NetworkPolicyIngressRule item : ingressRules) {
        if (predicate.test(item)) {
          return item;
        }
      }
      return null;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasEgressRules() {
    return this.egressRules != null && !(this.egressRules.isEmpty());
  }
  
  public boolean hasGroupName() {
    return this.groupName != null;
  }
  
  public boolean hasIngressRules() {
    return this.ingressRules != null && !(this.ingressRules.isEmpty());
  }
  
  public boolean hasMatchingEgressRule(Predicate<NetworkPolicyEgressRule> predicate) {
      for (NetworkPolicyEgressRule item : egressRules) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasMatchingIngressRule(Predicate<NetworkPolicyIngressRule> predicate) {
      for (NetworkPolicyIngressRule item : ingressRules) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public int hashCode() {
    return Objects.hash(egressRules, groupName, ingressRules, additionalProperties);
  }
  
  public A removeAllFromEgressRules(Collection<NetworkPolicyEgressRule> items) {
    if (this.egressRules == null) {
      return (A) this;
    }
    for (NetworkPolicyEgressRule item : items) {
      this.egressRules.remove(item);
    }
    return (A) this;
  }
  
  public A removeAllFromIngressRules(Collection<NetworkPolicyIngressRule> items) {
    if (this.ingressRules == null) {
      return (A) this;
    }
    for (NetworkPolicyIngressRule item : items) {
      this.ingressRules.remove(item);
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
  
  public A removeFromEgressRules(NetworkPolicyEgressRule... items) {
    if (this.egressRules == null) {
      return (A) this;
    }
    for (NetworkPolicyEgressRule item : items) {
      this.egressRules.remove(item);
    }
    return (A) this;
  }
  
  public A removeFromIngressRules(NetworkPolicyIngressRule... items) {
    if (this.ingressRules == null) {
      return (A) this;
    }
    for (NetworkPolicyIngressRule item : items) {
      this.ingressRules.remove(item);
    }
    return (A) this;
  }
  
  public A setToEgressRules(int index,NetworkPolicyEgressRule item) {
    if (this.egressRules == null) {
      this.egressRules = new ArrayList();
    }
    this.egressRules.set(index, item);
    return (A) this;
  }
  
  public A setToIngressRules(int index,NetworkPolicyIngressRule item) {
    if (this.ingressRules == null) {
      this.ingressRules = new ArrayList();
    }
    this.ingressRules.set(index, item);
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(egressRules == null) && !(egressRules.isEmpty())) {
        sb.append("egressRules:");
        sb.append(egressRules);
        sb.append(",");
    }
    if (!(groupName == null)) {
        sb.append("groupName:");
        sb.append(groupName);
        sb.append(",");
    }
    if (!(ingressRules == null) && !(ingressRules.isEmpty())) {
        sb.append("ingressRules:");
        sb.append(ingressRules);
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
  
  public A withEgressRules(List<NetworkPolicyEgressRule> egressRules) {
    if (egressRules != null) {
        this.egressRules = new ArrayList();
        for (NetworkPolicyEgressRule item : egressRules) {
          this.addToEgressRules(item);
        }
    } else {
      this.egressRules = null;
    }
    return (A) this;
  }
  
  public A withEgressRules(NetworkPolicyEgressRule... egressRules) {
    if (this.egressRules != null) {
        this.egressRules.clear();
        _visitables.remove("egressRules");
    }
    if (egressRules != null) {
      for (NetworkPolicyEgressRule item : egressRules) {
        this.addToEgressRules(item);
      }
    }
    return (A) this;
  }
  
  public A withGroupName(String groupName) {
    this.groupName = groupName;
    return (A) this;
  }
  
  public A withIngressRules(List<NetworkPolicyIngressRule> ingressRules) {
    if (ingressRules != null) {
        this.ingressRules = new ArrayList();
        for (NetworkPolicyIngressRule item : ingressRules) {
          this.addToIngressRules(item);
        }
    } else {
      this.ingressRules = null;
    }
    return (A) this;
  }
  
  public A withIngressRules(NetworkPolicyIngressRule... ingressRules) {
    if (this.ingressRules != null) {
        this.ingressRules.clear();
        _visitables.remove("ingressRules");
    }
    if (ingressRules != null) {
      for (NetworkPolicyIngressRule item : ingressRules) {
        this.addToIngressRules(item);
      }
    }
    return (A) this;
  }
  
}