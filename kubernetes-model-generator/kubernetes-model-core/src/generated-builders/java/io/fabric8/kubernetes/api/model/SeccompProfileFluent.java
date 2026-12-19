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
public class SeccompProfileFluent<A extends io.fabric8.kubernetes.api.model.SeccompProfileFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String localhostProfile;
  private SecurityProfileOCIBuilder oci;
  private String type;

  public SeccompProfileFluent() {
  }
  
  public SeccompProfileFluent(SeccompProfile instance) {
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
  
  public SecurityProfileOCI buildOci() {
    return this.oci != null ? this.oci.build() : null;
  }
  
  protected void copyInstance(SeccompProfile instance) {
    instance = instance != null ? instance : new SeccompProfile();
    if (instance != null) {
        this.withLocalhostProfile(instance.getLocalhostProfile());
        this.withOci(instance.getOci());
        this.withType(instance.getType());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public OciNested<A> editOci() {
    return this.withNewOciLike(Optional.ofNullable(this.buildOci()).orElse(null));
  }
  
  public OciNested<A> editOrNewOci() {
    return this.withNewOciLike(Optional.ofNullable(this.buildOci()).orElse(new SecurityProfileOCIBuilder().build()));
  }
  
  public OciNested<A> editOrNewOciLike(SecurityProfileOCI item) {
    return this.withNewOciLike(Optional.ofNullable(this.buildOci()).orElse(item));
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
    SeccompProfileFluent that = (SeccompProfileFluent) o;
    if (!(Objects.equals(localhostProfile, that.localhostProfile))) {
      return false;
    }
    if (!(Objects.equals(oci, that.oci))) {
      return false;
    }
    if (!(Objects.equals(type, that.type))) {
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
  
  public String getLocalhostProfile() {
    return this.localhostProfile;
  }
  
  public String getType() {
    return this.type;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasLocalhostProfile() {
    return this.localhostProfile != null;
  }
  
  public boolean hasOci() {
    return this.oci != null;
  }
  
  public boolean hasType() {
    return this.type != null;
  }
  
  public int hashCode() {
    return Objects.hash(localhostProfile, oci, type, additionalProperties);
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
    if (!(localhostProfile == null)) {
        sb.append("localhostProfile:");
        sb.append(localhostProfile);
        sb.append(",");
    }
    if (!(oci == null)) {
        sb.append("oci:");
        sb.append(oci);
        sb.append(",");
    }
    if (!(type == null)) {
        sb.append("type:");
        sb.append(type);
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
  
  public A withLocalhostProfile(String localhostProfile) {
    this.localhostProfile = localhostProfile;
    return (A) this;
  }
  
  public OciNested<A> withNewOci() {
    return new OciNested(null);
  }
  
  public OciNested<A> withNewOciLike(SecurityProfileOCI item) {
    return new OciNested(item);
  }
  
  public A withOci(SecurityProfileOCI oci) {
    this._visitables.remove("oci");
    if (oci != null) {
        this.oci = new SecurityProfileOCIBuilder(oci);
        this._visitables.get("oci").add(this.oci);
    } else {
        this.oci = null;
        this._visitables.get("oci").remove(this.oci);
    }
    return (A) this;
  }
  
  public A withType(String type) {
    this.type = type;
    return (A) this;
  }
  public class OciNested<N> extends SecurityProfileOCIFluent<OciNested<N>> implements Nested<N>{
  
    SecurityProfileOCIBuilder builder;
  
    OciNested(SecurityProfileOCI item) {
      this.builder = new SecurityProfileOCIBuilder(this, item);
    }
  
    public N and() {
      return (N) SeccompProfileFluent.this.withOci(builder.build());
    }
    
    public N endOci() {
      return and();
    }
    
  }
}