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
public class RayServiceStatusFluent<A extends io.fabric8.kuberay.api.model.v1.RayServiceStatusFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Map<String,AppStatus> applicationStatuses;
  private String lastTrafficMigratedTime;
  private String rayClusterName;
  private RayClusterStatusBuilder rayClusterStatus;
  private Integer targetCapacity;
  private Integer trafficRoutedPercent;

  public RayServiceStatusFluent() {
  }
  
  public RayServiceStatusFluent(RayServiceStatus instance) {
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
  
  public A addToApplicationStatuses(Map<String,AppStatus> map) {
    if (this.applicationStatuses == null && map != null) {
      this.applicationStatuses = new LinkedHashMap();
    }
    if (map != null) {
      this.applicationStatuses.putAll(map);
    }
    return (A) this;
  }
  
  public A addToApplicationStatuses(String key,AppStatus value) {
    if (this.applicationStatuses == null && key != null && value != null) {
      this.applicationStatuses = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.applicationStatuses.put(key, value);
    }
    return (A) this;
  }
  
  public RayClusterStatus buildRayClusterStatus() {
    return this.rayClusterStatus != null ? this.rayClusterStatus.build() : null;
  }
  
  protected void copyInstance(RayServiceStatus instance) {
    instance = instance != null ? instance : new RayServiceStatus();
    if (instance != null) {
        this.withApplicationStatuses(instance.getApplicationStatuses());
        this.withLastTrafficMigratedTime(instance.getLastTrafficMigratedTime());
        this.withRayClusterName(instance.getRayClusterName());
        this.withRayClusterStatus(instance.getRayClusterStatus());
        this.withTargetCapacity(instance.getTargetCapacity());
        this.withTrafficRoutedPercent(instance.getTrafficRoutedPercent());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public RayClusterStatusNested<A> editOrNewRayClusterStatus() {
    return this.withNewRayClusterStatusLike(Optional.ofNullable(this.buildRayClusterStatus()).orElse(new RayClusterStatusBuilder().build()));
  }
  
  public RayClusterStatusNested<A> editOrNewRayClusterStatusLike(RayClusterStatus item) {
    return this.withNewRayClusterStatusLike(Optional.ofNullable(this.buildRayClusterStatus()).orElse(item));
  }
  
  public RayClusterStatusNested<A> editRayClusterStatus() {
    return this.withNewRayClusterStatusLike(Optional.ofNullable(this.buildRayClusterStatus()).orElse(null));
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
    RayServiceStatusFluent that = (RayServiceStatusFluent) o;
    if (!(Objects.equals(applicationStatuses, that.applicationStatuses))) {
      return false;
    }
    if (!(Objects.equals(lastTrafficMigratedTime, that.lastTrafficMigratedTime))) {
      return false;
    }
    if (!(Objects.equals(rayClusterName, that.rayClusterName))) {
      return false;
    }
    if (!(Objects.equals(rayClusterStatus, that.rayClusterStatus))) {
      return false;
    }
    if (!(Objects.equals(targetCapacity, that.targetCapacity))) {
      return false;
    }
    if (!(Objects.equals(trafficRoutedPercent, that.trafficRoutedPercent))) {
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
  
  public Map<String,AppStatus> getApplicationStatuses() {
    return this.applicationStatuses;
  }
  
  public String getLastTrafficMigratedTime() {
    return this.lastTrafficMigratedTime;
  }
  
  public String getRayClusterName() {
    return this.rayClusterName;
  }
  
  public Integer getTargetCapacity() {
    return this.targetCapacity;
  }
  
  public Integer getTrafficRoutedPercent() {
    return this.trafficRoutedPercent;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasApplicationStatuses() {
    return this.applicationStatuses != null;
  }
  
  public boolean hasLastTrafficMigratedTime() {
    return this.lastTrafficMigratedTime != null;
  }
  
  public boolean hasRayClusterName() {
    return this.rayClusterName != null;
  }
  
  public boolean hasRayClusterStatus() {
    return this.rayClusterStatus != null;
  }
  
  public boolean hasTargetCapacity() {
    return this.targetCapacity != null;
  }
  
  public boolean hasTrafficRoutedPercent() {
    return this.trafficRoutedPercent != null;
  }
  
  public int hashCode() {
    return Objects.hash(applicationStatuses, lastTrafficMigratedTime, rayClusterName, rayClusterStatus, targetCapacity, trafficRoutedPercent, additionalProperties);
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
  
  public A removeFromApplicationStatuses(String key) {
    if (this.applicationStatuses == null) {
      return (A) this;
    }
    if (key != null && this.applicationStatuses != null) {
      this.applicationStatuses.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromApplicationStatuses(Map<String,AppStatus> map) {
    if (this.applicationStatuses == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.applicationStatuses != null) {
          this.applicationStatuses.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(applicationStatuses == null) && !(applicationStatuses.isEmpty())) {
        sb.append("applicationStatuses:");
        sb.append(applicationStatuses);
        sb.append(",");
    }
    if (!(lastTrafficMigratedTime == null)) {
        sb.append("lastTrafficMigratedTime:");
        sb.append(lastTrafficMigratedTime);
        sb.append(",");
    }
    if (!(rayClusterName == null)) {
        sb.append("rayClusterName:");
        sb.append(rayClusterName);
        sb.append(",");
    }
    if (!(rayClusterStatus == null)) {
        sb.append("rayClusterStatus:");
        sb.append(rayClusterStatus);
        sb.append(",");
    }
    if (!(targetCapacity == null)) {
        sb.append("targetCapacity:");
        sb.append(targetCapacity);
        sb.append(",");
    }
    if (!(trafficRoutedPercent == null)) {
        sb.append("trafficRoutedPercent:");
        sb.append(trafficRoutedPercent);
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
  
  public <K,V>A withApplicationStatuses(Map<String,AppStatus> applicationStatuses) {
    if (applicationStatuses == null) {
      this.applicationStatuses = null;
    } else {
      this.applicationStatuses = new LinkedHashMap(applicationStatuses);
    }
    return (A) this;
  }
  
  public A withLastTrafficMigratedTime(String lastTrafficMigratedTime) {
    this.lastTrafficMigratedTime = lastTrafficMigratedTime;
    return (A) this;
  }
  
  public RayClusterStatusNested<A> withNewRayClusterStatus() {
    return new RayClusterStatusNested(null);
  }
  
  public RayClusterStatusNested<A> withNewRayClusterStatusLike(RayClusterStatus item) {
    return new RayClusterStatusNested(item);
  }
  
  public A withRayClusterName(String rayClusterName) {
    this.rayClusterName = rayClusterName;
    return (A) this;
  }
  
  public A withRayClusterStatus(RayClusterStatus rayClusterStatus) {
    this._visitables.remove("rayClusterStatus");
    if (rayClusterStatus != null) {
        this.rayClusterStatus = new RayClusterStatusBuilder(rayClusterStatus);
        this._visitables.get("rayClusterStatus").add(this.rayClusterStatus);
    } else {
        this.rayClusterStatus = null;
        this._visitables.get("rayClusterStatus").remove(this.rayClusterStatus);
    }
    return (A) this;
  }
  
  public A withTargetCapacity(Integer targetCapacity) {
    this.targetCapacity = targetCapacity;
    return (A) this;
  }
  
  public A withTrafficRoutedPercent(Integer trafficRoutedPercent) {
    this.trafficRoutedPercent = trafficRoutedPercent;
    return (A) this;
  }
  public class RayClusterStatusNested<N> extends RayClusterStatusFluent<RayClusterStatusNested<N>> implements Nested<N>{
  
    RayClusterStatusBuilder builder;
  
    RayClusterStatusNested(RayClusterStatus item) {
      this.builder = new RayClusterStatusBuilder(this, item);
    }
  
    public N and() {
      return (N) RayServiceStatusFluent.this.withRayClusterStatus(builder.build());
    }
    
    public N endRayClusterStatus() {
      return and();
    }
    
  }
}