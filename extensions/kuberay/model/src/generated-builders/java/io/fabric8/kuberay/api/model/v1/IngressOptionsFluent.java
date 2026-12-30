package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.model.networking.v1.IngressTLS;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class IngressOptionsFluent<A extends io.fabric8.kuberay.api.model.v1.IngressOptionsFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String host;
  private String path;
  private String pathType;
  private List<IngressTLS> tls = new ArrayList<IngressTLS>();

  public IngressOptionsFluent() {
  }
  
  public IngressOptionsFluent(IngressOptions instance) {
    this.copyInstance(instance);
  }

  public A addAllToTls(Collection<IngressTLS> items) {
    if (this.tls == null) {
      this.tls = new ArrayList();
    }
    for (IngressTLS item : items) {
      this.tls.add(item);
    }
    return (A) this;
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
  
  public A addToTls(IngressTLS... items) {
    if (this.tls == null) {
      this.tls = new ArrayList();
    }
    for (IngressTLS item : items) {
      this.tls.add(item);
    }
    return (A) this;
  }
  
  public A addToTls(int index,IngressTLS item) {
    if (this.tls == null) {
      this.tls = new ArrayList();
    }
    this.tls.add(index, item);
    return (A) this;
  }
  
  protected void copyInstance(IngressOptions instance) {
    instance = instance != null ? instance : new IngressOptions();
    if (instance != null) {
        this.withHost(instance.getHost());
        this.withPath(instance.getPath());
        this.withPathType(instance.getPathType());
        this.withTls(instance.getTls());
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
    IngressOptionsFluent that = (IngressOptionsFluent) o;
    if (!(Objects.equals(host, that.host))) {
      return false;
    }
    if (!(Objects.equals(path, that.path))) {
      return false;
    }
    if (!(Objects.equals(pathType, that.pathType))) {
      return false;
    }
    if (!(Objects.equals(tls, that.tls))) {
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
  
  public IngressTLS getFirstTl() {
    return this.tls.get(0);
  }
  
  public String getHost() {
    return this.host;
  }
  
  public IngressTLS getLastTl() {
    return this.tls.get(tls.size() - 1);
  }
  
  public IngressTLS getMatchingTl(Predicate<IngressTLS> predicate) {
      for (IngressTLS item : tls) {
        if (predicate.test(item)) {
          return item;
        }
      }
      return null;
  }
  
  public String getPath() {
    return this.path;
  }
  
  public String getPathType() {
    return this.pathType;
  }
  
  public IngressTLS getTl(int index) {
    return this.tls.get(index);
  }
  
  public List<IngressTLS> getTls() {
    return this.tls;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasHost() {
    return this.host != null;
  }
  
  public boolean hasMatchingTl(Predicate<IngressTLS> predicate) {
      for (IngressTLS item : tls) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasPath() {
    return this.path != null;
  }
  
  public boolean hasPathType() {
    return this.pathType != null;
  }
  
  public boolean hasTls() {
    return this.tls != null && !(this.tls.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(host, path, pathType, tls, additionalProperties);
  }
  
  public A removeAllFromTls(Collection<IngressTLS> items) {
    if (this.tls == null) {
      return (A) this;
    }
    for (IngressTLS item : items) {
      this.tls.remove(item);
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
  
  public A removeFromTls(IngressTLS... items) {
    if (this.tls == null) {
      return (A) this;
    }
    for (IngressTLS item : items) {
      this.tls.remove(item);
    }
    return (A) this;
  }
  
  public A setToTls(int index,IngressTLS item) {
    if (this.tls == null) {
      this.tls = new ArrayList();
    }
    this.tls.set(index, item);
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(host == null)) {
        sb.append("host:");
        sb.append(host);
        sb.append(",");
    }
    if (!(path == null)) {
        sb.append("path:");
        sb.append(path);
        sb.append(",");
    }
    if (!(pathType == null)) {
        sb.append("pathType:");
        sb.append(pathType);
        sb.append(",");
    }
    if (!(tls == null) && !(tls.isEmpty())) {
        sb.append("tls:");
        sb.append(tls);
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
  
  public A withHost(String host) {
    this.host = host;
    return (A) this;
  }
  
  public A withPath(String path) {
    this.path = path;
    return (A) this;
  }
  
  public A withPathType(String pathType) {
    this.pathType = pathType;
    return (A) this;
  }
  
  public A withTls(List<IngressTLS> tls) {
    if (tls != null) {
        this.tls = new ArrayList();
        for (IngressTLS item : tls) {
          this.addToTls(item);
        }
    } else {
      this.tls = null;
    }
    return (A) this;
  }
  
  public A withTls(IngressTLS... tls) {
    if (this.tls != null) {
        this.tls.clear();
        _visitables.remove("tls");
    }
    if (tls != null) {
      for (IngressTLS item : tls) {
        this.addToTls(item);
      }
    }
    return (A) this;
  }
  
}