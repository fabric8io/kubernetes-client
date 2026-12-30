package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import io.fabric8.kubernetes.api.model.PodTemplateSpec;
import io.fabric8.kubernetes.api.model.PodTemplateSpecBuilder;
import io.fabric8.kubernetes.api.model.PodTemplateSpecFluent;
import java.lang.Boolean;
import java.lang.Float;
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
public class RayJobSpecFluent<A extends io.fabric8.kuberay.api.model.v1.RayJobSpecFluent<A>> extends BaseFluent<A>{

  private Integer activeDeadlineSeconds;
  private Map<String,Object> additionalProperties;
  private Integer backoffLimit;
  private Map<String,String> clusterSelector;
  private DeletionStrategyBuilder deletionStrategy;
  private String entrypoint;
  private Float entrypointNumCpus;
  private Float entrypointNumGpus;
  private String entrypointResources;
  private String jobId;
  private String managedBy;
  private Map<String,String> metadata;
  private Integer preRunningDeadlineSeconds;
  private RayClusterSpecBuilder rayClusterSpec;
  private String runtimeEnvYAML;
  private Boolean shutdownAfterJobFinishes;
  private String submissionMode;
  private SubmitterConfigBuilder submitterConfig;
  private PodTemplateSpecBuilder submitterPodTemplate;
  private Boolean suspend;
  private Integer ttlSecondsAfterFinished;

  public RayJobSpecFluent() {
  }
  
