package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.PodTemplateSpec;
import io.fabric8.kubernetes.api.model.PodTemplateSpecBuilder;
import io.fabric8.kubernetes.api.model.PodTemplateSpecFluent;
import io.fabric8.kubernetes.api.model.Service;
import java.lang.Boolean;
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
public class HeadGroupSpecFluent<A extends io.fabric8.kuberay.api.model.v1.HeadGroupSpecFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Boolean enableIngress;
  private Service headService;
  private IngressOptionsBuilder ingressOptions;
  private Map<String,String> labels;
  private Map<String,String> rayStartParams;
  private Map<String,String> resources;
  private String serviceType;
  private PodTemplateSpecBuilder template;

  public HeadGroupSpecFluent() {
  }
  
  public HeadGroupSpecFluent(HeadGroupSpec instance) {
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
  
  public A addToLabels(Map<String,String> map) {
    if (this.labels == null && map != null) {
      this.labels = new LinkedHashMap();
    }
    if (map != null) {
      this.labels.putAll(map);
    }
    return (A) this;
  }
  
  public A addToLabels(String key,String value) {
    if (this.labels == null && key != null && value != null) {
      this.labels = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.labels.put(key, value);
    }
    return (A) this;
  }
  
  public A addToRayStartParams(Map<String,String> map) {
    if (this.rayStartParams == null && map != null) {
      this.rayStartParams = new LinkedHashMap();
    }
    if (map != null) {
      this.rayStartParams.putAll(map);
    }
    return (A) this;
  }
  
  public A addToRayStartParams(String key,String value) {
    if (this.rayStartParams == null && key != null && value != null) {
      this.rayStartParams = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.rayStartParams.put(key, value);
    }
    return (A) this;
  }
  
  public A addToResources(Map<String,String> map) {
    if (this.resources == null && map != null) {
      this.resources = new LinkedHashMap();
    }
    if (map != null) {
      this.resources.putAll(map);
    }
    return (A) this;
  }
  
  public A addToResources(String key,String value) {
    if (this.resources == null && key != null && value != null) {
      this.resources = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.resources.put(key, value);
    }
    return (A) this;
  }
  
  public IngressOptions buildIngressOptions() {
    return this.ingressOptions != null ? this.ingressOptions.build() : null;
  }
  
  public PodTemplateSpec buildTemplate() {
    return this.template != null ? this.template.build() : null;
  }
  
  protected void copyInstance(HeadGroupSpec instance) {
    instance = instance != null ? instance : new HeadGroupSpec();
    if (instance != null) {
        this.withEnableIngress(instance.getEnableIngress());
        this.withHeadService(instance.getHeadService());
        this.withIngressOptions(instance.getIngressOptions());
        this.withLabels(instance.getLabels());
        this.withRayStartParams(instance.getRayStartParams());
        this.withResources(instance.getResources());
        this.withServiceType(instance.getServiceType());
        this.withTemplate(instance.getTemplate());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public IngressOptionsNested<A> editIngressOptions() {
    return this.withNewIngressOptionsLike(Optional.ofNullable(this.buildIngressOptions()).orElse(null));
  }
  
  public IngressOptionsNested<A> editOrNewIngressOptions() {
    return this.withNewIngressOptionsLike(Optional.ofNullable(this.buildIngressOptions()).orElse(new IngressOptionsBuilder().build()));
  }
  
  public IngressOptionsNested<A> editOrNewIngressOptionsLike(IngressOptions item) {
    return this.withNewIngressOptionsLike(Optional.ofNullable(this.buildIngressOptions()).orElse(item));
  }
  
  public TemplateNested<A> editOrNewTemplate() {
    return this.withNewTemplateLike(Optional.ofNullable(this.buildTemplate()).orElse(new PodTemplateSpecBuilder().build()));
  }
  
  public TemplateNested<A> editOrNewTemplateLike(PodTemplateSpec item) {
    return this.withNewTemplateLike(Optional.ofNullable(this.buildTemplate()).orElse(item));
  }
  
  public TemplateNested<A> editTemplate() {
    return this.withNewTemplateLike(Optional.ofNullable(this.buildTemplate()).orElse(null));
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
    HeadGroupSpecFluent that = (HeadGroupSpecFluent) o;
    if (!(Objects.equals(enableIngress, that.enableIngress))) {
      return false;
    }
    if (!(Objects.equals(headService, that.headService))) {
      return false;
    }
    if (!(Objects.equals(ingressOptions, that.ingressOptions))) {
      return false;
    }
    if (!(Objects.equals(labels, that.labels))) {
      return false;
    }
    if (!(Objects.equals(rayStartParams, that.rayStartParams))) {
      return false;
    }
    if (!(Objects.equals(resources, that.resources))) {
      return false;
    }
    if (!(Objects.equals(serviceType, that.serviceType))) {
      return false;
    }
    if (!(Objects.equals(template, that.template))) {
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
  
  public Boolean getEnableIngress() {
    return this.enableIngress;
  }
  
  public Service getHeadService() {
    return this.headService;
  }
  
  public Map<String,String> getLabels() {
    return this.labels;
  }
  
  public Map<String,String> getRayStartParams() {
    return this.rayStartParams;
  }
  
  public Map<String,String> getResources() {
    return this.resources;
  }
  
  public String getServiceType() {
    return this.serviceType;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasEnableIngress() {
    return this.enableIngress != null;
  }
  
  public boolean hasHeadService() {
    return this.headService != null;
  }
  
  public boolean hasIngressOptions() {
    return this.ingressOptions != null;
  }
  
  public boolean hasLabels() {
    return this.labels != null;
  }
  
  public boolean hasRayStartParams() {
    return this.rayStartParams != null;
  }
  
  public boolean hasResources() {
    return this.resources != null;
  }
  
  public boolean hasServiceType() {
    return this.serviceType != null;
  }
  
  public boolean hasTemplate() {
    return this.template != null;
  }
  
  public int hashCode() {
    return Objects.hash(enableIngress, headService, ingressOptions, labels, rayStartParams, resources, serviceType, template, additionalProperties);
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
  
  public A removeFromLabels(String key) {
    if (this.labels == null) {
      return (A) this;
    }
    if (key != null && this.labels != null) {
      this.labels.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromLabels(Map<String,String> map) {
    if (this.labels == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.labels != null) {
          this.labels.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromRayStartParams(String key) {
    if (this.rayStartParams == null) {
      return (A) this;
    }
    if (key != null && this.rayStartParams != null) {
      this.rayStartParams.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromRayStartParams(Map<String,String> map) {
    if (this.rayStartParams == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.rayStartParams != null) {
          this.rayStartParams.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromResources(String key) {
    if (this.resources == null) {
      return (A) this;
    }
    if (key != null && this.resources != null) {
      this.resources.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromResources(Map<String,String> map) {
    if (this.resources == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.resources != null) {
          this.resources.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(enableIngress == null)) {
        sb.append("enableIngress:");
        sb.append(enableIngress);
        sb.append(",");
    }
    if (!(headService == null)) {
        sb.append("headService:");
        sb.append(headService);
        sb.append(",");
    }
    if (!(ingressOptions == null)) {
        sb.append("ingressOptions:");
        sb.append(ingressOptions);
        sb.append(",");
    }
    if (!(labels == null) && !(labels.isEmpty())) {
        sb.append("labels:");
        sb.append(labels);
        sb.append(",");
    }
    if (!(rayStartParams == null) && !(rayStartParams.isEmpty())) {
        sb.append("rayStartParams:");
        sb.append(rayStartParams);
        sb.append(",");
    }
    if (!(resources == null) && !(resources.isEmpty())) {
        sb.append("resources:");
        sb.append(resources);
        sb.append(",");
    }
    if (!(serviceType == null)) {
        sb.append("serviceType:");
        sb.append(serviceType);
        sb.append(",");
    }
    if (!(template == null)) {
        sb.append("template:");
        sb.append(template);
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
  
  public A withEnableIngress() {
    return withEnableIngress(true);
  }
  
  public A withEnableIngress(Boolean enableIngress) {
    this.enableIngress = enableIngress;
    return (A) this;
  }
  
  public A withHeadService(Service headService) {
    this.headService = headService;
    return (A) this;
  }
  
  public A withIngressOptions(IngressOptions ingressOptions) {
    this._visitables.remove("ingressOptions");
    if (ingressOptions != null) {
        this.ingressOptions = new IngressOptionsBuilder(ingressOptions);
        this._visitables.get("ingressOptions").add(this.ingressOptions);
    } else {
        this.ingressOptions = null;
        this._visitables.get("ingressOptions").remove(this.ingressOptions);
    }
    return (A) this;
  }
  
  public <K,V>A withLabels(Map<String,String> labels) {
    if (labels == null) {
      this.labels = null;
    } else {
      this.labels = new LinkedHashMap(labels);
    }
    return (A) this;
  }
  
  public IngressOptionsNested<A> withNewIngressOptions() {
    return new IngressOptionsNested(null);
  }
  
  public IngressOptionsNested<A> withNewIngressOptionsLike(IngressOptions item) {
    return new IngressOptionsNested(item);
  }
  
  public TemplateNested<A> withNewTemplate() {
    return new TemplateNested(null);
  }
  
  public TemplateNested<A> withNewTemplateLike(PodTemplateSpec item) {
    return new TemplateNested(item);
  }
  
  public <K,V>A withRayStartParams(Map<String,String> rayStartParams) {
    if (rayStartParams == null) {
      this.rayStartParams = null;
    } else {
      this.rayStartParams = new LinkedHashMap(rayStartParams);
    }
    return (A) this;
  }
  
  public <K,V>A withResources(Map<String,String> resources) {
    if (resources == null) {
      this.resources = null;
    } else {
      this.resources = new LinkedHashMap(resources);
    }
    return (A) this;
  }
  
  public A withServiceType(String serviceType) {
    this.serviceType = serviceType;
    return (A) this;
  }
  
  public A withTemplate(PodTemplateSpec template) {
    this._visitables.remove("template");
    if (template != null) {
        this.template = new PodTemplateSpecBuilder(template);
        this._visitables.get("template").add(this.template);
    } else {
        this.template = null;
        this._visitables.get("template").remove(this.template);
    }
    return (A) this;
  }
  public class IngressOptionsNested<N> extends IngressOptionsFluent<IngressOptionsNested<N>> implements Nested<N>{
  
    IngressOptionsBuilder builder;
  
    IngressOptionsNested(IngressOptions item) {
      this.builder = new IngressOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) HeadGroupSpecFluent.this.withIngressOptions(builder.build());
    }
    
    public N endIngressOptions() {
      return and();
    }
    
  }
  public class TemplateNested<N> extends PodTemplateSpecFluent<TemplateNested<N>> implements Nested<N>{
  
    PodTemplateSpecBuilder builder;
  
    TemplateNested(PodTemplateSpec item) {
      this.builder = new PodTemplateSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) HeadGroupSpecFluent.this.withTemplate(builder.build());
    }
    
    public N endTemplate() {
      return and();
    }
    
  }
}