package io.fabric8.kubernetes.api.model;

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
public class PodVolumeStatusFluent<A extends io.fabric8.kubernetes.api.model.PodVolumeStatusFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private VolumeHealthStatusBuilder healthStatus;
  private String hostPhase;
  private String name;

  public PodVolumeStatusFluent() {
  }
  
  public PodVolumeStatusFluent(PodVolumeStatus instance) {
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
  
  public VolumeHealthStatus buildHealthStatus() {
    return this.healthStatus != null ? this.healthStatus.build() : null;
  }
  
  protected void copyInstance(PodVolumeStatus instance) {
    instance = instance != null ? instance : new PodVolumeStatus();
    if (instance != null) {
        this.withHealthStatus(instance.getHealthStatus());
        this.withHostPhase(instance.getHostPhase());
        this.withName(instance.getName());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public HealthStatusNested<A> editHealthStatus() {
    return this.withNewHealthStatusLike(Optional.ofNullable(this.buildHealthStatus()).orElse(null));
  }
  
  public HealthStatusNested<A> editOrNewHealthStatus() {
    return this.withNewHealthStatusLike(Optional.ofNullable(this.buildHealthStatus()).orElse(new VolumeHealthStatusBuilder().build()));
  }
  
  public HealthStatusNested<A> editOrNewHealthStatusLike(VolumeHealthStatus item) {
    return this.withNewHealthStatusLike(Optional.ofNullable(this.buildHealthStatus()).orElse(item));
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
    PodVolumeStatusFluent that = (PodVolumeStatusFluent) o;
    if (!(Objects.equals(healthStatus, that.healthStatus))) {
      return false;
    }
    if (!(Objects.equals(hostPhase, that.hostPhase))) {
      return false;
    }
    if (!(Objects.equals(name, that.name))) {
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
  
  public String getHostPhase() {
    return this.hostPhase;
  }
  
  public String getName() {
    return this.name;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasHealthStatus() {
    return this.healthStatus != null;
  }
  
  public boolean hasHostPhase() {
    return this.hostPhase != null;
  }
  
  public boolean hasName() {
    return this.name != null;
  }
  
  public int hashCode() {
    return Objects.hash(healthStatus, hostPhase, name, additionalProperties);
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
    if (!(healthStatus == null)) {
        sb.append("healthStatus:");
        sb.append(healthStatus);
        sb.append(",");
    }
    if (!(hostPhase == null)) {
        sb.append("hostPhase:");
        sb.append(hostPhase);
        sb.append(",");
    }
    if (!(name == null)) {
        sb.append("name:");
        sb.append(name);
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
  
  public A withHealthStatus(VolumeHealthStatus healthStatus) {
    this._visitables.remove("healthStatus");
    if (healthStatus != null) {
        this.healthStatus = new VolumeHealthStatusBuilder(healthStatus);
        this._visitables.get("healthStatus").add(this.healthStatus);
    } else {
        this.healthStatus = null;
        this._visitables.get("healthStatus").remove(this.healthStatus);
    }
    return (A) this;
  }
  
  public A withHostPhase(String hostPhase) {
    this.hostPhase = hostPhase;
    return (A) this;
  }
  
  public A withName(String name) {
    this.name = name;
    return (A) this;
  }
  
  public HealthStatusNested<A> withNewHealthStatus() {
    return new HealthStatusNested(null);
  }
  
  public HealthStatusNested<A> withNewHealthStatusLike(VolumeHealthStatus item) {
    return new HealthStatusNested(item);
  }
  public class HealthStatusNested<N> extends VolumeHealthStatusFluent<HealthStatusNested<N>> implements Nested<N>{
  
    VolumeHealthStatusBuilder builder;
  
    HealthStatusNested(VolumeHealthStatus item) {
      this.builder = new VolumeHealthStatusBuilder(this, item);
    }
  
    public N and() {
      return (N) PodVolumeStatusFluent.this.withHealthStatus(builder.build());
    }
    
    public N endHealthStatus() {
      return and();
    }
    
  }
}