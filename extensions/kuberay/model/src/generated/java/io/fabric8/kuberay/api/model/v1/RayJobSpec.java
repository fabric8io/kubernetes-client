
package io.fabric8.kuberay.api.model.v1;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.fabric8.kubernetes.api.builder.Editable;
import io.fabric8.kubernetes.api.model.Container;
import io.fabric8.kubernetes.api.model.ContainerPort;
import io.fabric8.kubernetes.api.model.EnvVar;
import io.fabric8.kubernetes.api.model.IntOrString;
import io.fabric8.kubernetes.api.model.KubernetesResource;
import io.fabric8.kubernetes.api.model.LabelSelector;
import io.fabric8.kubernetes.api.model.LocalObjectReference;
import io.fabric8.kubernetes.api.model.ObjectMeta;
import io.fabric8.kubernetes.api.model.ObjectReference;
import io.fabric8.kubernetes.api.model.PersistentVolumeClaim;
import io.fabric8.kubernetes.api.model.PodTemplateSpec;
import io.fabric8.kubernetes.api.model.ResourceRequirements;
import io.fabric8.kubernetes.api.model.Volume;
import io.fabric8.kubernetes.api.model.VolumeMount;
import io.sundr.builder.annotations.Buildable;
import io.sundr.builder.annotations.BuildableReference;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * RayJobSpec defines the desired state of RayJob
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "metadata",
    "activeDeadlineSeconds",
    "backoffLimit",
    "clusterSelector",
    "deletionStrategy",
    "entrypoint",
    "entrypointNumCpus",
    "entrypointNumGpus",
    "entrypointResources",
    "jobId",
    "managedBy",
    "preRunningDeadlineSeconds",
    "rayClusterSpec",
    "runtimeEnvYAML",
    "shutdownAfterJobFinishes",
    "submissionMode",
    "submitterConfig",
    "submitterPodTemplate",
    "suspend",
    "ttlSecondsAfterFinished"
})
@ToString
@EqualsAndHashCode
@Accessors(prefix = {
    "_",
    ""
})
@Buildable(editableEnabled = false, validationEnabled = false, generateBuilderPackage = false, lazyCollectionInitEnabled = false, builderPackage = "io.fabric8.kubernetes.api.builder", refs = {
    @BuildableReference(ObjectMeta.class),
    @BuildableReference(LabelSelector.class),
    @BuildableReference(Container.class),
    @BuildableReference(PodTemplateSpec.class),
    @BuildableReference(ResourceRequirements.class),
    @BuildableReference(IntOrString.class),
    @BuildableReference(ObjectReference.class),
    @BuildableReference(LocalObjectReference.class),
    @BuildableReference(PersistentVolumeClaim.class),
    @BuildableReference(EnvVar.class),
    @BuildableReference(ContainerPort.class),
    @BuildableReference(Volume.class),
    @BuildableReference(VolumeMount.class)
})
@Generated("io.fabric8.kubernetes.schema.generator.model.ModelGenerator")
public class RayJobSpec implements Editable<RayJobSpecBuilder>, KubernetesResource
{

    @JsonProperty("activeDeadlineSeconds")
    private Integer activeDeadlineSeconds;
    @JsonProperty("backoffLimit")
    private Integer backoffLimit;
    @JsonProperty("clusterSelector")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> clusterSelector = new LinkedHashMap<>();
    @JsonProperty("deletionStrategy")
    private DeletionStrategy deletionStrategy;
    @JsonProperty("entrypoint")
    private String entrypoint;
    @JsonProperty("entrypointNumCpus")
    private Float entrypointNumCpus;
    @JsonProperty("entrypointNumGpus")
    private Float entrypointNumGpus;
    @JsonProperty("entrypointResources")
    private String entrypointResources;
    @JsonProperty("jobId")
    private String jobId;
    @JsonProperty("managedBy")
    private String managedBy;
    @JsonProperty("metadata")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> metadata = new LinkedHashMap<>();
    @JsonProperty("preRunningDeadlineSeconds")
    private Integer preRunningDeadlineSeconds;
    @JsonProperty("rayClusterSpec")
    private RayClusterSpec rayClusterSpec;
    @JsonProperty("runtimeEnvYAML")
    private String runtimeEnvYAML;
    @JsonProperty("shutdownAfterJobFinishes")
    private Boolean shutdownAfterJobFinishes;
    @JsonProperty("submissionMode")
    private String submissionMode;
    @JsonProperty("submitterConfig")
    private SubmitterConfig submitterConfig;
    @JsonProperty("submitterPodTemplate")
    private PodTemplateSpec submitterPodTemplate;
    @JsonProperty("suspend")
    private Boolean suspend;
    @JsonProperty("ttlSecondsAfterFinished")
    private Integer ttlSecondsAfterFinished;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayJobSpec() {
    }

