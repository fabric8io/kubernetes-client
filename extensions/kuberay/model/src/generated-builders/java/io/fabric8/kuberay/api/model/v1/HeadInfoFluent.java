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
public class HeadInfoFluent<A extends io.fabric8.kuberay.api.model.v1.HeadInfoFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String podIP;
  private String podName;
  private String serviceIP;
  private String serviceName;

  public HeadInfoFluent() {
  }
  
  public HeadInfoFluent(HeadInfo instance) {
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
  
  protected void copyInstance(HeadInfo instance) {
    instance = instance != null ? instance : new HeadInfo();
    if (instance != null) {
        this.withPodIP(instance.getPodIP());
        this.withPodName(instance.getPodName());
        this.withServiceIP(instance.getServiceIP());
        this.withServiceName(instance.getServiceName());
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
    HeadInfoFluent that = (HeadInfoFluent) o;
    if (!(Objects.equals(podIP, that.podIP))) {
      return false;
    }
    if (!(Objects.equals(podName, that.podName))) {
      return false;
    }
    if (!(Objects.equals(serviceIP, that.serviceIP))) {
      return false;
    }
    if (!(Objects.equals(serviceName, that.serviceName))) {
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
  
  public String getPodIP() {
    return this.podIP;
  }
  
  public String getPodName() {
    return this.podName;
  }
  
  public String getServiceIP() {
    return this.serviceIP;
  }
  
  public String getServiceName() {
    return this.serviceName;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasPodIP() {
    return this.podIP != null;
  }
  
  public boolean hasPodName() {
    return this.podName != null;
  }
  
  public boolean hasServiceIP() {
    return this.serviceIP != null;
  }
  
  public boolean hasServiceName() {
    return this.serviceName != null;
  }
  
  public int hashCode() {
    return Objects.hash(podIP, podName, serviceIP, serviceName, additionalProperties);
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
    if (!(podIP == null)) {
        sb.append("podIP:");
        sb.append(podIP);
        sb.append(",");
    }
    if (!(podName == null)) {
        sb.append("podName:");
        sb.append(podName);
        sb.append(",");
    }
    if (!(serviceIP == null)) {
        sb.append("serviceIP:");
        sb.append(serviceIP);
        sb.append(",");
    }
    if (!(serviceName == null)) {
        sb.append("serviceName:");
        sb.append(serviceName);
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
  
  public A withPodIP(String podIP) {
    this.podIP = podIP;
    return (A) this;
  }
  
  public A withPodName(String podName) {
    this.podName = podName;
    return (A) this;
  }
  
  public A withServiceIP(String serviceIP) {
    this.serviceIP = serviceIP;
    return (A) this;
  }
  
  public A withServiceName(String serviceName) {
    this.serviceName = serviceName;
    return (A) this;
  }
  
}