  public RayJobSpecFluent(RayJobSpec instance) {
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
  
  public A addToClusterSelector(Map<String,String> map) {
    if (this.clusterSelector == null && map != null) {
      this.clusterSelector = new LinkedHashMap();
    }
    if (map != null) {
      this.clusterSelector.putAll(map);
    }
    return (A) this;
  }
  
  public A addToClusterSelector(String key,String value) {
    if (this.clusterSelector == null && key != null && value != null) {
      this.clusterSelector = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.clusterSelector.put(key, value);
    }
    return (A) this;
  }
  
  public A addToMetadata(Map<String,String> map) {
    if (this.metadata == null && map != null) {
      this.metadata = new LinkedHashMap();
    }
    if (map != null) {
      this.metadata.putAll(map);
    }
    return (A) this;
  }
  
  public A addToMetadata(String key,String value) {
    if (this.metadata == null && key != null && value != null) {
      this.metadata = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.metadata.put(key, value);
    }
    return (A) this;
  }
  
  public DeletionStrategy buildDeletionStrategy() {
    return this.deletionStrategy != null ? this.deletionStrategy.build() : null;
  }
  
  public RayClusterSpec buildRayClusterSpec() {
    return this.rayClusterSpec != null ? this.rayClusterSpec.build() : null;
  }
  
  public SubmitterConfig buildSubmitterConfig() {
    return this.submitterConfig != null ? this.submitterConfig.build() : null;
  }
  
  public PodTemplateSpec buildSubmitterPodTemplate() {
    return this.submitterPodTemplate != null ? this.submitterPodTemplate.build() : null;
  }
  
  protected void copyInstance(RayJobSpec instance) {
    instance = instance != null ? instance : new RayJobSpec();
    if (instance != null) {
        this.withActiveDeadlineSeconds(instance.getActiveDeadlineSeconds());
        this.withBackoffLimit(instance.getBackoffLimit());
        this.withClusterSelector(instance.getClusterSelector());
        this.withDeletionStrategy(instance.getDeletionStrategy());
        this.withEntrypoint(instance.getEntrypoint());
        this.withEntrypointNumCpus(instance.getEntrypointNumCpus());
        this.withEntrypointNumGpus(instance.getEntrypointNumGpus());
        this.withEntrypointResources(instance.getEntrypointResources());
        this.withJobId(instance.getJobId());
        this.withManagedBy(instance.getManagedBy());
        this.withMetadata(instance.getMetadata());
        this.withPreRunningDeadlineSeconds(instance.getPreRunningDeadlineSeconds());
        this.withRayClusterSpec(instance.getRayClusterSpec());
        this.withRuntimeEnvYAML(instance.getRuntimeEnvYAML());
        this.withShutdownAfterJobFinishes(instance.getShutdownAfterJobFinishes());
        this.withSubmissionMode(instance.getSubmissionMode());
        this.withSubmitterConfig(instance.getSubmitterConfig());
        this.withSubmitterPodTemplate(instance.getSubmitterPodTemplate());
        this.withSuspend(instance.getSuspend());
        this.withTtlSecondsAfterFinished(instance.getTtlSecondsAfterFinished());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public DeletionStrategyNested<A> editDeletionStrategy() {
    return this.withNewDeletionStrategyLike(Optional.ofNullable(this.buildDeletionStrategy()).orElse(null));
  }
  
  public DeletionStrategyNested<A> editOrNewDeletionStrategy() {
    return this.withNewDeletionStrategyLike(Optional.ofNullable(this.buildDeletionStrategy()).orElse(new DeletionStrategyBuilder().build()));
  }
  
  public DeletionStrategyNested<A> editOrNewDeletionStrategyLike(DeletionStrategy item) {
    return this.withNewDeletionStrategyLike(Optional.ofNullable(this.buildDeletionStrategy()).orElse(item));
  }
  
  public RayClusterSpecNested<A> editOrNewRayClusterSpec() {
    return this.withNewRayClusterSpecLike(Optional.ofNullable(this.buildRayClusterSpec()).orElse(new RayClusterSpecBuilder().build()));
  }
  
  public RayClusterSpecNested<A> editOrNewRayClusterSpecLike(RayClusterSpec item) {
    return this.withNewRayClusterSpecLike(Optional.ofNullable(this.buildRayClusterSpec()).orElse(item));
  }
  
  public SubmitterConfigNested<A> editOrNewSubmitterConfig() {
    return this.withNewSubmitterConfigLike(Optional.ofNullable(this.buildSubmitterConfig()).orElse(new SubmitterConfigBuilder().build()));
  }
  
  public SubmitterConfigNested<A> editOrNewSubmitterConfigLike(SubmitterConfig item) {
    return this.withNewSubmitterConfigLike(Optional.ofNullable(this.buildSubmitterConfig()).orElse(item));
  }
  
  public SubmitterPodTemplateNested<A> editOrNewSubmitterPodTemplate() {
    return this.withNewSubmitterPodTemplateLike(Optional.ofNullable(this.buildSubmitterPodTemplate()).orElse(new PodTemplateSpecBuilder().build()));
  }
  
  public SubmitterPodTemplateNested<A> editOrNewSubmitterPodTemplateLike(PodTemplateSpec item) {
    return this.withNewSubmitterPodTemplateLike(Optional.ofNullable(this.buildSubmitterPodTemplate()).orElse(item));
  }
  
  public RayClusterSpecNested<A> editRayClusterSpec() {
    return this.withNewRayClusterSpecLike(Optional.ofNullable(this.buildRayClusterSpec()).orElse(null));
  }
  
  public SubmitterConfigNested<A> editSubmitterConfig() {
    return this.withNewSubmitterConfigLike(Optional.ofNullable(this.buildSubmitterConfig()).orElse(null));
  }
  
  public SubmitterPodTemplateNested<A> editSubmitterPodTemplate() {
    return this.withNewSubmitterPodTemplateLike(Optional.ofNullable(this.buildSubmitterPodTemplate()).orElse(null));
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
    RayJobSpecFluent that = (RayJobSpecFluent) o;
    if (!(Objects.equals(activeDeadlineSeconds, that.activeDeadlineSeconds))) {
      return false;
    }
    if (!(Objects.equals(backoffLimit, that.backoffLimit))) {
      return false;
    }
    if (!(Objects.equals(clusterSelector, that.clusterSelector))) {
      return false;
    }
    if (!(Objects.equals(deletionStrategy, that.deletionStrategy))) {
      return false;
    }
    if (!(Objects.equals(entrypoint, that.entrypoint))) {
      return false;
    }
    if (!(Objects.equals(entrypointNumCpus, that.entrypointNumCpus))) {
      return false;
    }
    if (!(Objects.equals(entrypointNumGpus, that.entrypointNumGpus))) {
      return false;
    }
    if (!(Objects.equals(entrypointResources, that.entrypointResources))) {
      return false;
    }
    if (!(Objects.equals(jobId, that.jobId))) {
      return false;
    }
    if (!(Objects.equals(managedBy, that.managedBy))) {
      return false;
    }
    if (!(Objects.equals(metadata, that.metadata))) {
      return false;
    }
    if (!(Objects.equals(preRunningDeadlineSeconds, that.preRunningDeadlineSeconds))) {
      return false;
    }
    if (!(Objects.equals(rayClusterSpec, that.rayClusterSpec))) {
      return false;
    }
    if (!(Objects.equals(runtimeEnvYAML, that.runtimeEnvYAML))) {
      return false;
    }
    if (!(Objects.equals(shutdownAfterJobFinishes, that.shutdownAfterJobFinishes))) {
      return false;
    }
    if (!(Objects.equals(submissionMode, that.submissionMode))) {
      return false;
    }
    if (!(Objects.equals(submitterConfig, that.submitterConfig))) {
      return false;
    }
    if (!(Objects.equals(submitterPodTemplate, that.submitterPodTemplate))) {
      return false;
    }
    if (!(Objects.equals(suspend, that.suspend))) {
      return false;
    }
    if (!(Objects.equals(ttlSecondsAfterFinished, that.ttlSecondsAfterFinished))) {
      return false;
    }
    if (!(Objects.equals(additionalProperties, that.additionalProperties))) {
      return false;
    }
    return true;
  }
  
  public Integer getActiveDeadlineSeconds() {
    return this.activeDeadlineSeconds;
  }
  
  public Map<String,Object> getAdditionalProperties() {
    return this.additionalProperties;
  }
  
  public Integer getBackoffLimit() {
    return this.backoffLimit;
  }
  
  public Map<String,String> getClusterSelector() {
    return this.clusterSelector;
  }
  
  public String getEntrypoint() {
    return this.entrypoint;
  }
  
  public Float getEntrypointNumCpus() {
    return this.entrypointNumCpus;
  }
  
  public Float getEntrypointNumGpus() {
    return this.entrypointNumGpus;
  }
  
  public String getEntrypointResources() {
    return this.entrypointResources;
  }
  
  public String getJobId() {
    return this.jobId;
  }
  
  public String getManagedBy() {
    return this.managedBy;
  }
  
  public Map<String,String> getMetadata() {
    return this.metadata;
  }
  
  public Integer getPreRunningDeadlineSeconds() {
    return this.preRunningDeadlineSeconds;
  }
  
  public String getRuntimeEnvYAML() {
    return this.runtimeEnvYAML;
  }
  
  public Boolean getShutdownAfterJobFinishes() {
    return this.shutdownAfterJobFinishes;
  }
  
  public String getSubmissionMode() {
    return this.submissionMode;
  }
  
  public Boolean getSuspend() {
    return this.suspend;
  }
  
  public Integer getTtlSecondsAfterFinished() {
    return this.ttlSecondsAfterFinished;
  }
  
  public boolean hasActiveDeadlineSeconds() {
    return this.activeDeadlineSeconds != null;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasBackoffLimit() {
    return this.backoffLimit != null;
  }
  
  public boolean hasClusterSelector() {
    return this.clusterSelector != null;
  }
  
  public boolean hasDeletionStrategy() {
    return this.deletionStrategy != null;
  }
  
  public boolean hasEntrypoint() {
    return this.entrypoint != null;
  }
  
  public boolean hasEntrypointNumCpus() {
    return this.entrypointNumCpus != null;
  }
  
  public boolean hasEntrypointNumGpus() {
    return this.entrypointNumGpus != null;
  }
  
  public boolean hasEntrypointResources() {
    return this.entrypointResources != null;
  }
  
  public boolean hasJobId() {
    return this.jobId != null;
  }
  
  public boolean hasManagedBy() {
    return this.managedBy != null;
  }
  
  public boolean hasMetadata() {
    return this.metadata != null;
  }
  
  public boolean hasPreRunningDeadlineSeconds() {
    return this.preRunningDeadlineSeconds != null;
  }
  
  public boolean hasRayClusterSpec() {
    return this.rayClusterSpec != null;
  }
  
  public boolean hasRuntimeEnvYAML() {
    return this.runtimeEnvYAML != null;
  }
  
  public boolean hasShutdownAfterJobFinishes() {
    return this.shutdownAfterJobFinishes != null;
  }
  
  public boolean hasSubmissionMode() {
    return this.submissionMode != null;
  }
  
  public boolean hasSubmitterConfig() {
    return this.submitterConfig != null;
  }
  
  public boolean hasSubmitterPodTemplate() {
    return this.submitterPodTemplate != null;
  }
  
  public boolean hasSuspend() {
    return this.suspend != null;
  }
  
  public boolean hasTtlSecondsAfterFinished() {
    return this.ttlSecondsAfterFinished != null;
  }
  
  public int hashCode() {
    return Objects.hash(activeDeadlineSeconds, backoffLimit, clusterSelector, deletionStrategy, entrypoint, entrypointNumCpus, entrypointNumGpus, entrypointResources, jobId, managedBy, metadata, preRunningDeadlineSeconds, rayClusterSpec, runtimeEnvYAML, shutdownAfterJobFinishes, submissionMode, submitterConfig, submitterPodTemplate, suspend, ttlSecondsAfterFinished, additionalProperties);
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
  
  public A removeFromClusterSelector(String key) {
    if (this.clusterSelector == null) {
      return (A) this;
    }
    if (key != null && this.clusterSelector != null) {
      this.clusterSelector.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromClusterSelector(Map<String,String> map) {
    if (this.clusterSelector == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.clusterSelector != null) {
          this.clusterSelector.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromMetadata(String key) {
    if (this.metadata == null) {
      return (A) this;
    }
    if (key != null && this.metadata != null) {
      this.metadata.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromMetadata(Map<String,String> map) {
    if (this.metadata == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.metadata != null) {
          this.metadata.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(activeDeadlineSeconds == null)) {
        sb.append("activeDeadlineSeconds:");
        sb.append(activeDeadlineSeconds);
        sb.append(",");
    }
    if (!(backoffLimit == null)) {
        sb.append("backoffLimit:");
        sb.append(backoffLimit);
        sb.append(",");
    }
    if (!(clusterSelector == null) && !(clusterSelector.isEmpty())) {
        sb.append("clusterSelector:");
        sb.append(clusterSelector);
        sb.append(",");
    }
    if (!(deletionStrategy == null)) {
        sb.append("deletionStrategy:");
        sb.append(deletionStrategy);
        sb.append(",");
    }
    if (!(entrypoint == null)) {
        sb.append("entrypoint:");
        sb.append(entrypoint);
        sb.append(",");
    }
    if (!(entrypointNumCpus == null)) {
        sb.append("entrypointNumCpus:");
        sb.append(entrypointNumCpus);
        sb.append(",");
    }
    if (!(entrypointNumGpus == null)) {
        sb.append("entrypointNumGpus:");
        sb.append(entrypointNumGpus);
        sb.append(",");
    }
    if (!(entrypointResources == null)) {
        sb.append("entrypointResources:");
        sb.append(entrypointResources);
        sb.append(",");
    }
    if (!(jobId == null)) {
        sb.append("jobId:");
        sb.append(jobId);
        sb.append(",");
    }
    if (!(managedBy == null)) {
        sb.append("managedBy:");
        sb.append(managedBy);
        sb.append(",");
    }
    if (!(metadata == null) && !(metadata.isEmpty())) {
        sb.append("metadata:");
        sb.append(metadata);
        sb.append(",");
    }
    if (!(preRunningDeadlineSeconds == null)) {
        sb.append("preRunningDeadlineSeconds:");
        sb.append(preRunningDeadlineSeconds);
        sb.append(",");
    }
    if (!(rayClusterSpec == null)) {
        sb.append("rayClusterSpec:");
        sb.append(rayClusterSpec);
        sb.append(",");
    }
    if (!(runtimeEnvYAML == null)) {
        sb.append("runtimeEnvYAML:");
        sb.append(runtimeEnvYAML);
        sb.append(",");
    }
    if (!(shutdownAfterJobFinishes == null)) {
        sb.append("shutdownAfterJobFinishes:");
        sb.append(shutdownAfterJobFinishes);
        sb.append(",");
    }
    if (!(submissionMode == null)) {
        sb.append("submissionMode:");
        sb.append(submissionMode);
        sb.append(",");
    }
    if (!(submitterConfig == null)) {
        sb.append("submitterConfig:");
        sb.append(submitterConfig);
        sb.append(",");
    }
    if (!(submitterPodTemplate == null)) {
        sb.append("submitterPodTemplate:");
        sb.append(submitterPodTemplate);
        sb.append(",");
    }
    if (!(suspend == null)) {
        sb.append("suspend:");
        sb.append(suspend);
        sb.append(",");
    }
    if (!(ttlSecondsAfterFinished == null)) {
        sb.append("ttlSecondsAfterFinished:");
        sb.append(ttlSecondsAfterFinished);
        sb.append(",");
    }
    if (!(additionalProperties == null) && !(additionalProperties.isEmpty())) {
        sb.append("additionalProperties:");
        sb.append(additionalProperties);
    }
    sb.append("}");
    return sb.toString();
  }
  
  public A withActiveDeadlineSeconds(Integer activeDeadlineSeconds) {
    this.activeDeadlineSeconds = activeDeadlineSeconds;
    return (A) this;
  }
  
  public <K,V>A withAdditionalProperties(Map<String,Object> additionalProperties) {
    if (additionalProperties == null) {
      this.additionalProperties = null;
    } else {
      this.additionalProperties = new LinkedHashMap(additionalProperties);
    }
    return (A) this;
  }
  
  public A withBackoffLimit(Integer backoffLimit) {
    this.backoffLimit = backoffLimit;
    return (A) this;
  }
  
  public <K,V>A withClusterSelector(Map<String,String> clusterSelector) {
    if (clusterSelector == null) {
      this.clusterSelector = null;
    } else {
      this.clusterSelector = new LinkedHashMap(clusterSelector);
    }
    return (A) this;
  }
  
  public A withDeletionStrategy(DeletionStrategy deletionStrategy) {
    this._visitables.remove("deletionStrategy");
    if (deletionStrategy != null) {
        this.deletionStrategy = new DeletionStrategyBuilder(deletionStrategy);
        this._visitables.get("deletionStrategy").add(this.deletionStrategy);
    } else {
        this.deletionStrategy = null;
        this._visitables.get("deletionStrategy").remove(this.deletionStrategy);
    }
    return (A) this;
  }
  
  public A withEntrypoint(String entrypoint) {
    this.entrypoint = entrypoint;
    return (A) this;
  }
  
  public A withEntrypointNumCpus(Float entrypointNumCpus) {
    this.entrypointNumCpus = entrypointNumCpus;
    return (A) this;
  }
  
  public A withEntrypointNumGpus(Float entrypointNumGpus) {
    this.entrypointNumGpus = entrypointNumGpus;
    return (A) this;
  }
  
  public A withEntrypointResources(String entrypointResources) {
    this.entrypointResources = entrypointResources;
    return (A) this;
  }
  
  public A withJobId(String jobId) {
    this.jobId = jobId;
    return (A) this;
  }
  
  public A withManagedBy(String managedBy) {
    this.managedBy = managedBy;
    return (A) this;
  }
  
  public <K,V>A withMetadata(Map<String,String> metadata) {
    if (metadata == null) {
      this.metadata = null;
    } else {
      this.metadata = new LinkedHashMap(metadata);
    }
    return (A) this;
  }
  
  public DeletionStrategyNested<A> withNewDeletionStrategy() {
    return new DeletionStrategyNested(null);
  }
  
  public DeletionStrategyNested<A> withNewDeletionStrategyLike(DeletionStrategy item) {
    return new DeletionStrategyNested(item);
  }
  
  public RayClusterSpecNested<A> withNewRayClusterSpec() {
    return new RayClusterSpecNested(null);
  }
  
  public RayClusterSpecNested<A> withNewRayClusterSpecLike(RayClusterSpec item) {
    return new RayClusterSpecNested(item);
  }
  
  public SubmitterConfigNested<A> withNewSubmitterConfig() {
    return new SubmitterConfigNested(null);
  }
  
  public A withNewSubmitterConfig(Integer backoffLimit) {
    return (A) this.withSubmitterConfig(new SubmitterConfig(backoffLimit));
  }
  
  public SubmitterConfigNested<A> withNewSubmitterConfigLike(SubmitterConfig item) {
    return new SubmitterConfigNested(item);
  }
  
  public SubmitterPodTemplateNested<A> withNewSubmitterPodTemplate() {
    return new SubmitterPodTemplateNested(null);
  }
  
  public SubmitterPodTemplateNested<A> withNewSubmitterPodTemplateLike(PodTemplateSpec item) {
    return new SubmitterPodTemplateNested(item);
  }
  
  public A withPreRunningDeadlineSeconds(Integer preRunningDeadlineSeconds) {
    this.preRunningDeadlineSeconds = preRunningDeadlineSeconds;
    return (A) this;
  }
  
  public A withRayClusterSpec(RayClusterSpec rayClusterSpec) {
    this._visitables.remove("rayClusterSpec");
    if (rayClusterSpec != null) {
        this.rayClusterSpec = new RayClusterSpecBuilder(rayClusterSpec);
        this._visitables.get("rayClusterSpec").add(this.rayClusterSpec);
    } else {
        this.rayClusterSpec = null;
        this._visitables.get("rayClusterSpec").remove(this.rayClusterSpec);
    }
    return (A) this;
  }
  
  public A withRuntimeEnvYAML(String runtimeEnvYAML) {
    this.runtimeEnvYAML = runtimeEnvYAML;
    return (A) this;
  }
  
  public A withShutdownAfterJobFinishes() {
    return withShutdownAfterJobFinishes(true);
  }
  
  public A withShutdownAfterJobFinishes(Boolean shutdownAfterJobFinishes) {
    this.shutdownAfterJobFinishes = shutdownAfterJobFinishes;
    return (A) this;
  }
  
  public A withSubmissionMode(String submissionMode) {
    this.submissionMode = submissionMode;
    return (A) this;
  }
  
  public A withSubmitterConfig(SubmitterConfig submitterConfig) {
    this._visitables.remove("submitterConfig");
    if (submitterConfig != null) {
        this.submitterConfig = new SubmitterConfigBuilder(submitterConfig);
        this._visitables.get("submitterConfig").add(this.submitterConfig);
    } else {
        this.submitterConfig = null;
        this._visitables.get("submitterConfig").remove(this.submitterConfig);
    }
    return (A) this;
  }
  
  public A withSubmitterPodTemplate(PodTemplateSpec submitterPodTemplate) {
    this._visitables.remove("submitterPodTemplate");
    if (submitterPodTemplate != null) {
        this.submitterPodTemplate = new PodTemplateSpecBuilder(submitterPodTemplate);
        this._visitables.get("submitterPodTemplate").add(this.submitterPodTemplate);
    } else {
        this.submitterPodTemplate = null;
        this._visitables.get("submitterPodTemplate").remove(this.submitterPodTemplate);
    }
    return (A) this;
  }
  
  public A withSuspend() {
    return withSuspend(true);
  }
  
  public A withSuspend(Boolean suspend) {
    this.suspend = suspend;
    return (A) this;
  }
  
  public A withTtlSecondsAfterFinished(Integer ttlSecondsAfterFinished) {
    this.ttlSecondsAfterFinished = ttlSecondsAfterFinished;
    return (A) this;
  }
  public class DeletionStrategyNested<N> extends DeletionStrategyFluent<DeletionStrategyNested<N>> implements Nested<N>{
  
    DeletionStrategyBuilder builder;
  
    DeletionStrategyNested(DeletionStrategy item) {
      this.builder = new DeletionStrategyBuilder(this, item);
    }
  
    public N and() {
      return (N) RayJobSpecFluent.this.withDeletionStrategy(builder.build());
    }
    
    public N endDeletionStrategy() {
      return and();
    }
    
  }
  public class RayClusterSpecNested<N> extends RayClusterSpecFluent<RayClusterSpecNested<N>> implements Nested<N>{
  
    RayClusterSpecBuilder builder;
  
    RayClusterSpecNested(RayClusterSpec item) {
      this.builder = new RayClusterSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) RayJobSpecFluent.this.withRayClusterSpec(builder.build());
    }
    
    public N endRayClusterSpec() {
      return and();
    }
    
  }
  public class SubmitterConfigNested<N> extends SubmitterConfigFluent<SubmitterConfigNested<N>> implements Nested<N>{
  
    SubmitterConfigBuilder builder;
  
    SubmitterConfigNested(SubmitterConfig item) {
      this.builder = new SubmitterConfigBuilder(this, item);
    }
  
    public N and() {
      return (N) RayJobSpecFluent.this.withSubmitterConfig(builder.build());
    }
    
    public N endSubmitterConfig() {
      return and();
    }
    
  }
  public class SubmitterPodTemplateNested<N> extends PodTemplateSpecFluent<SubmitterPodTemplateNested<N>> implements Nested<N>{
  
    PodTemplateSpecBuilder builder;
  
    SubmitterPodTemplateNested(PodTemplateSpec item) {
      this.builder = new PodTemplateSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) RayJobSpecFluent.this.withSubmitterPodTemplate(builder.build());
    }
    
    public N endSubmitterPodTemplate() {
      return and();
    }
    
  }
}