package io.fabric8.kubernetes.api.model.authorization.v1;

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
public class ConditionsMapFluent<A extends io.fabric8.kubernetes.api.model.authorization.v1.ConditionsMapFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private ArrayList<ConditionBuilder> allowConditions = new ArrayList<ConditionBuilder>();
  private ArrayList<ConditionBuilder> denyConditions = new ArrayList<ConditionBuilder>();
  private ArrayList<ConditionBuilder> noOpinionConditions = new ArrayList<ConditionBuilder>();

  public ConditionsMapFluent() {
  }
  
  public ConditionsMapFluent(ConditionsMap instance) {
    this.copyInstance(instance);
  }

  public A addAllToAllowConditions(Collection<Condition> items) {
    if (this.allowConditions == null) {
      this.allowConditions = new ArrayList();
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("allowConditions").add(builder);
        this.allowConditions.add(builder);
    }
    return (A) this;
  }
  
  public A addAllToDenyConditions(Collection<Condition> items) {
    if (this.denyConditions == null) {
      this.denyConditions = new ArrayList();
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("denyConditions").add(builder);
        this.denyConditions.add(builder);
    }
    return (A) this;
  }
  
  public A addAllToNoOpinionConditions(Collection<Condition> items) {
    if (this.noOpinionConditions == null) {
      this.noOpinionConditions = new ArrayList();
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("noOpinionConditions").add(builder);
        this.noOpinionConditions.add(builder);
    }
    return (A) this;
  }
  
  public AllowConditionsNested<A> addNewAllowCondition() {
    return new AllowConditionsNested(-1, null);
  }
  
  public A addNewAllowCondition(String condition,String description,String id,String type) {
    return (A) this.addToAllowConditions(new Condition(condition, description, id, type));
  }
  
  public AllowConditionsNested<A> addNewAllowConditionLike(Condition item) {
    return new AllowConditionsNested(-1, item);
  }
  
  public DenyConditionsNested<A> addNewDenyCondition() {
    return new DenyConditionsNested(-1, null);
  }
  
  public A addNewDenyCondition(String condition,String description,String id,String type) {
    return (A) this.addToDenyConditions(new Condition(condition, description, id, type));
  }
  
  public DenyConditionsNested<A> addNewDenyConditionLike(Condition item) {
    return new DenyConditionsNested(-1, item);
  }
  
  public NoOpinionConditionsNested<A> addNewNoOpinionCondition() {
    return new NoOpinionConditionsNested(-1, null);
  }
  
  public A addNewNoOpinionCondition(String condition,String description,String id,String type) {
    return (A) this.addToNoOpinionConditions(new Condition(condition, description, id, type));
  }
  
  public NoOpinionConditionsNested<A> addNewNoOpinionConditionLike(Condition item) {
    return new NoOpinionConditionsNested(-1, item);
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
  
  public A addToAllowConditions(Condition... items) {
    if (this.allowConditions == null) {
      this.allowConditions = new ArrayList();
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("allowConditions").add(builder);
        this.allowConditions.add(builder);
    }
    return (A) this;
  }
  
  public A addToAllowConditions(int index,Condition item) {
    if (this.allowConditions == null) {
      this.allowConditions = new ArrayList();
    }
    ConditionBuilder builder = new ConditionBuilder(item);
    if (index < 0 || index >= allowConditions.size()) {
        _visitables.get("allowConditions").add(builder);
        allowConditions.add(builder);
    } else {
        _visitables.get("allowConditions").add(builder);
        allowConditions.add(index, builder);
    }
    return (A) this;
  }
  
  public A addToDenyConditions(Condition... items) {
    if (this.denyConditions == null) {
      this.denyConditions = new ArrayList();
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("denyConditions").add(builder);
        this.denyConditions.add(builder);
    }
    return (A) this;
  }
  
  public A addToDenyConditions(int index,Condition item) {
    if (this.denyConditions == null) {
      this.denyConditions = new ArrayList();
    }
    ConditionBuilder builder = new ConditionBuilder(item);
    if (index < 0 || index >= denyConditions.size()) {
        _visitables.get("denyConditions").add(builder);
        denyConditions.add(builder);
    } else {
        _visitables.get("denyConditions").add(builder);
        denyConditions.add(index, builder);
    }
    return (A) this;
  }
  
  public A addToNoOpinionConditions(Condition... items) {
    if (this.noOpinionConditions == null) {
      this.noOpinionConditions = new ArrayList();
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("noOpinionConditions").add(builder);
        this.noOpinionConditions.add(builder);
    }
    return (A) this;
  }
  
  public A addToNoOpinionConditions(int index,Condition item) {
    if (this.noOpinionConditions == null) {
      this.noOpinionConditions = new ArrayList();
    }
    ConditionBuilder builder = new ConditionBuilder(item);
    if (index < 0 || index >= noOpinionConditions.size()) {
        _visitables.get("noOpinionConditions").add(builder);
        noOpinionConditions.add(builder);
    } else {
        _visitables.get("noOpinionConditions").add(builder);
        noOpinionConditions.add(index, builder);
    }
    return (A) this;
  }
  
  public Condition buildAllowCondition(int index) {
    return this.allowConditions.get(index).build();
  }
  
  public List<Condition> buildAllowConditions() {
    return this.allowConditions != null ? build(allowConditions) : null;
  }
  
  public Condition buildDenyCondition(int index) {
    return this.denyConditions.get(index).build();
  }
  
  public List<Condition> buildDenyConditions() {
    return this.denyConditions != null ? build(denyConditions) : null;
  }
  
  public Condition buildFirstAllowCondition() {
    return this.allowConditions.get(0).build();
  }
  
  public Condition buildFirstDenyCondition() {
    return this.denyConditions.get(0).build();
  }
  
  public Condition buildFirstNoOpinionCondition() {
    return this.noOpinionConditions.get(0).build();
  }
  
  public Condition buildLastAllowCondition() {
    return this.allowConditions.get(allowConditions.size() - 1).build();
  }
  
  public Condition buildLastDenyCondition() {
    return this.denyConditions.get(denyConditions.size() - 1).build();
  }
  
  public Condition buildLastNoOpinionCondition() {
    return this.noOpinionConditions.get(noOpinionConditions.size() - 1).build();
  }
  
  public Condition buildMatchingAllowCondition(Predicate<ConditionBuilder> predicate) {
      for (ConditionBuilder item : allowConditions) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public Condition buildMatchingDenyCondition(Predicate<ConditionBuilder> predicate) {
      for (ConditionBuilder item : denyConditions) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public Condition buildMatchingNoOpinionCondition(Predicate<ConditionBuilder> predicate) {
      for (ConditionBuilder item : noOpinionConditions) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public Condition buildNoOpinionCondition(int index) {
    return this.noOpinionConditions.get(index).build();
  }
  
  public List<Condition> buildNoOpinionConditions() {
    return this.noOpinionConditions != null ? build(noOpinionConditions) : null;
  }
  
  protected void copyInstance(ConditionsMap instance) {
    instance = instance != null ? instance : new ConditionsMap();
    if (instance != null) {
        this.withAllowConditions(instance.getAllowConditions());
        this.withDenyConditions(instance.getDenyConditions());
        this.withNoOpinionConditions(instance.getNoOpinionConditions());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public AllowConditionsNested<A> editAllowCondition(int index) {
    if (allowConditions.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "allowConditions"));
    }
    return this.setNewAllowConditionLike(index, this.buildAllowCondition(index));
  }
  
  public DenyConditionsNested<A> editDenyCondition(int index) {
    if (denyConditions.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "denyConditions"));
    }
    return this.setNewDenyConditionLike(index, this.buildDenyCondition(index));
  }
  
  public AllowConditionsNested<A> editFirstAllowCondition() {
    if (allowConditions.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "allowConditions"));
    }
    return this.setNewAllowConditionLike(0, this.buildAllowCondition(0));
  }
  
  public DenyConditionsNested<A> editFirstDenyCondition() {
    if (denyConditions.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "denyConditions"));
    }
    return this.setNewDenyConditionLike(0, this.buildDenyCondition(0));
  }
  
  public NoOpinionConditionsNested<A> editFirstNoOpinionCondition() {
    if (noOpinionConditions.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "noOpinionConditions"));
    }
    return this.setNewNoOpinionConditionLike(0, this.buildNoOpinionCondition(0));
  }
  
  public AllowConditionsNested<A> editLastAllowCondition() {
    int index = allowConditions.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "allowConditions"));
    }
    return this.setNewAllowConditionLike(index, this.buildAllowCondition(index));
  }
  
  public DenyConditionsNested<A> editLastDenyCondition() {
    int index = denyConditions.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "denyConditions"));
    }
    return this.setNewDenyConditionLike(index, this.buildDenyCondition(index));
  }
  
  public NoOpinionConditionsNested<A> editLastNoOpinionCondition() {
    int index = noOpinionConditions.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "noOpinionConditions"));
    }
    return this.setNewNoOpinionConditionLike(index, this.buildNoOpinionCondition(index));
  }
  
  public AllowConditionsNested<A> editMatchingAllowCondition(Predicate<ConditionBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < allowConditions.size();i++) {
      if (predicate.test(allowConditions.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "allowConditions"));
    }
    return this.setNewAllowConditionLike(index, this.buildAllowCondition(index));
  }
  
  public DenyConditionsNested<A> editMatchingDenyCondition(Predicate<ConditionBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < denyConditions.size();i++) {
      if (predicate.test(denyConditions.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "denyConditions"));
    }
    return this.setNewDenyConditionLike(index, this.buildDenyCondition(index));
  }
  
  public NoOpinionConditionsNested<A> editMatchingNoOpinionCondition(Predicate<ConditionBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < noOpinionConditions.size();i++) {
      if (predicate.test(noOpinionConditions.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "noOpinionConditions"));
    }
    return this.setNewNoOpinionConditionLike(index, this.buildNoOpinionCondition(index));
  }
  
  public NoOpinionConditionsNested<A> editNoOpinionCondition(int index) {
    if (noOpinionConditions.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "noOpinionConditions"));
    }
    return this.setNewNoOpinionConditionLike(index, this.buildNoOpinionCondition(index));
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
    ConditionsMapFluent that = (ConditionsMapFluent) o;
    if (!(Objects.equals(allowConditions, that.allowConditions))) {
      return false;
    }
    if (!(Objects.equals(denyConditions, that.denyConditions))) {
      return false;
    }
    if (!(Objects.equals(noOpinionConditions, that.noOpinionConditions))) {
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
  
  public boolean hasAllowConditions() {
    return this.allowConditions != null && !(this.allowConditions.isEmpty());
  }
  
  public boolean hasDenyConditions() {
    return this.denyConditions != null && !(this.denyConditions.isEmpty());
  }
  
  public boolean hasMatchingAllowCondition(Predicate<ConditionBuilder> predicate) {
      for (ConditionBuilder item : allowConditions) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasMatchingDenyCondition(Predicate<ConditionBuilder> predicate) {
      for (ConditionBuilder item : denyConditions) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasMatchingNoOpinionCondition(Predicate<ConditionBuilder> predicate) {
      for (ConditionBuilder item : noOpinionConditions) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasNoOpinionConditions() {
    return this.noOpinionConditions != null && !(this.noOpinionConditions.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(allowConditions, denyConditions, noOpinionConditions, additionalProperties);
  }
  
  public A removeAllFromAllowConditions(Collection<Condition> items) {
    if (this.allowConditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("allowConditions").remove(builder);
        this.allowConditions.remove(builder);
    }
    return (A) this;
  }
  
  public A removeAllFromDenyConditions(Collection<Condition> items) {
    if (this.denyConditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("denyConditions").remove(builder);
        this.denyConditions.remove(builder);
    }
    return (A) this;
  }
  
  public A removeAllFromNoOpinionConditions(Collection<Condition> items) {
    if (this.noOpinionConditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("noOpinionConditions").remove(builder);
        this.noOpinionConditions.remove(builder);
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
  
  public A removeFromAllowConditions(Condition... items) {
    if (this.allowConditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("allowConditions").remove(builder);
        this.allowConditions.remove(builder);
    }
    return (A) this;
  }
  
  public A removeFromDenyConditions(Condition... items) {
    if (this.denyConditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("denyConditions").remove(builder);
        this.denyConditions.remove(builder);
    }
    return (A) this;
  }
  
  public A removeFromNoOpinionConditions(Condition... items) {
    if (this.noOpinionConditions == null) {
      return (A) this;
    }
    for (Condition item : items) {
        ConditionBuilder builder = new ConditionBuilder(item);
        _visitables.get("noOpinionConditions").remove(builder);
        this.noOpinionConditions.remove(builder);
    }
    return (A) this;
  }
  
  public A removeMatchingFromAllowConditions(Predicate<ConditionBuilder> predicate) {
    if (allowConditions == null) {
      return (A) this;
    }
    Iterator<ConditionBuilder> each = allowConditions.iterator();
    List visitables = _visitables.get("allowConditions");
    while (each.hasNext()) {
        ConditionBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public A removeMatchingFromDenyConditions(Predicate<ConditionBuilder> predicate) {
    if (denyConditions == null) {
      return (A) this;
    }
    Iterator<ConditionBuilder> each = denyConditions.iterator();
    List visitables = _visitables.get("denyConditions");
    while (each.hasNext()) {
        ConditionBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public A removeMatchingFromNoOpinionConditions(Predicate<ConditionBuilder> predicate) {
    if (noOpinionConditions == null) {
      return (A) this;
    }
    Iterator<ConditionBuilder> each = noOpinionConditions.iterator();
    List visitables = _visitables.get("noOpinionConditions");
    while (each.hasNext()) {
        ConditionBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public AllowConditionsNested<A> setNewAllowConditionLike(int index,Condition item) {
    return new AllowConditionsNested(index, item);
  }
  
  public DenyConditionsNested<A> setNewDenyConditionLike(int index,Condition item) {
    return new DenyConditionsNested(index, item);
  }
  
  public NoOpinionConditionsNested<A> setNewNoOpinionConditionLike(int index,Condition item) {
    return new NoOpinionConditionsNested(index, item);
  }
  
  public A setToAllowConditions(int index,Condition item) {
    if (this.allowConditions == null) {
      this.allowConditions = new ArrayList();
    }
    ConditionBuilder builder = new ConditionBuilder(item);
    if (index < 0 || index >= allowConditions.size()) {
        _visitables.get("allowConditions").add(builder);
        allowConditions.add(builder);
    } else {
        _visitables.get("allowConditions").add(builder);
        allowConditions.set(index, builder);
    }
    return (A) this;
  }
  
  public A setToDenyConditions(int index,Condition item) {
    if (this.denyConditions == null) {
      this.denyConditions = new ArrayList();
    }
    ConditionBuilder builder = new ConditionBuilder(item);
    if (index < 0 || index >= denyConditions.size()) {
        _visitables.get("denyConditions").add(builder);
        denyConditions.add(builder);
    } else {
        _visitables.get("denyConditions").add(builder);
        denyConditions.set(index, builder);
    }
    return (A) this;
  }
  
  public A setToNoOpinionConditions(int index,Condition item) {
    if (this.noOpinionConditions == null) {
      this.noOpinionConditions = new ArrayList();
    }
    ConditionBuilder builder = new ConditionBuilder(item);
    if (index < 0 || index >= noOpinionConditions.size()) {
        _visitables.get("noOpinionConditions").add(builder);
        noOpinionConditions.add(builder);
    } else {
        _visitables.get("noOpinionConditions").add(builder);
        noOpinionConditions.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(allowConditions == null) && !(allowConditions.isEmpty())) {
        sb.append("allowConditions:");
        sb.append(allowConditions);
        sb.append(",");
    }
    if (!(denyConditions == null) && !(denyConditions.isEmpty())) {
        sb.append("denyConditions:");
        sb.append(denyConditions);
        sb.append(",");
    }
    if (!(noOpinionConditions == null) && !(noOpinionConditions.isEmpty())) {
        sb.append("noOpinionConditions:");
        sb.append(noOpinionConditions);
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
  
  public A withAllowConditions(List<Condition> allowConditions) {
    if (this.allowConditions != null) {
      this._visitables.get("allowConditions").clear();
    }
    if (allowConditions != null) {
        this.allowConditions = new ArrayList();
        for (Condition item : allowConditions) {
          this.addToAllowConditions(item);
        }
    } else {
      this.allowConditions = null;
    }
    return (A) this;
  }
  
  public A withAllowConditions(Condition... allowConditions) {
    if (this.allowConditions != null) {
        this.allowConditions.clear();
        _visitables.remove("allowConditions");
    }
    if (allowConditions != null) {
      for (Condition item : allowConditions) {
        this.addToAllowConditions(item);
      }
    }
    return (A) this;
  }
  
  public A withDenyConditions(List<Condition> denyConditions) {
    if (this.denyConditions != null) {
      this._visitables.get("denyConditions").clear();
    }
    if (denyConditions != null) {
        this.denyConditions = new ArrayList();
        for (Condition item : denyConditions) {
          this.addToDenyConditions(item);
        }
    } else {
      this.denyConditions = null;
    }
    return (A) this;
  }
  
  public A withDenyConditions(Condition... denyConditions) {
    if (this.denyConditions != null) {
        this.denyConditions.clear();
        _visitables.remove("denyConditions");
    }
    if (denyConditions != null) {
      for (Condition item : denyConditions) {
        this.addToDenyConditions(item);
      }
    }
    return (A) this;
  }
  
  public A withNoOpinionConditions(List<Condition> noOpinionConditions) {
    if (this.noOpinionConditions != null) {
      this._visitables.get("noOpinionConditions").clear();
    }
    if (noOpinionConditions != null) {
        this.noOpinionConditions = new ArrayList();
        for (Condition item : noOpinionConditions) {
          this.addToNoOpinionConditions(item);
        }
    } else {
      this.noOpinionConditions = null;
    }
    return (A) this;
  }
  
  public A withNoOpinionConditions(Condition... noOpinionConditions) {
    if (this.noOpinionConditions != null) {
        this.noOpinionConditions.clear();
        _visitables.remove("noOpinionConditions");
    }
    if (noOpinionConditions != null) {
      for (Condition item : noOpinionConditions) {
        this.addToNoOpinionConditions(item);
      }
    }
    return (A) this;
  }
  public class AllowConditionsNested<N> extends ConditionFluent<AllowConditionsNested<N>> implements Nested<N>{
  
    ConditionBuilder builder;
    int index;
  
    AllowConditionsNested(int index,Condition item) {
      this.index = index;
      this.builder = new ConditionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsMapFluent.this.setToAllowConditions(index, builder.build());
    }
    
    public N endAllowCondition() {
      return and();
    }
    
  }
  public class DenyConditionsNested<N> extends ConditionFluent<DenyConditionsNested<N>> implements Nested<N>{
  
    ConditionBuilder builder;
    int index;
  
    DenyConditionsNested(int index,Condition item) {
      this.index = index;
      this.builder = new ConditionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsMapFluent.this.setToDenyConditions(index, builder.build());
    }
    
    public N endDenyCondition() {
      return and();
    }
    
  }
  public class NoOpinionConditionsNested<N> extends ConditionFluent<NoOpinionConditionsNested<N>> implements Nested<N>{
  
    ConditionBuilder builder;
    int index;
  
    NoOpinionConditionsNested(int index,Condition item) {
      this.index = index;
      this.builder = new ConditionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsMapFluent.this.setToNoOpinionConditions(index, builder.build());
    }
    
    public N endNoOpinionCondition() {
      return and();
    }
    
  }
}