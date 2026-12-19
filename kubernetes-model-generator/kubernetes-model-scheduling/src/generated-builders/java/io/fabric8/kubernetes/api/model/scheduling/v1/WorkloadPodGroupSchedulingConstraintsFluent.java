package io.fabric8.kubernetes.api.model.scheduling.v1;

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
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class WorkloadPodGroupSchedulingConstraintsFluent<A extends io.fabric8.kubernetes.api.model.scheduling.v1.WorkloadPodGroupSchedulingConstraintsFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private ArrayList<WorkloadTopologyConstraintBuilder> topology = new ArrayList<WorkloadTopologyConstraintBuilder>();

  public WorkloadPodGroupSchedulingConstraintsFluent() {
  }
  
  public WorkloadPodGroupSchedulingConstraintsFluent(WorkloadPodGroupSchedulingConstraints instance) {
    this.copyInstance(instance);
  }

  public A addAllToTopology(Collection<WorkloadTopologyConstraint> items) {
    if (this.topology == null) {
      this.topology = new ArrayList();
    }
    for (WorkloadTopologyConstraint item : items) {
        WorkloadTopologyConstraintBuilder builder = new WorkloadTopologyConstraintBuilder(item);
        _visitables.get("topology").add(builder);
        this.topology.add(builder);
    }
    return (A) this;
  }
  
  public TopologyNested<A> addNewTopology() {
    return new TopologyNested(-1, null);
  }
  
  public A addNewTopology(String key) {
    return (A) this.addToTopology(new WorkloadTopologyConstraint(key));
  }
  
  public TopologyNested<A> addNewTopologyLike(WorkloadTopologyConstraint item) {
    return new TopologyNested(-1, item);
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
  
  public A addToTopology(WorkloadTopologyConstraint... items) {
    if (this.topology == null) {
      this.topology = new ArrayList();
    }
    for (WorkloadTopologyConstraint item : items) {
        WorkloadTopologyConstraintBuilder builder = new WorkloadTopologyConstraintBuilder(item);
        _visitables.get("topology").add(builder);
        this.topology.add(builder);
    }
    return (A) this;
  }
  
  public A addToTopology(int index,WorkloadTopologyConstraint item) {
    if (this.topology == null) {
      this.topology = new ArrayList();
    }
    WorkloadTopologyConstraintBuilder builder = new WorkloadTopologyConstraintBuilder(item);
    if (index < 0 || index >= topology.size()) {
        _visitables.get("topology").add(builder);
        topology.add(builder);
    } else {
        _visitables.get("topology").add(builder);
        topology.add(index, builder);
    }
    return (A) this;
  }
  
  public WorkloadTopologyConstraint buildFirstTopology() {
    return this.topology.get(0).build();
  }
  
  public WorkloadTopologyConstraint buildLastTopology() {
    return this.topology.get(topology.size() - 1).build();
  }
  
  public WorkloadTopologyConstraint buildMatchingTopology(Predicate<WorkloadTopologyConstraintBuilder> predicate) {
      for (WorkloadTopologyConstraintBuilder item : topology) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public List<WorkloadTopologyConstraint> buildTopology() {
    return this.topology != null ? build(topology) : null;
  }
  
  public WorkloadTopologyConstraint buildTopology(int index) {
    return this.topology.get(index).build();
  }
  
  protected void copyInstance(WorkloadPodGroupSchedulingConstraints instance) {
    instance = instance != null ? instance : new WorkloadPodGroupSchedulingConstraints();
    if (instance != null) {
        this.withTopology(instance.getTopology());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public TopologyNested<A> editFirstTopology() {
    if (topology.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "topology"));
    }
    return this.setNewTopologyLike(0, this.buildTopology(0));
  }
  
  public TopologyNested<A> editLastTopology() {
    int index = topology.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "topology"));
    }
    return this.setNewTopologyLike(index, this.buildTopology(index));
  }
  
  public TopologyNested<A> editMatchingTopology(Predicate<WorkloadTopologyConstraintBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < topology.size();i++) {
      if (predicate.test(topology.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "topology"));
    }
    return this.setNewTopologyLike(index, this.buildTopology(index));
  }
  
  public TopologyNested<A> editTopology(int index) {
    if (topology.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "topology"));
    }
    return this.setNewTopologyLike(index, this.buildTopology(index));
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
    WorkloadPodGroupSchedulingConstraintsFluent that = (WorkloadPodGroupSchedulingConstraintsFluent) o;
    if (!(Objects.equals(topology, that.topology))) {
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
  
  public boolean hasMatchingTopology(Predicate<WorkloadTopologyConstraintBuilder> predicate) {
      for (WorkloadTopologyConstraintBuilder item : topology) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasTopology() {
    return this.topology != null && !(this.topology.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(topology, additionalProperties);
  }
  
  public A removeAllFromTopology(Collection<WorkloadTopologyConstraint> items) {
    if (this.topology == null) {
      return (A) this;
    }
    for (WorkloadTopologyConstraint item : items) {
        WorkloadTopologyConstraintBuilder builder = new WorkloadTopologyConstraintBuilder(item);
        _visitables.get("topology").remove(builder);
        this.topology.remove(builder);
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
  
  public A removeFromTopology(WorkloadTopologyConstraint... items) {
    if (this.topology == null) {
      return (A) this;
    }
    for (WorkloadTopologyConstraint item : items) {
        WorkloadTopologyConstraintBuilder builder = new WorkloadTopologyConstraintBuilder(item);
        _visitables.get("topology").remove(builder);
        this.topology.remove(builder);
    }
    return (A) this;
  }
  
  public A removeMatchingFromTopology(Predicate<WorkloadTopologyConstraintBuilder> predicate) {
    if (topology == null) {
      return (A) this;
    }
    Iterator<WorkloadTopologyConstraintBuilder> each = topology.iterator();
    List visitables = _visitables.get("topology");
    while (each.hasNext()) {
        WorkloadTopologyConstraintBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public TopologyNested<A> setNewTopologyLike(int index,WorkloadTopologyConstraint item) {
    return new TopologyNested(index, item);
  }
  
  public A setToTopology(int index,WorkloadTopologyConstraint item) {
    if (this.topology == null) {
      this.topology = new ArrayList();
    }
    WorkloadTopologyConstraintBuilder builder = new WorkloadTopologyConstraintBuilder(item);
    if (index < 0 || index >= topology.size()) {
        _visitables.get("topology").add(builder);
        topology.add(builder);
    } else {
        _visitables.get("topology").add(builder);
        topology.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(topology == null) && !(topology.isEmpty())) {
        sb.append("topology:");
        sb.append(topology);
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
  
  public A withTopology(List<WorkloadTopologyConstraint> topology) {
    if (this.topology != null) {
      this._visitables.get("topology").clear();
    }
    if (topology != null) {
        this.topology = new ArrayList();
        for (WorkloadTopologyConstraint item : topology) {
          this.addToTopology(item);
        }
    } else {
      this.topology = null;
    }
    return (A) this;
  }
  
  public A withTopology(WorkloadTopologyConstraint... topology) {
    if (this.topology != null) {
        this.topology.clear();
        _visitables.remove("topology");
    }
    if (topology != null) {
      for (WorkloadTopologyConstraint item : topology) {
        this.addToTopology(item);
      }
    }
    return (A) this;
  }
  public class TopologyNested<N> extends WorkloadTopologyConstraintFluent<TopologyNested<N>> implements Nested<N>{
  
    WorkloadTopologyConstraintBuilder builder;
    int index;
  
    TopologyNested(int index,WorkloadTopologyConstraint item) {
      this.index = index;
      this.builder = new WorkloadTopologyConstraintBuilder(this, item);
    }
  
    public N and() {
      return (N) WorkloadPodGroupSchedulingConstraintsFluent.this.setToTopology(index, builder.build());
    }
    
    public N endTopology() {
      return and();
    }
    
  }
}