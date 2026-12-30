package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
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
public class AppStatusFluent<A extends io.fabric8.kuberay.api.model.v1.AppStatusFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String message;
  private Map<String,ServeDeploymentStatus> serveDeploymentStatuses;
  private String status;

  public AppStatusFluent() {
  }
  
  public AppStatusFluent(AppStatus instance) {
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
  
  public A addToServeDeploymentStatuses(Map<String,ServeDeploymentStatus> map) {
    if (this.serveDeploymentStatuses == null && map != null) {
      this.serveDeploymentStatuses = new LinkedHashMap();
    }
    if (map != null) {
      this.serveDeploymentStatuses.putAll(map);
    }
    return (A) this;
  }
  
  public A addToServeDeploymentStatuses(String key,ServeDeploymentStatus value) {
    if (this.serveDeploymentStatuses == null && key != null && value != null) {
      this.serveDeploymentStatuses = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.serveDeploymentStatuses.put(key, value);
    }
    return (A) this;
  }
  
  protected void copyInstance(AppStatus instance) {
    instance = instance != null ? instance : new AppStatus();
    if (instance != null) {
        this.withMessage(instance.getMessage());
        this.withServeDeploymentStatuses(instance.getServeDeploymentStatuses());
        this.withStatus(instance.getStatus());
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
    AppStatusFluent that = (AppStatusFluent) o;
    if (!(Objects.equals(message, that.message))) {
      return false;
    }
    if (!(Objects.equals(serveDeploymentStatuses, that.serveDeploymentStatuses))) {
      return false;
    }
    if (!(Objects.equals(status, that.status))) {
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
  
  public String getMessage() {
    return this.message;
  }
  
  public Map<String,ServeDeploymentStatus> getServeDeploymentStatuses() {
    return this.serveDeploymentStatuses;
  }
  
  public String getStatus() {
    return this.status;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasMessage() {
    return this.message != null;
  }
  
  public boolean hasServeDeploymentStatuses() {
    return this.serveDeploymentStatuses != null;
  }
  
  public boolean hasStatus() {
    return this.status != null;
  }
  
  public int hashCode() {
    return Objects.hash(message, serveDeploymentStatuses, status, additionalProperties);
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
  
  public A removeFromServeDeploymentStatuses(String key) {
    if (this.serveDeploymentStatuses == null) {
      return (A) this;
    }
    if (key != null && this.serveDeploymentStatuses != null) {
      this.serveDeploymentStatuses.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromServeDeploymentStatuses(Map<String,ServeDeploymentStatus> map) {
    if (this.serveDeploymentStatuses == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.serveDeploymentStatuses != null) {
          this.serveDeploymentStatuses.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(message == null)) {
        sb.append("message:");
        sb.append(message);
        sb.append(",");
    }
    if (!(serveDeploymentStatuses == null) && !(serveDeploymentStatuses.isEmpty())) {
        sb.append("serveDeploymentStatuses:");
        sb.append(serveDeploymentStatuses);
        sb.append(",");
    }
    if (!(status == null)) {
        sb.append("status:");
        sb.append(status);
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
  
  public A withMessage(String message) {
    this.message = message;
    return (A) this;
  }
  
  public <K,V>A withServeDeploymentStatuses(Map<String,ServeDeploymentStatus> serveDeploymentStatuses) {
    if (serveDeploymentStatuses == null) {
      this.serveDeploymentStatuses = null;
    } else {
      this.serveDeploymentStatuses = new LinkedHashMap(serveDeploymentStatuses);
    }
    return (A) this;
  }
  
  public A withStatus(String status) {
    this.status = status;
    return (A) this;
  }
  
}