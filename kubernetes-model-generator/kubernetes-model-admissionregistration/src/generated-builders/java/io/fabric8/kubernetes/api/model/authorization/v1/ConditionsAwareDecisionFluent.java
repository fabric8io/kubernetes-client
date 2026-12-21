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
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class ConditionsAwareDecisionFluent<A extends io.fabric8.kubernetes.api.model.authorization.v1.ConditionsAwareDecisionFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private UnconditionalDecisionBuilder allow;
  private ConditionsMapBuilder conditionsMap;
  private UnconditionalDecisionBuilder deny;
  private UnconditionalDecisionBuilder noOpinion;
  private String type;
  private ArrayList<NamedConditionsAwareDecisionBuilder> union = new ArrayList<NamedConditionsAwareDecisionBuilder>();

  public ConditionsAwareDecisionFluent() {
  }
  
  public ConditionsAwareDecisionFluent(ConditionsAwareDecision instance) {
    this.copyInstance(instance);
  }

  public A addAllToUnion(Collection<NamedConditionsAwareDecision> items) {
    if (this.union == null) {
      this.union = new ArrayList();
    }
    for (NamedConditionsAwareDecision item : items) {
        NamedConditionsAwareDecisionBuilder builder = new NamedConditionsAwareDecisionBuilder(item);
        _visitables.get("union").add(builder);
        this.union.add(builder);
    }
    return (A) this;
  }
  
  public UnionNested<A> addNewUnion() {
    return new UnionNested(-1, null);
  }
  
  public UnionNested<A> addNewUnionLike(NamedConditionsAwareDecision item) {
    return new UnionNested(-1, item);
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
  
  public A addToUnion(NamedConditionsAwareDecision... items) {
    if (this.union == null) {
      this.union = new ArrayList();
    }
    for (NamedConditionsAwareDecision item : items) {
        NamedConditionsAwareDecisionBuilder builder = new NamedConditionsAwareDecisionBuilder(item);
        _visitables.get("union").add(builder);
        this.union.add(builder);
    }
    return (A) this;
  }
  
  public A addToUnion(int index,NamedConditionsAwareDecision item) {
    if (this.union == null) {
      this.union = new ArrayList();
    }
    NamedConditionsAwareDecisionBuilder builder = new NamedConditionsAwareDecisionBuilder(item);
    if (index < 0 || index >= union.size()) {
        _visitables.get("union").add(builder);
        union.add(builder);
    } else {
        _visitables.get("union").add(builder);
        union.add(index, builder);
    }
    return (A) this;
  }
  
  public UnconditionalDecision buildAllow() {
    return this.allow != null ? this.allow.build() : null;
  }
  
  public ConditionsMap buildConditionsMap() {
    return this.conditionsMap != null ? this.conditionsMap.build() : null;
  }
  
  public UnconditionalDecision buildDeny() {
    return this.deny != null ? this.deny.build() : null;
  }
  
  public NamedConditionsAwareDecision buildFirstUnion() {
    return this.union.get(0).build();
  }
  
  public NamedConditionsAwareDecision buildLastUnion() {
    return this.union.get(union.size() - 1).build();
  }
  
  public NamedConditionsAwareDecision buildMatchingUnion(Predicate<NamedConditionsAwareDecisionBuilder> predicate) {
      for (NamedConditionsAwareDecisionBuilder item : union) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public UnconditionalDecision buildNoOpinion() {
    return this.noOpinion != null ? this.noOpinion.build() : null;
  }
  
  public List<NamedConditionsAwareDecision> buildUnion() {
    return this.union != null ? build(union) : null;
  }
  
  public NamedConditionsAwareDecision buildUnion(int index) {
    return this.union.get(index).build();
  }
  
  protected void copyInstance(ConditionsAwareDecision instance) {
    instance = instance != null ? instance : new ConditionsAwareDecision();
    if (instance != null) {
        this.withAllow(instance.getAllow());
        this.withConditionsMap(instance.getConditionsMap());
        this.withDeny(instance.getDeny());
        this.withNoOpinion(instance.getNoOpinion());
        this.withType(instance.getType());
        this.withUnion(instance.getUnion());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public AllowNested<A> editAllow() {
    return this.withNewAllowLike(Optional.ofNullable(this.buildAllow()).orElse(null));
  }
  
  public ConditionsMapNested<A> editConditionsMap() {
    return this.withNewConditionsMapLike(Optional.ofNullable(this.buildConditionsMap()).orElse(null));
  }
  
  public DenyNested<A> editDeny() {
    return this.withNewDenyLike(Optional.ofNullable(this.buildDeny()).orElse(null));
  }
  
  public UnionNested<A> editFirstUnion() {
    if (union.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "union"));
    }
    return this.setNewUnionLike(0, this.buildUnion(0));
  }
  
  public UnionNested<A> editLastUnion() {
    int index = union.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "union"));
    }
    return this.setNewUnionLike(index, this.buildUnion(index));
  }
  
  public UnionNested<A> editMatchingUnion(Predicate<NamedConditionsAwareDecisionBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < union.size();i++) {
      if (predicate.test(union.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "union"));
    }
    return this.setNewUnionLike(index, this.buildUnion(index));
  }
  
  public NoOpinionNested<A> editNoOpinion() {
    return this.withNewNoOpinionLike(Optional.ofNullable(this.buildNoOpinion()).orElse(null));
  }
  
  public AllowNested<A> editOrNewAllow() {
    return this.withNewAllowLike(Optional.ofNullable(this.buildAllow()).orElse(new UnconditionalDecisionBuilder().build()));
  }
  
  public AllowNested<A> editOrNewAllowLike(UnconditionalDecision item) {
    return this.withNewAllowLike(Optional.ofNullable(this.buildAllow()).orElse(item));
  }
  
  public ConditionsMapNested<A> editOrNewConditionsMap() {
    return this.withNewConditionsMapLike(Optional.ofNullable(this.buildConditionsMap()).orElse(new ConditionsMapBuilder().build()));
  }
  
  public ConditionsMapNested<A> editOrNewConditionsMapLike(ConditionsMap item) {
    return this.withNewConditionsMapLike(Optional.ofNullable(this.buildConditionsMap()).orElse(item));
  }
  
  public DenyNested<A> editOrNewDeny() {
    return this.withNewDenyLike(Optional.ofNullable(this.buildDeny()).orElse(new UnconditionalDecisionBuilder().build()));
  }
  
  public DenyNested<A> editOrNewDenyLike(UnconditionalDecision item) {
    return this.withNewDenyLike(Optional.ofNullable(this.buildDeny()).orElse(item));
  }
  
  public NoOpinionNested<A> editOrNewNoOpinion() {
    return this.withNewNoOpinionLike(Optional.ofNullable(this.buildNoOpinion()).orElse(new UnconditionalDecisionBuilder().build()));
  }
  
  public NoOpinionNested<A> editOrNewNoOpinionLike(UnconditionalDecision item) {
    return this.withNewNoOpinionLike(Optional.ofNullable(this.buildNoOpinion()).orElse(item));
  }
  
  public UnionNested<A> editUnion(int index) {
    if (union.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "union"));
    }
    return this.setNewUnionLike(index, this.buildUnion(index));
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
    ConditionsAwareDecisionFluent that = (ConditionsAwareDecisionFluent) o;
    if (!(Objects.equals(allow, that.allow))) {
      return false;
    }
    if (!(Objects.equals(conditionsMap, that.conditionsMap))) {
      return false;
    }
    if (!(Objects.equals(deny, that.deny))) {
      return false;
    }
    if (!(Objects.equals(noOpinion, that.noOpinion))) {
      return false;
    }
    if (!(Objects.equals(type, that.type))) {
      return false;
    }
    if (!(Objects.equals(union, that.union))) {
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
  
  public String getType() {
    return this.type;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasAllow() {
    return this.allow != null;
  }
  
  public boolean hasConditionsMap() {
    return this.conditionsMap != null;
  }
  
  public boolean hasDeny() {
    return this.deny != null;
  }
  
  public boolean hasMatchingUnion(Predicate<NamedConditionsAwareDecisionBuilder> predicate) {
      for (NamedConditionsAwareDecisionBuilder item : union) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasNoOpinion() {
    return this.noOpinion != null;
  }
  
  public boolean hasType() {
    return this.type != null;
  }
  
  public boolean hasUnion() {
    return this.union != null && !(this.union.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(allow, conditionsMap, deny, noOpinion, type, union, additionalProperties);
  }
  
  public A removeAllFromUnion(Collection<NamedConditionsAwareDecision> items) {
    if (this.union == null) {
      return (A) this;
    }
    for (NamedConditionsAwareDecision item : items) {
        NamedConditionsAwareDecisionBuilder builder = new NamedConditionsAwareDecisionBuilder(item);
        _visitables.get("union").remove(builder);
        this.union.remove(builder);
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
  
  public A removeFromUnion(NamedConditionsAwareDecision... items) {
    if (this.union == null) {
      return (A) this;
    }
    for (NamedConditionsAwareDecision item : items) {
        NamedConditionsAwareDecisionBuilder builder = new NamedConditionsAwareDecisionBuilder(item);
        _visitables.get("union").remove(builder);
        this.union.remove(builder);
    }
    return (A) this;
  }
  
  public A removeMatchingFromUnion(Predicate<NamedConditionsAwareDecisionBuilder> predicate) {
    if (union == null) {
      return (A) this;
    }
    Iterator<NamedConditionsAwareDecisionBuilder> each = union.iterator();
    List visitables = _visitables.get("union");
    while (each.hasNext()) {
        NamedConditionsAwareDecisionBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public UnionNested<A> setNewUnionLike(int index,NamedConditionsAwareDecision item) {
    return new UnionNested(index, item);
  }
  
  public A setToUnion(int index,NamedConditionsAwareDecision item) {
    if (this.union == null) {
      this.union = new ArrayList();
    }
    NamedConditionsAwareDecisionBuilder builder = new NamedConditionsAwareDecisionBuilder(item);
    if (index < 0 || index >= union.size()) {
        _visitables.get("union").add(builder);
        union.add(builder);
    } else {
        _visitables.get("union").add(builder);
        union.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(allow == null)) {
        sb.append("allow:");
        sb.append(allow);
        sb.append(",");
    }
    if (!(conditionsMap == null)) {
        sb.append("conditionsMap:");
        sb.append(conditionsMap);
        sb.append(",");
    }
    if (!(deny == null)) {
        sb.append("deny:");
        sb.append(deny);
        sb.append(",");
    }
    if (!(noOpinion == null)) {
        sb.append("noOpinion:");
        sb.append(noOpinion);
        sb.append(",");
    }
    if (!(type == null)) {
        sb.append("type:");
        sb.append(type);
        sb.append(",");
    }
    if (!(union == null) && !(union.isEmpty())) {
        sb.append("union:");
        sb.append(union);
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
  
  public A withAllow(UnconditionalDecision allow) {
    this._visitables.remove("allow");
    if (allow != null) {
        this.allow = new UnconditionalDecisionBuilder(allow);
        this._visitables.get("allow").add(this.allow);
    } else {
        this.allow = null;
        this._visitables.get("allow").remove(this.allow);
    }
    return (A) this;
  }
  
  public A withConditionsMap(ConditionsMap conditionsMap) {
    this._visitables.remove("conditionsMap");
    if (conditionsMap != null) {
        this.conditionsMap = new ConditionsMapBuilder(conditionsMap);
        this._visitables.get("conditionsMap").add(this.conditionsMap);
    } else {
        this.conditionsMap = null;
        this._visitables.get("conditionsMap").remove(this.conditionsMap);
    }
    return (A) this;
  }
  
  public A withDeny(UnconditionalDecision deny) {
    this._visitables.remove("deny");
    if (deny != null) {
        this.deny = new UnconditionalDecisionBuilder(deny);
        this._visitables.get("deny").add(this.deny);
    } else {
        this.deny = null;
        this._visitables.get("deny").remove(this.deny);
    }
    return (A) this;
  }
  
  public AllowNested<A> withNewAllow() {
    return new AllowNested(null);
  }
  
  public A withNewAllow(String evaluationError,String reason) {
    return (A) this.withAllow(new UnconditionalDecision(evaluationError, reason));
  }
  
  public AllowNested<A> withNewAllowLike(UnconditionalDecision item) {
    return new AllowNested(item);
  }
  
  public ConditionsMapNested<A> withNewConditionsMap() {
    return new ConditionsMapNested(null);
  }
  
  public ConditionsMapNested<A> withNewConditionsMapLike(ConditionsMap item) {
    return new ConditionsMapNested(item);
  }
  
  public DenyNested<A> withNewDeny() {
    return new DenyNested(null);
  }
  
  public A withNewDeny(String evaluationError,String reason) {
    return (A) this.withDeny(new UnconditionalDecision(evaluationError, reason));
  }
  
  public DenyNested<A> withNewDenyLike(UnconditionalDecision item) {
    return new DenyNested(item);
  }
  
  public NoOpinionNested<A> withNewNoOpinion() {
    return new NoOpinionNested(null);
  }
  
  public A withNewNoOpinion(String evaluationError,String reason) {
    return (A) this.withNoOpinion(new UnconditionalDecision(evaluationError, reason));
  }
  
  public NoOpinionNested<A> withNewNoOpinionLike(UnconditionalDecision item) {
    return new NoOpinionNested(item);
  }
  
  public A withNoOpinion(UnconditionalDecision noOpinion) {
    this._visitables.remove("noOpinion");
    if (noOpinion != null) {
        this.noOpinion = new UnconditionalDecisionBuilder(noOpinion);
        this._visitables.get("noOpinion").add(this.noOpinion);
    } else {
        this.noOpinion = null;
        this._visitables.get("noOpinion").remove(this.noOpinion);
    }
    return (A) this;
  }
  
  public A withType(String type) {
    this.type = type;
    return (A) this;
  }
  
  public A withUnion(List<NamedConditionsAwareDecision> union) {
    if (this.union != null) {
      this._visitables.get("union").clear();
    }
    if (union != null) {
        this.union = new ArrayList();
        for (NamedConditionsAwareDecision item : union) {
          this.addToUnion(item);
        }
    } else {
      this.union = null;
    }
    return (A) this;
  }
  
  public A withUnion(NamedConditionsAwareDecision... union) {
    if (this.union != null) {
        this.union.clear();
        _visitables.remove("union");
    }
    if (union != null) {
      for (NamedConditionsAwareDecision item : union) {
        this.addToUnion(item);
      }
    }
    return (A) this;
  }
  public class AllowNested<N> extends UnconditionalDecisionFluent<AllowNested<N>> implements Nested<N>{
  
    UnconditionalDecisionBuilder builder;
  
    AllowNested(UnconditionalDecision item) {
      this.builder = new UnconditionalDecisionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsAwareDecisionFluent.this.withAllow(builder.build());
    }
    
    public N endAllow() {
      return and();
    }
    
  }
  public class ConditionsMapNested<N> extends ConditionsMapFluent<ConditionsMapNested<N>> implements Nested<N>{
  
    ConditionsMapBuilder builder;
  
    ConditionsMapNested(ConditionsMap item) {
      this.builder = new ConditionsMapBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsAwareDecisionFluent.this.withConditionsMap(builder.build());
    }
    
    public N endConditionsMap() {
      return and();
    }
    
  }
  public class DenyNested<N> extends UnconditionalDecisionFluent<DenyNested<N>> implements Nested<N>{
  
    UnconditionalDecisionBuilder builder;
  
    DenyNested(UnconditionalDecision item) {
      this.builder = new UnconditionalDecisionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsAwareDecisionFluent.this.withDeny(builder.build());
    }
    
    public N endDeny() {
      return and();
    }
    
  }
  public class NoOpinionNested<N> extends UnconditionalDecisionFluent<NoOpinionNested<N>> implements Nested<N>{
  
    UnconditionalDecisionBuilder builder;
  
    NoOpinionNested(UnconditionalDecision item) {
      this.builder = new UnconditionalDecisionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsAwareDecisionFluent.this.withNoOpinion(builder.build());
    }
    
    public N endNoOpinion() {
      return and();
    }
    
  }
  public class UnionNested<N> extends NamedConditionsAwareDecisionFluent<UnionNested<N>> implements Nested<N>{
  
    NamedConditionsAwareDecisionBuilder builder;
    int index;
  
    UnionNested(int index,NamedConditionsAwareDecision item) {
      this.index = index;
      this.builder = new NamedConditionsAwareDecisionBuilder(this, item);
    }
  
    public N and() {
      return (N) ConditionsAwareDecisionFluent.this.setToUnion(index, builder.build());
    }
    
    public N endUnion() {
      return and();
    }
    
  }
}