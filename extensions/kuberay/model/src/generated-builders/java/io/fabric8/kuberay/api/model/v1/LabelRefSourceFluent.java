package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class LabelRefSourceFluent<A extends io.fabric8.kuberay.api.model.v1.LabelRefSourceFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private NodeFieldRefBuilder nodeRef;

  public LabelRefSourceFluent() {
  }
  
  public LabelRefSourceFluent(LabelRefSource instance) {
    this.copyInstance(instance);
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
  
  public NodeFieldRef buildNodeRef() {
    return this.nodeRef != null ? this.nodeRef.build() : null;
  }
  
  protected void copyInstance(LabelRefSource instance) {
    instance = instance != null ? instance : new LabelRefSource();
    if (instance != null) {
        this.withNodeRef(instance.getNodeRef());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public NodeRefNested<A> editNodeRef() {
    return this.withNewNodeRefLike(Optional.ofNullable(this.buildNodeRef()).orElse(null));
  }
  
  public NodeRefNested<A> editOrNewNodeRef() {
    return this.withNewNodeRefLike(Optional.ofNullable(this.buildNodeRef()).orElse(new NodeFieldRefBuilder().build()));
  }
  
  public NodeRefNested<A> editOrNewNodeRefLike(NodeFieldRef item) {
    return this.withNewNodeRefLike(Optional.ofNullable(this.buildNodeRef()).orElse(item));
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
    LabelRefSourceFluent that = (LabelRefSourceFluent) o;
    if (!(Objects.equals(nodeRef, that.nodeRef))) {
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
  
  public boolean hasNodeRef() {
    return this.nodeRef != null;
  }
  
  public int hashCode() {
    return Objects.hash(nodeRef, additionalProperties);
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
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(nodeRef == null)) {
        sb.append("nodeRef:");
        sb.append(nodeRef);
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
  
  public NodeRefNested<A> withNewNodeRef() {
    return new NodeRefNested(null);
  }
  
  public A withNewNodeRef(String fieldPath) {
    return (A) this.withNodeRef(new NodeFieldRef(fieldPath));
  }
  
  public NodeRefNested<A> withNewNodeRefLike(NodeFieldRef item) {
    return new NodeRefNested(item);
  }
  
  public A withNodeRef(NodeFieldRef nodeRef) {
    this._visitables.remove("nodeRef");
    if (nodeRef != null) {
        this.nodeRef = new NodeFieldRefBuilder(nodeRef);
        this._visitables.get("nodeRef").add(this.nodeRef);
    } else {
        this.nodeRef = null;
        this._visitables.get("nodeRef").remove(this.nodeRef);
    }
    return (A) this;
  }
  public class NodeRefNested<N> extends NodeFieldRefFluent<NodeRefNested<N>> implements Nested<N>{
  
    NodeFieldRefBuilder builder;
  
    NodeRefNested(NodeFieldRef item) {
      this.builder = new NodeFieldRefBuilder(this, item);
    }
  
    public N and() {
      return (N) LabelRefSourceFluent.this.withNodeRef(builder.build());
    }
    
    public N endNodeRef() {
      return and();
    }
    
  }
}