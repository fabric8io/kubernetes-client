package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import java.lang.Boolean;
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
public class ActivePassiveHeadOptionsFluent<A extends io.fabric8.kuberay.api.model.v1.ActivePassiveHeadOptionsFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Boolean enabled;
  private Integer leaseDurationSeconds;
  private Integer renewDeadlineSeconds;
  private Integer retryPeriodSeconds;

  public ActivePassiveHeadOptionsFluent() {
  }
  
  public ActivePassiveHeadOptionsFluent(ActivePassiveHeadOptions instance) {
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
  
  protected void copyInstance(ActivePassiveHeadOptions instance) {
    instance = instance != null ? instance : new ActivePassiveHeadOptions();
    if (instance != null) {
        this.withEnabled(instance.getEnabled());
        this.withLeaseDurationSeconds(instance.getLeaseDurationSeconds());
        this.withRenewDeadlineSeconds(instance.getRenewDeadlineSeconds());
        this.withRetryPeriodSeconds(instance.getRetryPeriodSeconds());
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
    ActivePassiveHeadOptionsFluent that = (ActivePassiveHeadOptionsFluent) o;
    if (!(Objects.equals(enabled, that.enabled))) {
      return false;
    }
    if (!(Objects.equals(leaseDurationSeconds, that.leaseDurationSeconds))) {
      return false;
    }
    if (!(Objects.equals(renewDeadlineSeconds, that.renewDeadlineSeconds))) {
      return false;
    }
    if (!(Objects.equals(retryPeriodSeconds, that.retryPeriodSeconds))) {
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
  
  public Boolean getEnabled() {
    return this.enabled;
  }
  
  public Integer getLeaseDurationSeconds() {
    return this.leaseDurationSeconds;
  }
  
  public Integer getRenewDeadlineSeconds() {
    return this.renewDeadlineSeconds;
  }
  
  public Integer getRetryPeriodSeconds() {
    return this.retryPeriodSeconds;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasEnabled() {
    return this.enabled != null;
  }
  
  public boolean hasLeaseDurationSeconds() {
    return this.leaseDurationSeconds != null;
  }
  
  public boolean hasRenewDeadlineSeconds() {
    return this.renewDeadlineSeconds != null;
  }
  
  public boolean hasRetryPeriodSeconds() {
    return this.retryPeriodSeconds != null;
  }
  
  public int hashCode() {
    return Objects.hash(enabled, leaseDurationSeconds, renewDeadlineSeconds, retryPeriodSeconds, additionalProperties);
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
    if (!(enabled == null)) {
        sb.append("enabled:");
        sb.append(enabled);
        sb.append(",");
    }
    if (!(leaseDurationSeconds == null)) {
        sb.append("leaseDurationSeconds:");
        sb.append(leaseDurationSeconds);
        sb.append(",");
    }
    if (!(renewDeadlineSeconds == null)) {
        sb.append("renewDeadlineSeconds:");
        sb.append(renewDeadlineSeconds);
        sb.append(",");
    }
    if (!(retryPeriodSeconds == null)) {
        sb.append("retryPeriodSeconds:");
        sb.append(retryPeriodSeconds);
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
  
  public A withEnabled() {
    return withEnabled(true);
  }
  
  public A withEnabled(Boolean enabled) {
    this.enabled = enabled;
    return (A) this;
  }
  
  public A withLeaseDurationSeconds(Integer leaseDurationSeconds) {
    this.leaseDurationSeconds = leaseDurationSeconds;
    return (A) this;
  }
  
  public A withRenewDeadlineSeconds(Integer renewDeadlineSeconds) {
    this.renewDeadlineSeconds = renewDeadlineSeconds;
    return (A) this;
  }
  
  public A withRetryPeriodSeconds(Integer retryPeriodSeconds) {
    this.retryPeriodSeconds = retryPeriodSeconds;
    return (A) this;
  }
  
}