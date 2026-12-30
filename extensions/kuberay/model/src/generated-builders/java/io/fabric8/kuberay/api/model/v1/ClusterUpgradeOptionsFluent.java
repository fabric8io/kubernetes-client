package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Integer;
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
public class ClusterUpgradeOptionsFluent<A extends io.fabric8.kuberay.api.model.v1.ClusterUpgradeOptionsFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String gatewayClassName;
  private GatewayReferenceBuilder gatewayRef;
  private Integer intervalSeconds;
  private Integer maxSurgePercent;
  private Integer stepSizePercent;

  public ClusterUpgradeOptionsFluent() {
  }
  
  public ClusterUpgradeOptionsFluent(ClusterUpgradeOptions instance) {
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
  
  public GatewayReference buildGatewayRef() {
    return this.gatewayRef != null ? this.gatewayRef.build() : null;
  }
  
  protected void copyInstance(ClusterUpgradeOptions instance) {
    instance = instance != null ? instance : new ClusterUpgradeOptions();
    if (instance != null) {
        this.withGatewayClassName(instance.getGatewayClassName());
        this.withGatewayRef(instance.getGatewayRef());
        this.withIntervalSeconds(instance.getIntervalSeconds());
        this.withMaxSurgePercent(instance.getMaxSurgePercent());
        this.withStepSizePercent(instance.getStepSizePercent());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public GatewayRefNested<A> editGatewayRef() {
    return this.withNewGatewayRefLike(Optional.ofNullable(this.buildGatewayRef()).orElse(null));
  }
  
  public GatewayRefNested<A> editOrNewGatewayRef() {
    return this.withNewGatewayRefLike(Optional.ofNullable(this.buildGatewayRef()).orElse(new GatewayReferenceBuilder().build()));
  }
  
  public GatewayRefNested<A> editOrNewGatewayRefLike(GatewayReference item) {
    return this.withNewGatewayRefLike(Optional.ofNullable(this.buildGatewayRef()).orElse(item));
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
    ClusterUpgradeOptionsFluent that = (ClusterUpgradeOptionsFluent) o;
    if (!(Objects.equals(gatewayClassName, that.gatewayClassName))) {
      return false;
    }
    if (!(Objects.equals(gatewayRef, that.gatewayRef))) {
      return false;
    }
    if (!(Objects.equals(intervalSeconds, that.intervalSeconds))) {
      return false;
    }
    if (!(Objects.equals(maxSurgePercent, that.maxSurgePercent))) {
      return false;
    }
    if (!(Objects.equals(stepSizePercent, that.stepSizePercent))) {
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
  
  public String getGatewayClassName() {
    return this.gatewayClassName;
  }
  
  public Integer getIntervalSeconds() {
    return this.intervalSeconds;
  }
  
  public Integer getMaxSurgePercent() {
    return this.maxSurgePercent;
  }
  
  public Integer getStepSizePercent() {
    return this.stepSizePercent;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasGatewayClassName() {
    return this.gatewayClassName != null;
  }
  
  public boolean hasGatewayRef() {
    return this.gatewayRef != null;
  }
  
  public boolean hasIntervalSeconds() {
    return this.intervalSeconds != null;
  }
  
  public boolean hasMaxSurgePercent() {
    return this.maxSurgePercent != null;
  }
  
  public boolean hasStepSizePercent() {
    return this.stepSizePercent != null;
  }
  
  public int hashCode() {
    return Objects.hash(gatewayClassName, gatewayRef, intervalSeconds, maxSurgePercent, stepSizePercent, additionalProperties);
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
    if (!(gatewayClassName == null)) {
        sb.append("gatewayClassName:");
        sb.append(gatewayClassName);
        sb.append(",");
    }
    if (!(gatewayRef == null)) {
        sb.append("gatewayRef:");
        sb.append(gatewayRef);
        sb.append(",");
    }
    if (!(intervalSeconds == null)) {
        sb.append("intervalSeconds:");
        sb.append(intervalSeconds);
        sb.append(",");
    }
    if (!(maxSurgePercent == null)) {
        sb.append("maxSurgePercent:");
        sb.append(maxSurgePercent);
        sb.append(",");
    }
    if (!(stepSizePercent == null)) {
        sb.append("stepSizePercent:");
        sb.append(stepSizePercent);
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
  
  public A withGatewayClassName(String gatewayClassName) {
    this.gatewayClassName = gatewayClassName;
    return (A) this;
  }
  
  public A withGatewayRef(GatewayReference gatewayRef) {
    this._visitables.remove("gatewayRef");
    if (gatewayRef != null) {
        this.gatewayRef = new GatewayReferenceBuilder(gatewayRef);
        this._visitables.get("gatewayRef").add(this.gatewayRef);
    } else {
        this.gatewayRef = null;
        this._visitables.get("gatewayRef").remove(this.gatewayRef);
    }
    return (A) this;
  }
  
  public A withIntervalSeconds(Integer intervalSeconds) {
    this.intervalSeconds = intervalSeconds;
    return (A) this;
  }
  
  public A withMaxSurgePercent(Integer maxSurgePercent) {
    this.maxSurgePercent = maxSurgePercent;
    return (A) this;
  }
  
  public GatewayRefNested<A> withNewGatewayRef() {
    return new GatewayRefNested(null);
  }
  
  public A withNewGatewayRef(String name,String namespace,Integer port,String sectionName) {
    return (A) this.withGatewayRef(new GatewayReference(name, namespace, port, sectionName));
  }
  
  public GatewayRefNested<A> withNewGatewayRefLike(GatewayReference item) {
    return new GatewayRefNested(item);
  }
  
  public A withStepSizePercent(Integer stepSizePercent) {
    this.stepSizePercent = stepSizePercent;
    return (A) this;
  }
  public class GatewayRefNested<N> extends GatewayReferenceFluent<GatewayRefNested<N>> implements Nested<N>{
  
    GatewayReferenceBuilder builder;
  
    GatewayRefNested(GatewayReference item) {
      this.builder = new GatewayReferenceBuilder(this, item);
    }
  
    public N and() {
      return (N) ClusterUpgradeOptionsFluent.this.withGatewayRef(builder.build());
    }
    
    public N endGatewayRef() {
      return and();
    }
    
  }
}