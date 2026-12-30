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
public class HistoryServerOptionsFluent<A extends io.fabric8.kuberay.api.model.v1.HistoryServerOptionsFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private CollectorOptionsBuilder collectorOptions;

  public HistoryServerOptionsFluent() {
  }
  
  public HistoryServerOptionsFluent(HistoryServerOptions instance) {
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
  
  public CollectorOptions buildCollectorOptions() {
    return this.collectorOptions != null ? this.collectorOptions.build() : null;
  }
  
  protected void copyInstance(HistoryServerOptions instance) {
    instance = instance != null ? instance : new HistoryServerOptions();
    if (instance != null) {
        this.withCollectorOptions(instance.getCollectorOptions());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public CollectorOptionsNested<A> editCollectorOptions() {
    return this.withNewCollectorOptionsLike(Optional.ofNullable(this.buildCollectorOptions()).orElse(null));
  }
  
  public CollectorOptionsNested<A> editOrNewCollectorOptions() {
    return this.withNewCollectorOptionsLike(Optional.ofNullable(this.buildCollectorOptions()).orElse(new CollectorOptionsBuilder().build()));
  }
  
  public CollectorOptionsNested<A> editOrNewCollectorOptionsLike(CollectorOptions item) {
    return this.withNewCollectorOptionsLike(Optional.ofNullable(this.buildCollectorOptions()).orElse(item));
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
    HistoryServerOptionsFluent that = (HistoryServerOptionsFluent) o;
    if (!(Objects.equals(collectorOptions, that.collectorOptions))) {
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
  
  public boolean hasCollectorOptions() {
    return this.collectorOptions != null;
  }
  
  public int hashCode() {
    return Objects.hash(collectorOptions, additionalProperties);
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
    if (!(collectorOptions == null)) {
        sb.append("collectorOptions:");
        sb.append(collectorOptions);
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
  
  public A withCollectorOptions(CollectorOptions collectorOptions) {
    this._visitables.remove("collectorOptions");
    if (collectorOptions != null) {
        this.collectorOptions = new CollectorOptionsBuilder(collectorOptions);
        this._visitables.get("collectorOptions").add(this.collectorOptions);
    } else {
        this.collectorOptions = null;
        this._visitables.get("collectorOptions").remove(this.collectorOptions);
    }
    return (A) this;
  }
  
  public CollectorOptionsNested<A> withNewCollectorOptions() {
    return new CollectorOptionsNested(null);
  }
  
  public CollectorOptionsNested<A> withNewCollectorOptionsLike(CollectorOptions item) {
    return new CollectorOptionsNested(item);
  }
  public class CollectorOptionsNested<N> extends CollectorOptionsFluent<CollectorOptionsNested<N>> implements Nested<N>{
  
    CollectorOptionsBuilder builder;
  
    CollectorOptionsNested(CollectorOptions item) {
      this.builder = new CollectorOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) HistoryServerOptionsFluent.this.withCollectorOptions(builder.build());
    }
    
    public N endCollectorOptions() {
      return and();
    }
    
  }
}