    public RayJobSpec(Integer activeDeadlineSeconds, Integer backoffLimit, Map<String, String> clusterSelector, DeletionStrategy deletionStrategy, String entrypoint, Float entrypointNumCpus, Float entrypointNumGpus, String entrypointResources, String jobId, String managedBy, Map<String, String> metadata, Integer preRunningDeadlineSeconds, RayClusterSpec rayClusterSpec, String runtimeEnvYAML, Boolean shutdownAfterJobFinishes, String submissionMode, SubmitterConfig submitterConfig, PodTemplateSpec submitterPodTemplate, Boolean suspend, Integer ttlSecondsAfterFinished) {
        super();
        this.activeDeadlineSeconds = activeDeadlineSeconds;
        this.backoffLimit = backoffLimit;
        this.clusterSelector = clusterSelector;
        this.deletionStrategy = deletionStrategy;
        this.entrypoint = entrypoint;
        this.entrypointNumCpus = entrypointNumCpus;
        this.entrypointNumGpus = entrypointNumGpus;
        this.entrypointResources = entrypointResources;
        this.jobId = jobId;
        this.managedBy = managedBy;
        this.metadata = metadata;
        this.preRunningDeadlineSeconds = preRunningDeadlineSeconds;
        this.rayClusterSpec = rayClusterSpec;
        this.runtimeEnvYAML = runtimeEnvYAML;
        this.shutdownAfterJobFinishes = shutdownAfterJobFinishes;
        this.submissionMode = submissionMode;
        this.submitterConfig = submitterConfig;
        this.submitterPodTemplate = submitterPodTemplate;
        this.suspend = suspend;
        this.ttlSecondsAfterFinished = ttlSecondsAfterFinished;
    }

    /**
     * ActiveDeadlineSeconds is the duration in seconds that the RayJob may be active before KubeRay actively tries to terminate the RayJob; value must be positive integer.
     */
    @JsonProperty("activeDeadlineSeconds")
    public Integer getActiveDeadlineSeconds() {
        return activeDeadlineSeconds;
    }

    /**
     * ActiveDeadlineSeconds is the duration in seconds that the RayJob may be active before KubeRay actively tries to terminate the RayJob; value must be positive integer.
     */
    @JsonProperty("activeDeadlineSeconds")
    public void setActiveDeadlineSeconds(Integer activeDeadlineSeconds) {
        this.activeDeadlineSeconds = activeDeadlineSeconds;
    }

    /**
     * Specifies the number of retries before marking this job failed. Each retry creates a new RayCluster.
     */
    @JsonProperty("backoffLimit")
    public Integer getBackoffLimit() {
        return backoffLimit;
    }

    /**
     * Specifies the number of retries before marking this job failed. Each retry creates a new RayCluster.
     */
    @JsonProperty("backoffLimit")
    public void setBackoffLimit(Integer backoffLimit) {
        this.backoffLimit = backoffLimit;
    }

    /**
     * clusterSelector is used to select running rayclusters by labels
     */
    @JsonProperty("clusterSelector")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getClusterSelector() {
        return clusterSelector;
    }

