package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.PodTemplateSpec;
import io.fabric8.kubernetes.api.model.PodTemplateSpecBuilder;
import io.fabric8.kubernetes.api.model.PodTemplateSpecFluent;
import java.lang.Boolean;
import java.lang.Integer;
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
public class WorkerGroupSpecFluent<A extends io.fabric8.kuberay.api.model.v1.WorkerGroupSpecFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String groupName;
  private Integer idleTimeoutSeconds;
  private ArrayList<LabelRefBuilder> labelRefs = new ArrayList<LabelRefBuilder>();
  private Map<String,String> labels;
  private Integer maxReplicas;
  private Integer minReplicas;
  private Integer numOfHosts;
  private Integer priority;
  private Map<String,String> rayStartParams;
  private Integer replicas;
  private Map<String,String> resources;
  private ScaleStrategyBuilder scaleStrategy;
  private Boolean suspend;
  private PodTemplateSpecBuilder template;

  public WorkerGroupSpecFluent() {
  }
  
  public WorkerGroupSpecFluent(WorkerGroupSpec instance) {
    this.copyInstance(instance);
  }

  public A addAllToLabelRefs(Collection<LabelRef> items) {
    if (this.labelRefs == null) {
      this.labelRefs = new ArrayList();
    }
    for (LabelRef item : items) {
        LabelRefBuilder builder = new LabelRefBuilder(item);
        _visitables.get("labelRefs").add(builder);
        this.labelRefs.add(builder);
    }
    return (A) this;
  }
  
  public LabelRefsNested<A> addNewLabelRef() {
    return new LabelRefsNested(-1, null);
  }
  
  public LabelRefsNested<A> addNewLabelRefLike(LabelRef item) {
    return new LabelRefsNested(-1, item);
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
  
  public A addToLabelRefs(LabelRef... items) {
    if (this.labelRefs == null) {
      this.labelRefs = new ArrayList();
    }
    for (LabelRef item : items) {
        LabelRefBuilder builder = new LabelRefBuilder(item);
        _visitables.get("labelRefs").add(builder);
        this.labelRefs.add(builder);
    }
    return (A) this;
  }
  
  public A addToLabelRefs(int index,LabelRef item) {
    if (this.labelRefs == null) {
      this.labelRefs = new ArrayList();
    }
    LabelRefBuilder builder = new LabelRefBuilder(item);
    if (index < 0 || index >= labelRefs.size()) {
        _visitables.get("labelRefs").add(builder);
        labelRefs.add(builder);
    } else {
        _visitables.get("labelRefs").add(builder);
        labelRefs.add(index, builder);
    }
    return (A) this;
  }
  
  public A addToLabels(Map<String,String> map) {
    if (this.labels == null && map != null) {
      this.labels = new LinkedHashMap();
    }
    if (map != null) {
      this.labels.putAll(map);
    }
    return (A) this;
  }
  
  public A addToLabels(String key,String value) {
    if (this.labels == null && key != null && value != null) {
      this.labels = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.labels.put(key, value);
    }
    return (A) this;
  }
  
  public A addToRayStartParams(Map<String,String> map) {
    if (this.rayStartParams == null && map != null) {
      this.rayStartParams = new LinkedHashMap();
    }
    if (map != null) {
      this.rayStartParams.putAll(map);
    }
    return (A) this;
  }
  
  public A addToRayStartParams(String key,String value) {
    if (this.rayStartParams == null && key != null && value != null) {
      this.rayStartParams = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.rayStartParams.put(key, value);
    }
    return (A) this;
  }
  
  public A addToResources(Map<String,String> map) {
    if (this.resources == null && map != null) {
      this.resources = new LinkedHashMap();
    }
    if (map != null) {
      this.resources.putAll(map);
    }
    return (A) this;
  }
  
  public A addToResources(String key,String value) {
    if (this.resources == null && key != null && value != null) {
      this.resources = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.resources.put(key, value);
    }
    return (A) this;
  }
  
  public LabelRef buildFirstLabelRef() {
    return this.labelRefs.get(0).build();
  }
  
  public LabelRef buildLabelRef(int index) {
    return this.labelRefs.get(index).build();
  }
  
  public List<LabelRef> buildLabelRefs() {
    return this.labelRefs != null ? build(labelRefs) : null;
  }
  
  public LabelRef buildLastLabelRef() {
    return this.labelRefs.get(labelRefs.size() - 1).build();
  }
  
  public LabelRef buildMatchingLabelRef(Predicate<LabelRefBuilder> predicate) {
      for (LabelRefBuilder item : labelRefs) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public ScaleStrategy buildScaleStrategy() {
    return this.scaleStrategy != null ? this.scaleStrategy.build() : null;
  }
  
  public PodTemplateSpec buildTemplate() {
    return this.template != null ? this.template.build() : null;
  }
  
  protected void copyInstance(WorkerGroupSpec instance) {
    instance = instance != null ? instance : new WorkerGroupSpec();
    if (instance != null) {
        this.withGroupName(instance.getGroupName());
        this.withIdleTimeoutSeconds(instance.getIdleTimeoutSeconds());
        this.withLabelRefs(instance.getLabelRefs());
        this.withLabels(instance.getLabels());
        this.withMaxReplicas(instance.getMaxReplicas());
        this.withMinReplicas(instance.getMinReplicas());
        this.withNumOfHosts(instance.getNumOfHosts());
        this.withPriority(instance.getPriority());
        this.withRayStartParams(instance.getRayStartParams());
        this.withReplicas(instance.getReplicas());
        this.withResources(instance.getResources());
        this.withScaleStrategy(instance.getScaleStrategy());
        this.withSuspend(instance.getSuspend());
        this.withTemplate(instance.getTemplate());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public LabelRefsNested<A> editFirstLabelRef() {
    if (labelRefs.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "labelRefs"));
    }
    return this.setNewLabelRefLike(0, this.buildLabelRef(0));
  }
  
  public LabelRefsNested<A> editLabelRef(int index) {
    if (labelRefs.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "labelRefs"));
    }
    return this.setNewLabelRefLike(index, this.buildLabelRef(index));
  }
  
  public LabelRefsNested<A> editLastLabelRef() {
    int index = labelRefs.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "labelRefs"));
    }
    return this.setNewLabelRefLike(index, this.buildLabelRef(index));
  }
  
  public LabelRefsNested<A> editMatchingLabelRef(Predicate<LabelRefBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < labelRefs.size();i++) {
      if (predicate.test(labelRefs.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "labelRefs"));
    }
    return this.setNewLabelRefLike(index, this.buildLabelRef(index));
  }
  
  public ScaleStrategyNested<A> editOrNewScaleStrategy() {
    return this.withNewScaleStrategyLike(Optional.ofNullable(this.buildScaleStrategy()).orElse(new ScaleStrategyBuilder().build()));
  }
  
  public ScaleStrategyNested<A> editOrNewScaleStrategyLike(ScaleStrategy item) {
    return this.withNewScaleStrategyLike(Optional.ofNullable(this.buildScaleStrategy()).orElse(item));
  }
  
  public TemplateNested<A> editOrNewTemplate() {
    return this.withNewTemplateLike(Optional.ofNullable(this.buildTemplate()).orElse(new PodTemplateSpecBuilder().build()));
  }
  
  public TemplateNested<A> editOrNewTemplateLike(PodTemplateSpec item) {
    return this.withNewTemplateLike(Optional.ofNullable(this.buildTemplate()).orElse(item));
  }
  
  public ScaleStrategyNested<A> editScaleStrategy() {
    return this.withNewScaleStrategyLike(Optional.ofNullable(this.buildScaleStrategy()).orElse(null));
  }
  
  public TemplateNested<A> editTemplate() {
    return this.withNewTemplateLike(Optional.ofNullable(this.buildTemplate()).orElse(null));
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
    WorkerGroupSpecFluent that = (WorkerGroupSpecFluent) o;
    if (!(Objects.equals(groupName, that.groupName))) {
      return false;
    }
    if (!(Objects.equals(idleTimeoutSeconds, that.idleTimeoutSeconds))) {
      return false;
    }
    if (!(Objects.equals(labelRefs, that.labelRefs))) {
      return false;
    }
    if (!(Objects.equals(labels, that.labels))) {
      return false;
    }
    if (!(Objects.equals(maxReplicas, that.maxReplicas))) {
      return false;
    }
    if (!(Objects.equals(minReplicas, that.minReplicas))) {
      return false;
    }
    if (!(Objects.equals(numOfHosts, that.numOfHosts))) {
      return false;
    }
    if (!(Objects.equals(priority, that.priority))) {
      return false;
    }
    if (!(Objects.equals(rayStartParams, that.rayStartParams))) {
      return false;
    }
    if (!(Objects.equals(replicas, that.replicas))) {
      return false;
    }
    if (!(Objects.equals(resources, that.resources))) {
      return false;
    }
    if (!(Objects.equals(scaleStrategy, that.scaleStrategy))) {
      return false;
    }
    if (!(Objects.equals(suspend, that.suspend))) {
      return false;
    }
    if (!(Objects.equals(template, that.template))) {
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
  
  public String getGroupName() {
    return this.groupName;
  }
  
  public Integer getIdleTimeoutSeconds() {
    return this.idleTimeoutSeconds;
  }
  
  public Map<String,String> getLabels() {
    return this.labels;
  }
  
  public Integer getMaxReplicas() {
    return this.maxReplicas;
  }
  
  public Integer getMinReplicas() {
    return this.minReplicas;
  }
  
  public Integer getNumOfHosts() {
    return this.numOfHosts;
  }
  
  public Integer getPriority() {
    return this.priority;
  }
  
  public Map<String,String> getRayStartParams() {
    return this.rayStartParams;
  }
  
  public Integer getReplicas() {
    return this.replicas;
  }
  
  public Map<String,String> getResources() {
    return this.resources;
  }
  
  public Boolean getSuspend() {
    return this.suspend;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasGroupName() {
    return this.groupName != null;
  }
  
  public boolean hasIdleTimeoutSeconds() {
    return this.idleTimeoutSeconds != null;
  }
  
  public boolean hasLabelRefs() {
    return this.labelRefs != null && !(this.labelRefs.isEmpty());
  }
  
  public boolean hasLabels() {
    return this.labels != null;
  }
  
  public boolean hasMatchingLabelRef(Predicate<LabelRefBuilder> predicate) {
      for (LabelRefBuilder item : labelRefs) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasMaxReplicas() {
    return this.maxReplicas != null;
  }
  
  public boolean hasMinReplicas() {
    return this.minReplicas != null;
  }
  
  public boolean hasNumOfHosts() {
    return this.numOfHosts != null;
  }
  
  public boolean hasPriority() {
    return this.priority != null;
  }
  
  public boolean hasRayStartParams() {
    return this.rayStartParams != null;
  }
  
  public boolean hasReplicas() {
    return this.replicas != null;
  }
  
  public boolean hasResources() {
    return this.resources != null;
  }
  
  public boolean hasScaleStrategy() {
    return this.scaleStrategy != null;
  }
  
  public boolean hasSuspend() {
    return this.suspend != null;
  }
  
  public boolean hasTemplate() {
    return this.template != null;
  }
  
  public int hashCode() {
    return Objects.hash(groupName, idleTimeoutSeconds, labelRefs, labels, maxReplicas, minReplicas, numOfHosts, priority, rayStartParams, replicas, resources, scaleStrategy, suspend, template, additionalProperties);
  }
  
  public A removeAllFromLabelRefs(Collection<LabelRef> items) {
    if (this.labelRefs == null) {
      return (A) this;
    }
    for (LabelRef item : items) {
        LabelRefBuilder builder = new LabelRefBuilder(item);
        _visitables.get("labelRefs").remove(builder);
        this.labelRefs.remove(builder);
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
  
  public A removeFromLabelRefs(LabelRef... items) {
    if (this.labelRefs == null) {
      return (A) this;
    }
    for (LabelRef item : items) {
        LabelRefBuilder builder = new LabelRefBuilder(item);
        _visitables.get("labelRefs").remove(builder);
        this.labelRefs.remove(builder);
    }
    return (A) this;
  }
  
  public A removeFromLabels(String key) {
    if (this.labels == null) {
      return (A) this;
    }
    if (key != null && this.labels != null) {
      this.labels.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromLabels(Map<String,String> map) {
    if (this.labels == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.labels != null) {
          this.labels.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromRayStartParams(String key) {
    if (this.rayStartParams == null) {
      return (A) this;
    }
    if (key != null && this.rayStartParams != null) {
      this.rayStartParams.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromRayStartParams(Map<String,String> map) {
    if (this.rayStartParams == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.rayStartParams != null) {
          this.rayStartParams.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromResources(String key) {
    if (this.resources == null) {
      return (A) this;
    }
    if (key != null && this.resources != null) {
      this.resources.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromResources(Map<String,String> map) {
    if (this.resources == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.resources != null) {
          this.resources.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeMatchingFromLabelRefs(Predicate<LabelRefBuilder> predicate) {
    if (labelRefs == null) {
      return (A) this;
    }
    Iterator<LabelRefBuilder> each = labelRefs.iterator();
    List visitables = _visitables.get("labelRefs");
    while (each.hasNext()) {
        LabelRefBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public LabelRefsNested<A> setNewLabelRefLike(int index,LabelRef item) {
    return new LabelRefsNested(index, item);
  }
  
  public A setToLabelRefs(int index,LabelRef item) {
    if (this.labelRefs == null) {
      this.labelRefs = new ArrayList();
    }
    LabelRefBuilder builder = new LabelRefBuilder(item);
    if (index < 0 || index >= labelRefs.size()) {
        _visitables.get("labelRefs").add(builder);
        labelRefs.add(builder);
    } else {
        _visitables.get("labelRefs").add(builder);
        labelRefs.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(groupName == null)) {
        sb.append("groupName:");
        sb.append(groupName);
        sb.append(",");
    }
    if (!(idleTimeoutSeconds == null)) {
        sb.append("idleTimeoutSeconds:");
        sb.append(idleTimeoutSeconds);
        sb.append(",");
    }
    if (!(labelRefs == null) && !(labelRefs.isEmpty())) {
        sb.append("labelRefs:");
        sb.append(labelRefs);
        sb.append(",");
    }
    if (!(labels == null) && !(labels.isEmpty())) {
        sb.append("labels:");
        sb.append(labels);
        sb.append(",");
    }
    if (!(maxReplicas == null)) {
        sb.append("maxReplicas:");
        sb.append(maxReplicas);
        sb.append(",");
    }
    if (!(minReplicas == null)) {
        sb.append("minReplicas:");
        sb.append(minReplicas);
        sb.append(",");
    }
    if (!(numOfHosts == null)) {
        sb.append("numOfHosts:");
        sb.append(numOfHosts);
        sb.append(",");
    }
    if (!(priority == null)) {
        sb.append("priority:");
        sb.append(priority);
        sb.append(",");
    }
    if (!(rayStartParams == null) && !(rayStartParams.isEmpty())) {
        sb.append("rayStartParams:");
        sb.append(rayStartParams);
        sb.append(",");
    }
    if (!(replicas == null)) {
        sb.append("replicas:");
        sb.append(replicas);
        sb.append(",");
    }
    if (!(resources == null) && !(resources.isEmpty())) {
        sb.append("resources:");
        sb.append(resources);
        sb.append(",");
    }
    if (!(scaleStrategy == null)) {
        sb.append("scaleStrategy:");
        sb.append(scaleStrategy);
        sb.append(",");
    }
    if (!(suspend == null)) {
        sb.append("suspend:");
        sb.append(suspend);
        sb.append(",");
    }
    if (!(template == null)) {
        sb.append("template:");
        sb.append(template);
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
  
  public A withGroupName(String groupName) {
    this.groupName = groupName;
    return (A) this;
  }
  
  public A withIdleTimeoutSeconds(Integer idleTimeoutSeconds) {
    this.idleTimeoutSeconds = idleTimeoutSeconds;
    return (A) this;
  }
  
  public A withLabelRefs(List<LabelRef> labelRefs) {
    if (this.labelRefs != null) {
      this._visitables.get("labelRefs").clear();
    }
    if (labelRefs != null) {
        this.labelRefs = new ArrayList();
        for (LabelRef item : labelRefs) {
          this.addToLabelRefs(item);
        }
    } else {
      this.labelRefs = null;
    }
    return (A) this;
  }
  
  public A withLabelRefs(LabelRef... labelRefs) {
    if (this.labelRefs != null) {
        this.labelRefs.clear();
        _visitables.remove("labelRefs");
    }
    if (labelRefs != null) {
      for (LabelRef item : labelRefs) {
        this.addToLabelRefs(item);
      }
    }
    return (A) this;
  }
  
  public <K,V>A withLabels(Map<String,String> labels) {
    if (labels == null) {
      this.labels = null;
    } else {
      this.labels = new LinkedHashMap(labels);
    }
    return (A) this;
  }
  
  public A withMaxReplicas(Integer maxReplicas) {
    this.maxReplicas = maxReplicas;
    return (A) this;
  }
  
  public A withMinReplicas(Integer minReplicas) {
    this.minReplicas = minReplicas;
    return (A) this;
  }
  
  public ScaleStrategyNested<A> withNewScaleStrategy() {
    return new ScaleStrategyNested(null);
  }
  
  public ScaleStrategyNested<A> withNewScaleStrategyLike(ScaleStrategy item) {
    return new ScaleStrategyNested(item);
  }
  
  public TemplateNested<A> withNewTemplate() {
    return new TemplateNested(null);
  }
  
  public TemplateNested<A> withNewTemplateLike(PodTemplateSpec item) {
    return new TemplateNested(item);
  }
  
  public A withNumOfHosts(Integer numOfHosts) {
    this.numOfHosts = numOfHosts;
    return (A) this;
  }
  
  public A withPriority(Integer priority) {
    this.priority = priority;
    return (A) this;
  }
  
  public <K,V>A withRayStartParams(Map<String,String> rayStartParams) {
    if (rayStartParams == null) {
      this.rayStartParams = null;
    } else {
      this.rayStartParams = new LinkedHashMap(rayStartParams);
    }
    return (A) this;
  }
  
  public A withReplicas(Integer replicas) {
    this.replicas = replicas;
    return (A) this;
  }
  
  public <K,V>A withResources(Map<String,String> resources) {
    if (resources == null) {
      this.resources = null;
    } else {
      this.resources = new LinkedHashMap(resources);
    }
    return (A) this;
  }
  
  public A withScaleStrategy(ScaleStrategy scaleStrategy) {
    this._visitables.remove("scaleStrategy");
    if (scaleStrategy != null) {
        this.scaleStrategy = new ScaleStrategyBuilder(scaleStrategy);
        this._visitables.get("scaleStrategy").add(this.scaleStrategy);
    } else {
        this.scaleStrategy = null;
        this._visitables.get("scaleStrategy").remove(this.scaleStrategy);
    }
    return (A) this;
  }
  
  public A withSuspend() {
    return withSuspend(true);
  }
  
  public A withSuspend(Boolean suspend) {
    this.suspend = suspend;
    return (A) this;
  }
  
  public A withTemplate(PodTemplateSpec template) {
    this._visitables.remove("template");
    if (template != null) {
        this.template = new PodTemplateSpecBuilder(template);
        this._visitables.get("template").add(this.template);
    } else {
        this.template = null;
        this._visitables.get("template").remove(this.template);
    }
    return (A) this;
  }
  public class LabelRefsNested<N> extends LabelRefFluent<LabelRefsNested<N>> implements Nested<N>{
  
    LabelRefBuilder builder;
    int index;
  
    LabelRefsNested(int index,LabelRef item) {
      this.index = index;
      this.builder = new LabelRefBuilder(this, item);
    }
  
    public N and() {
      return (N) WorkerGroupSpecFluent.this.setToLabelRefs(index, builder.build());
    }
    
    public N endLabelRef() {
      return and();
    }
    
  }
  public class ScaleStrategyNested<N> extends ScaleStrategyFluent<ScaleStrategyNested<N>> implements Nested<N>{
  
    ScaleStrategyBuilder builder;
  
    ScaleStrategyNested(ScaleStrategy item) {
      this.builder = new ScaleStrategyBuilder(this, item);
    }
  
    public N and() {
      return (N) WorkerGroupSpecFluent.this.withScaleStrategy(builder.build());
    }
    
    public N endScaleStrategy() {
      return and();
    }
    
  }
  public class TemplateNested<N> extends PodTemplateSpecFluent<TemplateNested<N>> implements Nested<N>{
  
    PodTemplateSpecBuilder builder;
  
    TemplateNested(PodTemplateSpec item) {
      this.builder = new PodTemplateSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) WorkerGroupSpecFluent.this.withTemplate(builder.build());
    }
    
    public N endTemplate() {
      return and();
    }
    
  }
}