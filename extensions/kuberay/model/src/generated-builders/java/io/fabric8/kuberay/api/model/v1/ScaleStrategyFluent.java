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
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class ScaleStrategyFluent<A extends io.fabric8.kuberay.api.model.v1.ScaleStrategyFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private ArrayList<ScaleGateBuilder> scaleGate = new ArrayList<ScaleGateBuilder>();
  private List<String> workersToDelete = new ArrayList<String>();

  public ScaleStrategyFluent() {
  }
  
  public ScaleStrategyFluent(ScaleStrategy instance) {
    this.copyInstance(instance);
  }

  public A addAllToScaleGate(Collection<ScaleGate> items) {
    if (this.scaleGate == null) {
      this.scaleGate = new ArrayList();
    }
    for (ScaleGate item : items) {
        ScaleGateBuilder builder = new ScaleGateBuilder(item);
        _visitables.get("scaleGate").add(builder);
        this.scaleGate.add(builder);
    }
    return (A) this;
  }
  
  public A addAllToWorkersToDelete(Collection<String> items) {
    if (this.workersToDelete == null) {
      this.workersToDelete = new ArrayList();
    }
    for (String item : items) {
      this.workersToDelete.add(item);
    }
    return (A) this;
  }
  
  public ScaleGateNested<A> addNewScaleGate() {
    return new ScaleGateNested(-1, null);
  }
  
  public A addNewScaleGate(String type) {
    return (A) this.addToScaleGate(new ScaleGate(type));
  }
  
  public ScaleGateNested<A> addNewScaleGateLike(ScaleGate item) {
    return new ScaleGateNested(-1, item);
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
  
  public A addToScaleGate(ScaleGate... items) {
    if (this.scaleGate == null) {
      this.scaleGate = new ArrayList();
    }
    for (ScaleGate item : items) {
        ScaleGateBuilder builder = new ScaleGateBuilder(item);
        _visitables.get("scaleGate").add(builder);
        this.scaleGate.add(builder);
    }
    return (A) this;
  }
  
  public A addToScaleGate(int index,ScaleGate item) {
    if (this.scaleGate == null) {
      this.scaleGate = new ArrayList();
    }
    ScaleGateBuilder builder = new ScaleGateBuilder(item);
    if (index < 0 || index >= scaleGate.size()) {
        _visitables.get("scaleGate").add(builder);
        scaleGate.add(builder);
    } else {
        _visitables.get("scaleGate").add(builder);
        scaleGate.add(index, builder);
    }
    return (A) this;
  }
  
  public A addToWorkersToDelete(String... items) {
    if (this.workersToDelete == null) {
      this.workersToDelete = new ArrayList();
    }
    for (String item : items) {
      this.workersToDelete.add(item);
    }
    return (A) this;
  }
  
  public A addToWorkersToDelete(int index,String item) {
    if (this.workersToDelete == null) {
      this.workersToDelete = new ArrayList();
    }
    this.workersToDelete.add(index, item);
    return (A) this;
  }
  
  public ScaleGate buildFirstScaleGate() {
    return this.scaleGate.get(0).build();
  }
  
  public ScaleGate buildLastScaleGate() {
    return this.scaleGate.get(scaleGate.size() - 1).build();
  }
  
  public ScaleGate buildMatchingScaleGate(Predicate<ScaleGateBuilder> predicate) {
      for (ScaleGateBuilder item : scaleGate) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public List<ScaleGate> buildScaleGate() {
    return this.scaleGate != null ? build(scaleGate) : null;
  }
  
  public ScaleGate buildScaleGate(int index) {
    return this.scaleGate.get(index).build();
  }
  
  protected void copyInstance(ScaleStrategy instance) {
    instance = instance != null ? instance : new ScaleStrategy();
    if (instance != null) {
        this.withScaleGate(instance.getScaleGate());
        this.withWorkersToDelete(instance.getWorkersToDelete());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ScaleGateNested<A> editFirstScaleGate() {
    if (scaleGate.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "scaleGate"));
    }
    return this.setNewScaleGateLike(0, this.buildScaleGate(0));
  }
  
  public ScaleGateNested<A> editLastScaleGate() {
    int index = scaleGate.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "scaleGate"));
    }
    return this.setNewScaleGateLike(index, this.buildScaleGate(index));
  }
  
  public ScaleGateNested<A> editMatchingScaleGate(Predicate<ScaleGateBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < scaleGate.size();i++) {
      if (predicate.test(scaleGate.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "scaleGate"));
    }
    return this.setNewScaleGateLike(index, this.buildScaleGate(index));
  }
  
  public ScaleGateNested<A> editScaleGate(int index) {
    if (scaleGate.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "scaleGate"));
    }
    return this.setNewScaleGateLike(index, this.buildScaleGate(index));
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
    ScaleStrategyFluent that = (ScaleStrategyFluent) o;
    if (!(Objects.equals(scaleGate, that.scaleGate))) {
      return false;
    }
    if (!(Objects.equals(workersToDelete, that.workersToDelete))) {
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
  
  public String getFirstWorkersToDelete() {
    return this.workersToDelete.get(0);
  }
  
  public String getLastWorkersToDelete() {
    return this.workersToDelete.get(workersToDelete.size() - 1);
  }
  
  public String getMatchingWorkersToDelete(Predicate<String> predicate) {
      for (String item : workersToDelete) {
        if (predicate.test(item)) {
          return item;
        }
      }
      return null;
  }
  
  public List<String> getWorkersToDelete() {
    return this.workersToDelete;
  }
  
  public String getWorkersToDelete(int index) {
    return this.workersToDelete.get(index);
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasMatchingScaleGate(Predicate<ScaleGateBuilder> predicate) {
      for (ScaleGateBuilder item : scaleGate) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasMatchingWorkersToDelete(Predicate<String> predicate) {
      for (String item : workersToDelete) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasScaleGate() {
    return this.scaleGate != null && !(this.scaleGate.isEmpty());
  }
  
  public boolean hasWorkersToDelete() {
    return this.workersToDelete != null && !(this.workersToDelete.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(scaleGate, workersToDelete, additionalProperties);
  }
  
  public A removeAllFromScaleGate(Collection<ScaleGate> items) {
    if (this.scaleGate == null) {
      return (A) this;
    }
    for (ScaleGate item : items) {
        ScaleGateBuilder builder = new ScaleGateBuilder(item);
        _visitables.get("scaleGate").remove(builder);
        this.scaleGate.remove(builder);
    }
    return (A) this;
  }
  
  public A removeAllFromWorkersToDelete(Collection<String> items) {
    if (this.workersToDelete == null) {
      return (A) this;
    }
    for (String item : items) {
      this.workersToDelete.remove(item);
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
  
  public A removeFromScaleGate(ScaleGate... items) {
    if (this.scaleGate == null) {
      return (A) this;
    }
    for (ScaleGate item : items) {
        ScaleGateBuilder builder = new ScaleGateBuilder(item);
        _visitables.get("scaleGate").remove(builder);
        this.scaleGate.remove(builder);
    }
    return (A) this;
  }
  
  public A removeFromWorkersToDelete(String... items) {
    if (this.workersToDelete == null) {
      return (A) this;
    }
    for (String item : items) {
      this.workersToDelete.remove(item);
    }
    return (A) this;
  }
  
  public A removeMatchingFromScaleGate(Predicate<ScaleGateBuilder> predicate) {
    if (scaleGate == null) {
      return (A) this;
    }
    Iterator<ScaleGateBuilder> each = scaleGate.iterator();
    List visitables = _visitables.get("scaleGate");
    while (each.hasNext()) {
        ScaleGateBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public ScaleGateNested<A> setNewScaleGateLike(int index,ScaleGate item) {
    return new ScaleGateNested(index, item);
  }
  
  public A setToScaleGate(int index,ScaleGate item) {
    if (this.scaleGate == null) {
      this.scaleGate = new ArrayList();
    }
    ScaleGateBuilder builder = new ScaleGateBuilder(item);
    if (index < 0 || index >= scaleGate.size()) {
        _visitables.get("scaleGate").add(builder);
        scaleGate.add(builder);
    } else {
        _visitables.get("scaleGate").add(builder);
        scaleGate.set(index, builder);
    }
    return (A) this;
  }
  
  public A setToWorkersToDelete(int index,String item) {
    if (this.workersToDelete == null) {
      this.workersToDelete = new ArrayList();
    }
    this.workersToDelete.set(index, item);
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(scaleGate == null) && !(scaleGate.isEmpty())) {
        sb.append("scaleGate:");
        sb.append(scaleGate);
        sb.append(",");
    }
    if (!(workersToDelete == null) && !(workersToDelete.isEmpty())) {
        sb.append("workersToDelete:");
        sb.append(workersToDelete);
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
  
  public A withScaleGate(List<ScaleGate> scaleGate) {
    if (this.scaleGate != null) {
      this._visitables.get("scaleGate").clear();
    }
    if (scaleGate != null) {
        this.scaleGate = new ArrayList();
        for (ScaleGate item : scaleGate) {
          this.addToScaleGate(item);
        }
    } else {
      this.scaleGate = null;
    }
    return (A) this;
  }
  
  public A withScaleGate(ScaleGate... scaleGate) {
    if (this.scaleGate != null) {
        this.scaleGate.clear();
        _visitables.remove("scaleGate");
    }
    if (scaleGate != null) {
      for (ScaleGate item : scaleGate) {
        this.addToScaleGate(item);
      }
    }
    return (A) this;
  }
  
  public A withWorkersToDelete(List<String> workersToDelete) {
    if (workersToDelete != null) {
        this.workersToDelete = new ArrayList();
        for (String item : workersToDelete) {
          this.addToWorkersToDelete(item);
        }
    } else {
      this.workersToDelete = null;
    }
    return (A) this;
  }
  
  public A withWorkersToDelete(String... workersToDelete) {
    if (this.workersToDelete != null) {
        this.workersToDelete.clear();
        _visitables.remove("workersToDelete");
    }
    if (workersToDelete != null) {
      for (String item : workersToDelete) {
        this.addToWorkersToDelete(item);
      }
    }
    return (A) this;
  }
  public class ScaleGateNested<N> extends ScaleGateFluent<ScaleGateNested<N>> implements Nested<N>{
  
    ScaleGateBuilder builder;
    int index;
  
    ScaleGateNested(int index,ScaleGate item) {
      this.index = index;
      this.builder = new ScaleGateBuilder(this, item);
    }
  
    public N and() {
      return (N) ScaleStrategyFluent.this.setToScaleGate(index, builder.build());
    }
    
    public N endScaleGate() {
      return and();
    }
    
  }
}