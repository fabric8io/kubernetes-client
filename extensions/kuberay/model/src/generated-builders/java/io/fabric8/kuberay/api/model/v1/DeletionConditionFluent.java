package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import java.lang.Integer;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class DeletionConditionFluent<A extends io.fabric8.kuberay.api.model.v1.DeletionConditionFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String jobDeploymentStatus;
  private String jobStatus;
  private Integer ttlSeconds;

  public DeletionConditionFluent() {
  }
  
  public DeletionConditionFluent(DeletionCondition instance) {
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
  
  protected void copyInstance(DeletionCondition instance) {
    instance = instance != null ? instance : new DeletionCondition();
    if (instance != null) {
        this.withJobDeploymentStatus(instance.getJobDeploymentStatus());
        this.withJobStatus(instance.getJobStatus());
        this.withTtlSeconds(instance.getTtlSeconds());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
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
    DeletionConditionFluent that = (DeletionConditionFluent) o;
    if (!(Objects.equals(jobDeploymentStatus, that.jobDeploymentStatus))) {
      return false;
    }
    if (!(Objects.equals(jobStatus, that.jobStatus))) {
      return false;
    }
    if (!(Objects.equals(ttlSeconds, that.ttlSeconds))) {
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
  
  public String getJobDeploymentStatus() {
    return this.jobDeploymentStatus;
  }
  
  public String getJobStatus() {
    return this.jobStatus;
  }
  
  public Integer getTtlSeconds() {
    return this.ttlSeconds;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasJobDeploymentStatus() {
    return this.jobDeploymentStatus != null;
  }
  
  public boolean hasJobStatus() {
    return this.jobStatus != null;
  }
  
  public boolean hasTtlSeconds() {
    return this.ttlSeconds != null;
  }
  
  public int hashCode() {
    return Objects.hash(jobDeploymentStatus, jobStatus, ttlSeconds, additionalProperties);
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
    if (!(jobDeploymentStatus == null)) {
        sb.append("jobDeploymentStatus:");
        sb.append(jobDeploymentStatus);
        sb.append(",");
    }
    if (!(jobStatus == null)) {
        sb.append("jobStatus:");
        sb.append(jobStatus);
        sb.append(",");
    }
    if (!(ttlSeconds == null)) {
        sb.append("ttlSeconds:");
        sb.append(ttlSeconds);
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
  
  public A withJobDeploymentStatus(String jobDeploymentStatus) {
    this.jobDeploymentStatus = jobDeploymentStatus;
    return (A) this;
  }
  
  public A withJobStatus(String jobStatus) {
    this.jobStatus = jobStatus;
    return (A) this;
  }
  
  public A withTtlSeconds(Integer ttlSeconds) {
    this.ttlSeconds = ttlSeconds;
    return (A) this;
  }
  
}