    /**
     * clusterSelector is used to select running rayclusters by labels
     */
    @JsonProperty("clusterSelector")
    public void setClusterSelector(Map<String, String> clusterSelector) {
        this.clusterSelector = clusterSelector;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("deletionStrategy")
    public DeletionStrategy getDeletionStrategy() {
        return deletionStrategy;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("deletionStrategy")
    public void setDeletionStrategy(DeletionStrategy deletionStrategy) {
        this.deletionStrategy = deletionStrategy;
    }

    /**
     * Entrypoint represents the command to start execution.
     */
    @JsonProperty("entrypoint")
    public String getEntrypoint() {
        return entrypoint;
    }

    /**
     * Entrypoint represents the command to start execution.
     */
    @JsonProperty("entrypoint")
    public void setEntrypoint(String entrypoint) {
        this.entrypoint = entrypoint;
    }

    /**
     * EntrypointNumCpus specifies the number of cpus to reserve for the entrypoint command.
     */
    @JsonProperty("entrypointNumCpus")
    public Float getEntrypointNumCpus() {
        return entrypointNumCpus;
    }

    /**
     * EntrypointNumCpus specifies the number of cpus to reserve for the entrypoint command.
     */
    @JsonProperty("entrypointNumCpus")
    public void setEntrypointNumCpus(Float entrypointNumCpus) {
        this.entrypointNumCpus = entrypointNumCpus;
    }

    /**
     * EntrypointNumGpus specifies the number of gpus to reserve for the entrypoint command.
     */
    @JsonProperty("entrypointNumGpus")
    public Float getEntrypointNumGpus() {
        return entrypointNumGpus;
    }

    /**
     * EntrypointNumGpus specifies the number of gpus to reserve for the entrypoint command.
     */
    @JsonProperty("entrypointNumGpus")
    public void setEntrypointNumGpus(Float entrypointNumGpus) {
        this.entrypointNumGpus = entrypointNumGpus;
    }

    /**
     * EntrypointResources specifies the custom resources and quantities to reserve for the entrypoint command.
     */
    @JsonProperty("entrypointResources")
    public String getEntrypointResources() {
        return entrypointResources;
    }

    /**
     * EntrypointResources specifies the custom resources and quantities to reserve for the entrypoint command.
     */
    @JsonProperty("entrypointResources")
    public void setEntrypointResources(String entrypointResources) {
        this.entrypointResources = entrypointResources;
    }

    /**
     * If jobId is not set, a new jobId will be auto-generated.
     */
    @JsonProperty("jobId")
    public String getJobId() {
        return jobId;
    }

    /**
     * If jobId is not set, a new jobId will be auto-generated.
     */
    @JsonProperty("jobId")
    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    /**
     * ManagedBy is an optional configuration for the controller or entity that manages a RayJob. The value must be either 'ray.io/kuberay-operator' or 'kueue.x-k8s.io/multikueue'. The kuberay-operator reconciles a RayJob which doesn't have this field at all or the field value is the reserved string 'ray.io/kuberay-operator', but delegates reconciling the RayJob with 'kueue.x-k8s.io/multikueue' to the Kueue. The field is immutable.
     */
    @JsonProperty("managedBy")
    public String getManagedBy() {
        return managedBy;
    }

    /**
     * ManagedBy is an optional configuration for the controller or entity that manages a RayJob. The value must be either 'ray.io/kuberay-operator' or 'kueue.x-k8s.io/multikueue'. The kuberay-operator reconciles a RayJob which doesn't have this field at all or the field value is the reserved string 'ray.io/kuberay-operator', but delegates reconciling the RayJob with 'kueue.x-k8s.io/multikueue' to the Kueue. The field is immutable.
     */
    @JsonProperty("managedBy")
    public void setManagedBy(String managedBy) {
        this.managedBy = managedBy;
    }

    /**
     * Metadata is data to store along with this job.
     */
    @JsonProperty("metadata")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getMetadata() {
        return metadata;
    }

    /**
     * Metadata is data to store along with this job.
     */
    @JsonProperty("metadata")
    public void setMetadata(Map<String, String> metadata) {
        this.metadata = metadata;
    }

    /**
     * PreRunningDeadlineSeconds is the deadline in seconds for a RayJob to reach the Running state from when it is first initialized (StartTime). If the RayJob does not transition to Running within this time, it will be marked as Failed. This is useful for cleaning up jobs stuck in Initializing or Waiting states. If not set, there is no deadline. Value must be a positive integer.
     */
    @JsonProperty("preRunningDeadlineSeconds")
    public Integer getPreRunningDeadlineSeconds() {
        return preRunningDeadlineSeconds;
    }

    /**
     * PreRunningDeadlineSeconds is the deadline in seconds for a RayJob to reach the Running state from when it is first initialized (StartTime). If the RayJob does not transition to Running within this time, it will be marked as Failed. This is useful for cleaning up jobs stuck in Initializing or Waiting states. If not set, there is no deadline. Value must be a positive integer.
     */
    @JsonProperty("preRunningDeadlineSeconds")
    public void setPreRunningDeadlineSeconds(Integer preRunningDeadlineSeconds) {
        this.preRunningDeadlineSeconds = preRunningDeadlineSeconds;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("rayClusterSpec")
    public RayClusterSpec getRayClusterSpec() {
        return rayClusterSpec;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("rayClusterSpec")
    public void setRayClusterSpec(RayClusterSpec rayClusterSpec) {
        this.rayClusterSpec = rayClusterSpec;
    }

    /**
     * RuntimeEnvYAML represents the runtime environment configuration provided as a multi-line YAML string.
     */
    @JsonProperty("runtimeEnvYAML")
    public String getRuntimeEnvYAML() {
        return runtimeEnvYAML;
    }

    /**
     * RuntimeEnvYAML represents the runtime environment configuration provided as a multi-line YAML string.
     */
    @JsonProperty("runtimeEnvYAML")
    public void setRuntimeEnvYAML(String runtimeEnvYAML) {
        this.runtimeEnvYAML = runtimeEnvYAML;
    }

    /**
     * ShutdownAfterJobFinishes will determine whether to delete the ray cluster once rayJob succeed or failed.
     */
    @JsonProperty("shutdownAfterJobFinishes")
    public Boolean getShutdownAfterJobFinishes() {
        return shutdownAfterJobFinishes;
    }

    /**
     * ShutdownAfterJobFinishes will determine whether to delete the ray cluster once rayJob succeed or failed.
     */
    @JsonProperty("shutdownAfterJobFinishes")
    public void setShutdownAfterJobFinishes(Boolean shutdownAfterJobFinishes) {
        this.shutdownAfterJobFinishes = shutdownAfterJobFinishes;
    }

    /**
     * SubmissionMode specifies how RayJob submits the Ray job to the RayCluster. In "K8sJobMode", the KubeRay operator creates a submitter Kubernetes Job to submit the Ray job. In "HTTPMode", the KubeRay operator sends a request to the RayCluster to create a Ray job. In "InteractiveMode", the KubeRay operator waits for a user to submit a job to the Ray cluster. In "SidecarMode", the KubeRay operator injects a container into the Ray head Pod that acts as the job submitter to submit the Ray job.
     */
    @JsonProperty("submissionMode")
    public String getSubmissionMode() {
        return submissionMode;
    }

    /**
     * SubmissionMode specifies how RayJob submits the Ray job to the RayCluster. In "K8sJobMode", the KubeRay operator creates a submitter Kubernetes Job to submit the Ray job. In "HTTPMode", the KubeRay operator sends a request to the RayCluster to create a Ray job. In "InteractiveMode", the KubeRay operator waits for a user to submit a job to the Ray cluster. In "SidecarMode", the KubeRay operator injects a container into the Ray head Pod that acts as the job submitter to submit the Ray job.
     */
    @JsonProperty("submissionMode")
    public void setSubmissionMode(String submissionMode) {
        this.submissionMode = submissionMode;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("submitterConfig")
    public SubmitterConfig getSubmitterConfig() {
        return submitterConfig;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("submitterConfig")
    public void setSubmitterConfig(SubmitterConfig submitterConfig) {
        this.submitterConfig = submitterConfig;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("submitterPodTemplate")
    public PodTemplateSpec getSubmitterPodTemplate() {
        return submitterPodTemplate;
    }

    /**
     * RayJobSpec defines the desired state of RayJob
     */
    @JsonProperty("submitterPodTemplate")
    public void setSubmitterPodTemplate(PodTemplateSpec submitterPodTemplate) {
        this.submitterPodTemplate = submitterPodTemplate;
    }

    /**
     * suspend specifies whether the RayJob controller should create a RayCluster instance If a job is applied with the suspend field set to true, the RayCluster will not be created and will wait for the transition to false. If the RayCluster is already created, it will be deleted. In case of transition to false a new RayCluster will be created.
     */
    @JsonProperty("suspend")
    public Boolean getSuspend() {
        return suspend;
    }

    /**
     * suspend specifies whether the RayJob controller should create a RayCluster instance If a job is applied with the suspend field set to true, the RayCluster will not be created and will wait for the transition to false. If the RayCluster is already created, it will be deleted. In case of transition to false a new RayCluster will be created.
     */
    @JsonProperty("suspend")
    public void setSuspend(Boolean suspend) {
        this.suspend = suspend;
    }

    /**
     * TTLSecondsAfterFinished is the TTL to clean up RayCluster. It's only working when ShutdownAfterJobFinishes set to true.
     */
    @JsonProperty("ttlSecondsAfterFinished")
    public Integer getTtlSecondsAfterFinished() {
        return ttlSecondsAfterFinished;
    }

    /**
     * TTLSecondsAfterFinished is the TTL to clean up RayCluster. It's only working when ShutdownAfterJobFinishes set to true.
     */
    @JsonProperty("ttlSecondsAfterFinished")
    public void setTtlSecondsAfterFinished(Integer ttlSecondsAfterFinished) {
        this.ttlSecondsAfterFinished = ttlSecondsAfterFinished;
    }

    @JsonIgnore
    public RayJobSpecBuilder edit() {
        return new RayJobSpecBuilder(this);
    }

    @JsonIgnore
    public RayJobSpecBuilder toBuilder() {
        return edit();
    }

    @JsonAnyGetter
    @JsonIgnore
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    public void setAdditionalProperties(Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
    }

}
