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
public class SecurityProfileOCIFluent<A extends io.fabric8.kubernetes.api.model.SecurityProfileOCIFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private SecurityProfileOCIBaseBuilder baseProfile;
  private String ref;

  public SecurityProfileOCIFluent() {
  }
  
  public SecurityProfileOCIFluent(SecurityProfileOCI instance) {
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
  
  public SecurityProfileOCIBase buildBaseProfile() {
    return this.baseProfile != null ? this.baseProfile.build() : null;
  }
  
  protected void copyInstance(SecurityProfileOCI instance) {
    instance = instance != null ? instance : new SecurityProfileOCI();
    if (instance != null) {
        this.withBaseProfile(instance.getBaseProfile());
        this.withRef(instance.getRef());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public BaseProfileNested<A> editBaseProfile() {
    return this.withNewBaseProfileLike(Optional.ofNullable(this.buildBaseProfile()).orElse(null));
  }
  
  public BaseProfileNested<A> editOrNewBaseProfile() {
    return this.withNewBaseProfileLike(Optional.ofNullable(this.buildBaseProfile()).orElse(new SecurityProfileOCIBaseBuilder().build()));
  }
  
  public BaseProfileNested<A> editOrNewBaseProfileLike(SecurityProfileOCIBase item) {
    return this.withNewBaseProfileLike(Optional.ofNullable(this.buildBaseProfile()).orElse(item));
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
    SecurityProfileOCIFluent that = (SecurityProfileOCIFluent) o;
    if (!(Objects.equals(baseProfile, that.baseProfile))) {
      return false;
    }
    if (!(Objects.equals(ref, that.ref))) {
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
  
  public String getRef() {
    return this.ref;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasBaseProfile() {
    return this.baseProfile != null;
  }
  
  public boolean hasRef() {
    return this.ref != null;
  }
  
  public int hashCode() {
    return Objects.hash(baseProfile, ref, additionalProperties);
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
    if (!(baseProfile == null)) {
        sb.append("baseProfile:");
        sb.append(baseProfile);
        sb.append(",");
    }
    if (!(ref == null)) {
        sb.append("ref:");
        sb.append(ref);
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
  
  public A withBaseProfile(SecurityProfileOCIBase baseProfile) {
    this._visitables.remove("baseProfile");
    if (baseProfile != null) {
        this.baseProfile = new SecurityProfileOCIBaseBuilder(baseProfile);
        this._visitables.get("baseProfile").add(this.baseProfile);
    } else {
        this.baseProfile = null;
        this._visitables.get("baseProfile").remove(this.baseProfile);
    }
    return (A) this;
  }
  
  public BaseProfileNested<A> withNewBaseProfile() {
    return new BaseProfileNested(null);
  }
  
  public A withNewBaseProfile(String localhostProfile,String type) {
    return (A) this.withBaseProfile(new SecurityProfileOCIBase(localhostProfile, type));
  }
  
  public BaseProfileNested<A> withNewBaseProfileLike(SecurityProfileOCIBase item) {
    return new BaseProfileNested(item);
  }
  
  public A withRef(String ref) {
    this.ref = ref;
    return (A) this;
  }
  public class BaseProfileNested<N> extends SecurityProfileOCIBaseFluent<BaseProfileNested<N>> implements Nested<N>{
  
    SecurityProfileOCIBaseBuilder builder;
  
    BaseProfileNested(SecurityProfileOCIBase item) {
      this.builder = new SecurityProfileOCIBaseBuilder(this, item);
    }
  
    public N and() {
      return (N) SecurityProfileOCIFluent.this.withBaseProfile(builder.build());
    }
    
    public N endBaseProfile() {
      return and();
    }
    
  }
}