package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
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
public class AuthorizationOptionsFluent<A extends io.fabric8.kubernetes.api.model.authorization.v1.AuthorizationOptionsFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private List<String> handledDecisionTypes = new ArrayList<String>();

  public AuthorizationOptionsFluent() {
  }
  
  public AuthorizationOptionsFluent(AuthorizationOptions instance) {
    this.copyInstance(instance);
  }

  public A addAllToHandledDecisionTypes(Collection<String> items) {
    if (this.handledDecisionTypes == null) {
      this.handledDecisionTypes = new ArrayList();
    }
    for (String item : items) {
      this.handledDecisionTypes.add(item);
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
  
  public A addToHandledDecisionTypes(String... items) {
    if (this.handledDecisionTypes == null) {
      this.handledDecisionTypes = new ArrayList();
    }
    for (String item : items) {
      this.handledDecisionTypes.add(item);
    }
    return (A) this;
  }
  
  public A addToHandledDecisionTypes(int index,String item) {
    if (this.handledDecisionTypes == null) {
      this.handledDecisionTypes = new ArrayList();
    }
    this.handledDecisionTypes.add(index, item);
    return (A) this;
  }
  
  protected void copyInstance(AuthorizationOptions instance) {
    instance = instance != null ? instance : new AuthorizationOptions();
    if (instance != null) {
        this.withHandledDecisionTypes(instance.getHandledDecisionTypes());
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
    AuthorizationOptionsFluent that = (AuthorizationOptionsFluent) o;
    if (!(Objects.equals(handledDecisionTypes, that.handledDecisionTypes))) {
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
  
  public String getFirstHandledDecisionType() {
    return this.handledDecisionTypes.get(0);
  }
  
  public String getHandledDecisionType(int index) {
    return this.handledDecisionTypes.get(index);
  }
  
  public List<String> getHandledDecisionTypes() {
    return this.handledDecisionTypes;
  }
  
  public String getLastHandledDecisionType() {
    return this.handledDecisionTypes.get(handledDecisionTypes.size() - 1);
  }
  
  public String getMatchingHandledDecisionType(Predicate<String> predicate) {
      for (String item : handledDecisionTypes) {
        if (predicate.test(item)) {
          return item;
        }
      }
      return null;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasHandledDecisionTypes() {
    return this.handledDecisionTypes != null && !(this.handledDecisionTypes.isEmpty());
  }
  
  public boolean hasMatchingHandledDecisionType(Predicate<String> predicate) {
      for (String item : handledDecisionTypes) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public int hashCode() {
    return Objects.hash(handledDecisionTypes, additionalProperties);
  }
  
  public A removeAllFromHandledDecisionTypes(Collection<String> items) {
    if (this.handledDecisionTypes == null) {
      return (A) this;
    }
    for (String item : items) {
      this.handledDecisionTypes.remove(item);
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
  
  public A removeFromHandledDecisionTypes(String... items) {
    if (this.handledDecisionTypes == null) {
      return (A) this;
    }
    for (String item : items) {
      this.handledDecisionTypes.remove(item);
    }
    return (A) this;
  }
  
  public A setToHandledDecisionTypes(int index,String item) {
    if (this.handledDecisionTypes == null) {
      this.handledDecisionTypes = new ArrayList();
    }
    this.handledDecisionTypes.set(index, item);
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(handledDecisionTypes == null) && !(handledDecisionTypes.isEmpty())) {
        sb.append("handledDecisionTypes:");
        sb.append(handledDecisionTypes);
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
  
  public A withHandledDecisionTypes(List<String> handledDecisionTypes) {
    if (handledDecisionTypes != null) {
        this.handledDecisionTypes = new ArrayList();
        for (String item : handledDecisionTypes) {
          this.addToHandledDecisionTypes(item);
        }
    } else {
      this.handledDecisionTypes = null;
    }
    return (A) this;
  }
  
  public A withHandledDecisionTypes(String... handledDecisionTypes) {
    if (this.handledDecisionTypes != null) {
        this.handledDecisionTypes.clear();
        _visitables.remove("handledDecisionTypes");
    }
    if (handledDecisionTypes != null) {
      for (String item : handledDecisionTypes) {
        this.addToHandledDecisionTypes(item);
      }
    }
    return (A) this;
  }
  
}