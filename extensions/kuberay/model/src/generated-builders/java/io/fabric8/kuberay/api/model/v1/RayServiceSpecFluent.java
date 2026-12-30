package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.Service;
import java.lang.Boolean;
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
public class RayServiceSpecFluent<A extends io.fabric8.kuberay.api.model.v1.RayServiceSpecFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private Integer deploymentUnhealthySecondThreshold;
  private Boolean excludeHeadPodFromServeSvc;
  private String managedBy;
  private RayClusterSpecBuilder rayClusterConfig;
  private Integer rayClusterDeletionDelaySeconds;
  private String serveConfigV2;
  private Service serveService;
  private Integer serviceUnhealthySecondThreshold;
  private Boolean suspend;
  private RayServiceUpgradeStrategyBuilder upgradeStrategy;

  public RayServiceSpecFluent() {
  }
  
  public RayServiceSpecFluent(RayServiceSpec instance) {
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
  
  public RayClusterSpec buildRayClusterConfig() {
    return this.rayClusterConfig != null ? this.rayClusterConfig.build() : null;
  }
  
  public RayServiceUpgradeStrategy buildUpgradeStrategy() {
    return this.upgradeStrategy != null ? this.upgradeStrategy.build() : null;
  }
  
  protected void copyInstance(RayServiceSpec instance) {
    instance = instance != null ? instance : new RayServiceSpec();
    if (instance != null) {
        this.withDeploymentUnhealthySecondThreshold(instance.getDeploymentUnhealthySecondThreshold());
        this.withExcludeHeadPodFromServeSvc(instance.getExcludeHeadPodFromServeSvc());
        this.withManagedBy(instance.getManagedBy());
        this.withRayClusterConfig(instance.getRayClusterConfig());
        this.withRayClusterDeletionDelaySeconds(instance.getRayClusterDeletionDelaySeconds());
        this.withServeConfigV2(instance.getServeConfigV2());
        this.withServeService(instance.getServeService());
        this.withServiceUnhealthySecondThreshold(instance.getServiceUnhealthySecondThreshold());
        this.withSuspend(instance.getSuspend());
        this.withUpgradeStrategy(instance.getUpgradeStrategy());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public RayClusterConfigNested<A> editOrNewRayClusterConfig() {
    return this.withNewRayClusterConfigLike(Optional.ofNullable(this.buildRayClusterConfig()).orElse(new RayClusterSpecBuilder().build()));
  }
  
  public RayClusterConfigNested<A> editOrNewRayClusterConfigLike(RayClusterSpec item) {
    return this.withNewRayClusterConfigLike(Optional.ofNullable(this.buildRayClusterConfig()).orElse(item));
  }
  
  public UpgradeStrategyNested<A> editOrNewUpgradeStrategy() {
    return this.withNewUpgradeStrategyLike(Optional.ofNullable(this.buildUpgradeStrategy()).orElse(new RayServiceUpgradeStrategyBuilder().build()));
  }
  
  public UpgradeStrategyNested<A> editOrNewUpgradeStrategyLike(RayServiceUpgradeStrategy item) {
    return this.withNewUpgradeStrategyLike(Optional.ofNullable(this.buildUpgradeStrategy()).orElse(item));
  }
  
  public RayClusterConfigNested<A> editRayClusterConfig() {
    return this.withNewRayClusterConfigLike(Optional.ofNullable(this.buildRayClusterConfig()).orElse(null));
  }
  
  public UpgradeStrategyNested<A> editUpgradeStrategy() {
    return this.withNewUpgradeStrategyLike(Optional.ofNullable(this.buildUpgradeStrategy()).orElse(null));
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
    RayServiceSpecFluent that = (RayServiceSpecFluent) o;
    if (!(Objects.equals(deploymentUnhealthySecondThreshold, that.deploymentUnhealthySecondThreshold))) {
      return false;
    }
    if (!(Objects.equals(excludeHeadPodFromServeSvc, that.excludeHeadPodFromServeSvc))) {
      return false;
    }
    if (!(Objects.equals(managedBy, that.managedBy))) {
      return false;
    }
    if (!(Objects.equals(rayClusterConfig, that.rayClusterConfig))) {
      return false;
    }
    if (!(Objects.equals(rayClusterDeletionDelaySeconds, that.rayClusterDeletionDelaySeconds))) {
      return false;
    }
    if (!(Objects.equals(serveConfigV2, that.serveConfigV2))) {
      return false;
    }
    if (!(Objects.equals(serveService, that.serveService))) {
      return false;
    }
    if (!(Objects.equals(serviceUnhealthySecondThreshold, that.serviceUnhealthySecondThreshold))) {
      return false;
    }
    if (!(Objects.equals(suspend, that.suspend))) {
      return false;
    }
    if (!(Objects.equals(upgradeStrategy, that.upgradeStrategy))) {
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
  
  public Integer getDeploymentUnhealthySecondThreshold() {
    return this.deploymentUnhealthySecondThreshold;
  }
  
  public Boolean getExcludeHeadPodFromServeSvc() {
    return this.excludeHeadPodFromServeSvc;
  }
  
  public String getManagedBy() {
    return this.managedBy;
  }
  
  public Integer getRayClusterDeletionDelaySeconds() {
    return this.rayClusterDeletionDelaySeconds;
  }
  
  public String getServeConfigV2() {
    return this.serveConfigV2;
  }
  
  public Service getServeService() {
    return this.serveService;
  }
  
  public Integer getServiceUnhealthySecondThreshold() {
    return this.serviceUnhealthySecondThreshold;
  }
  
  public Boolean getSuspend() {
    return this.suspend;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasDeploymentUnhealthySecondThreshold() {
    return this.deploymentUnhealthySecondThreshold != null;
  }
  
  public boolean hasExcludeHeadPodFromServeSvc() {
    return this.excludeHeadPodFromServeSvc != null;
  }
  
  public boolean hasManagedBy() {
    return this.managedBy != null;
  }
  
  public boolean hasRayClusterConfig() {
    return this.rayClusterConfig != null;
  }
  
  public boolean hasRayClusterDeletionDelaySeconds() {
    return this.rayClusterDeletionDelaySeconds != null;
  }
  
  public boolean hasServeConfigV2() {
    return this.serveConfigV2 != null;
  }
  
  public boolean hasServeService() {
    return this.serveService != null;
  }
  
  public boolean hasServiceUnhealthySecondThreshold() {
    return this.serviceUnhealthySecondThreshold != null;
  }
  
  public boolean hasSuspend() {
    return this.suspend != null;
  }
  
  public boolean hasUpgradeStrategy() {
    return this.upgradeStrategy != null;
  }
  
  public int hashCode() {
    return Objects.hash(deploymentUnhealthySecondThreshold, excludeHeadPodFromServeSvc, managedBy, rayClusterConfig, rayClusterDeletionDelaySeconds, serveConfigV2, serveService, serviceUnhealthySecondThreshold, suspend, upgradeStrategy, additionalProperties);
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
    if (!(deploymentUnhealthySecondThreshold == null)) {
        sb.append("deploymentUnhealthySecondThreshold:");
        sb.append(deploymentUnhealthySecondThreshold);
        sb.append(",");
    }
    if (!(excludeHeadPodFromServeSvc == null)) {
        sb.append("excludeHeadPodFromServeSvc:");
        sb.append(excludeHeadPodFromServeSvc);
        sb.append(",");
    }
    if (!(managedBy == null)) {
        sb.append("managedBy:");
        sb.append(managedBy);
        sb.append(",");
    }
    if (!(rayClusterConfig == null)) {
        sb.append("rayClusterConfig:");
        sb.append(rayClusterConfig);
        sb.append(",");
    }
    if (!(rayClusterDeletionDelaySeconds == null)) {
        sb.append("rayClusterDeletionDelaySeconds:");
        sb.append(rayClusterDeletionDelaySeconds);
        sb.append(",");
    }
    if (!(serveConfigV2 == null)) {
        sb.append("serveConfigV2:");
        sb.append(serveConfigV2);
        sb.append(",");
    }
    if (!(serveService == null)) {
        sb.append("serveService:");
        sb.append(serveService);
        sb.append(",");
    }
    if (!(serviceUnhealthySecondThreshold == null)) {
        sb.append("serviceUnhealthySecondThreshold:");
        sb.append(serviceUnhealthySecondThreshold);
        sb.append(",");
    }
    if (!(suspend == null)) {
        sb.append("suspend:");
        sb.append(suspend);
        sb.append(",");
    }
    if (!(upgradeStrategy == null)) {
        sb.append("upgradeStrategy:");
        sb.append(upgradeStrategy);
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
  
  public A withDeploymentUnhealthySecondThreshold(Integer deploymentUnhealthySecondThreshold) {
    this.deploymentUnhealthySecondThreshold = deploymentUnhealthySecondThreshold;
    return (A) this;
  }
  
  public A withExcludeHeadPodFromServeSvc() {
    return withExcludeHeadPodFromServeSvc(true);
  }
  
  public A withExcludeHeadPodFromServeSvc(Boolean excludeHeadPodFromServeSvc) {
    this.excludeHeadPodFromServeSvc = excludeHeadPodFromServeSvc;
    return (A) this;
  }
  
  public A withManagedBy(String managedBy) {
    this.managedBy = managedBy;
    return (A) this;
  }
  
  public RayClusterConfigNested<A> withNewRayClusterConfig() {
    return new RayClusterConfigNested(null);
  }
  
  public RayClusterConfigNested<A> withNewRayClusterConfigLike(RayClusterSpec item) {
    return new RayClusterConfigNested(item);
  }
  
  public UpgradeStrategyNested<A> withNewUpgradeStrategy() {
    return new UpgradeStrategyNested(null);
  }
  
  public UpgradeStrategyNested<A> withNewUpgradeStrategyLike(RayServiceUpgradeStrategy item) {
    return new UpgradeStrategyNested(item);
  }
  
  public A withRayClusterConfig(RayClusterSpec rayClusterConfig) {
    this._visitables.remove("rayClusterConfig");
    if (rayClusterConfig != null) {
        this.rayClusterConfig = new RayClusterSpecBuilder(rayClusterConfig);
        this._visitables.get("rayClusterConfig").add(this.rayClusterConfig);
    } else {
        this.rayClusterConfig = null;
        this._visitables.get("rayClusterConfig").remove(this.rayClusterConfig);
    }
    return (A) this;
  }
  
  public A withRayClusterDeletionDelaySeconds(Integer rayClusterDeletionDelaySeconds) {
    this.rayClusterDeletionDelaySeconds = rayClusterDeletionDelaySeconds;
    return (A) this;
  }
  
  public A withServeConfigV2(String serveConfigV2) {
    this.serveConfigV2 = serveConfigV2;
    return (A) this;
  }
  
  public A withServeService(Service serveService) {
    this.serveService = serveService;
    return (A) this;
  }
  
  public A withServiceUnhealthySecondThreshold(Integer serviceUnhealthySecondThreshold) {
    this.serviceUnhealthySecondThreshold = serviceUnhealthySecondThreshold;
    return (A) this;
  }
  
  public A withSuspend() {
    return withSuspend(true);
  }
  
  public A withSuspend(Boolean suspend) {
    this.suspend = suspend;
    return (A) this;
  }
  
  public A withUpgradeStrategy(RayServiceUpgradeStrategy upgradeStrategy) {
    this._visitables.remove("upgradeStrategy");
    if (upgradeStrategy != null) {
        this.upgradeStrategy = new RayServiceUpgradeStrategyBuilder(upgradeStrategy);
        this._visitables.get("upgradeStrategy").add(this.upgradeStrategy);
    } else {
        this.upgradeStrategy = null;
        this._visitables.get("upgradeStrategy").remove(this.upgradeStrategy);
    }
    return (A) this;
  }
  public class RayClusterConfigNested<N> extends RayClusterSpecFluent<RayClusterConfigNested<N>> implements Nested<N>{
  
    RayClusterSpecBuilder builder;
  
    RayClusterConfigNested(RayClusterSpec item) {
      this.builder = new RayClusterSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) RayServiceSpecFluent.this.withRayClusterConfig(builder.build());
    }
    
    public N endRayClusterConfig() {
      return and();
    }
    
  }
  public class UpgradeStrategyNested<N> extends RayServiceUpgradeStrategyFluent<UpgradeStrategyNested<N>> implements Nested<N>{
  
    RayServiceUpgradeStrategyBuilder builder;
  
    UpgradeStrategyNested(RayServiceUpgradeStrategy item) {
      this.builder = new RayServiceUpgradeStrategyBuilder(this, item);
    }
  
    public N and() {
      return (N) RayServiceSpecFluent.this.withUpgradeStrategy(builder.build());
    }
    
    public N endUpgradeStrategy() {
      return and();
    }
    
  }
}