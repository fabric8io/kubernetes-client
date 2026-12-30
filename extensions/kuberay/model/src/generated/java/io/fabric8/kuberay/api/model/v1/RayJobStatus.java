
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
 * RayJobStatus defines the observed state of RayJob
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "dashboardURL",
    "endTime",
    "failed",
    "jobDeploymentStatus",
    "jobId",
    "jobStatus",
    "jobStatusCheckFailureStartTime",
    "message",
    "observedGeneration",
    "rayClusterName",
    "rayClusterStatus",
    "rayJobInfo",
    "reason",
    "startTime",
    "succeeded"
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
public class RayJobStatus implements Editable<RayJobStatusBuilder>, KubernetesResource
{

    @JsonProperty("dashboardURL")
    private String dashboardURL;
    @JsonProperty("endTime")
    private String endTime;
    @JsonProperty("failed")
    private Integer failed;
    @JsonProperty("jobDeploymentStatus")
    private String jobDeploymentStatus;
    @JsonProperty("jobId")
    private String jobId;
    @JsonProperty("jobStatus")
    private String jobStatus;
    @JsonProperty("jobStatusCheckFailureStartTime")
    private String jobStatusCheckFailureStartTime;
    @JsonProperty("message")
    private String message;
    @JsonProperty("observedGeneration")
    private Long observedGeneration;
    @JsonProperty("rayClusterName")
    private String rayClusterName;
    @JsonProperty("rayClusterStatus")
    private RayClusterStatus rayClusterStatus;
    @JsonProperty("rayJobInfo")
    private RayJobStatusInfo rayJobInfo;
    @JsonProperty("reason")
    private String reason;
    @JsonProperty("startTime")
    private String startTime;
    @JsonProperty("succeeded")
    private Integer succeeded;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayJobStatus() {
    }

    public RayJobStatus(String dashboardURL, String endTime, Integer failed, String jobDeploymentStatus, String jobId, String jobStatus, String jobStatusCheckFailureStartTime, String message, Long observedGeneration, String rayClusterName, RayClusterStatus rayClusterStatus, RayJobStatusInfo rayJobInfo, String reason, String startTime, Integer succeeded) {
        super();
        this.dashboardURL = dashboardURL;
        this.endTime = endTime;
        this.failed = failed;
        this.jobDeploymentStatus = jobDeploymentStatus;
        this.jobId = jobId;
        this.jobStatus = jobStatus;
        this.jobStatusCheckFailureStartTime = jobStatusCheckFailureStartTime;
        this.message = message;
        this.observedGeneration = observedGeneration;
        this.rayClusterName = rayClusterName;
        this.rayClusterStatus = rayClusterStatus;
        this.rayJobInfo = rayJobInfo;
        this.reason = reason;
        this.startTime = startTime;
        this.succeeded = succeeded;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("dashboardURL")
    public String getDashboardURL() {
        return dashboardURL;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("dashboardURL")
    public void setDashboardURL(String dashboardURL) {
        this.dashboardURL = dashboardURL;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("endTime")
    public String getEndTime() {
        return endTime;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("endTime")
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    /**
     * Failed is the number of times this job failed.
     */
    @JsonProperty("failed")
    public Integer getFailed() {
        return failed;
    }

    /**
     * Failed is the number of times this job failed.
     */
    @JsonProperty("failed")
    public void setFailed(Integer failed) {
        this.failed = failed;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobDeploymentStatus")
    public String getJobDeploymentStatus() {
        return jobDeploymentStatus;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobDeploymentStatus")
    public void setJobDeploymentStatus(String jobDeploymentStatus) {
        this.jobDeploymentStatus = jobDeploymentStatus;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobId")
    public String getJobId() {
        return jobId;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobId")
    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobStatus")
    public String getJobStatus() {
        return jobStatus;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobStatus")
    public void setJobStatus(String jobStatus) {
        this.jobStatus = jobStatus;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobStatusCheckFailureStartTime")
    public String getJobStatusCheckFailureStartTime() {
        return jobStatusCheckFailureStartTime;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("jobStatusCheckFailureStartTime")
    public void setJobStatusCheckFailureStartTime(String jobStatusCheckFailureStartTime) {
        this.jobStatusCheckFailureStartTime = jobStatusCheckFailureStartTime;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("message")
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * observedGeneration is the most recent generation observed for this RayJob. It corresponds to the RayJob's generation, which is updated on mutation by the API Server.
     */
    @JsonProperty("observedGeneration")
    public Long getObservedGeneration() {
        return observedGeneration;
    }

    /**
     * observedGeneration is the most recent generation observed for this RayJob. It corresponds to the RayJob's generation, which is updated on mutation by the API Server.
     */
    @JsonProperty("observedGeneration")
    public void setObservedGeneration(Long observedGeneration) {
        this.observedGeneration = observedGeneration;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("rayClusterName")
    public String getRayClusterName() {
        return rayClusterName;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("rayClusterName")
    public void setRayClusterName(String rayClusterName) {
        this.rayClusterName = rayClusterName;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("rayClusterStatus")
    public RayClusterStatus getRayClusterStatus() {
        return rayClusterStatus;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("rayClusterStatus")
    public void setRayClusterStatus(RayClusterStatus rayClusterStatus) {
        this.rayClusterStatus = rayClusterStatus;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("rayJobInfo")
    public RayJobStatusInfo getRayJobInfo() {
        return rayJobInfo;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("rayJobInfo")
    public void setRayJobInfo(RayJobStatusInfo rayJobInfo) {
        this.rayJobInfo = rayJobInfo;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("reason")
    public String getReason() {
        return reason;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("reason")
    public void setReason(String reason) {
        this.reason = reason;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("startTime")
    public String getStartTime() {
        return startTime;
    }

    /**
     * RayJobStatus defines the observed state of RayJob
     */
    @JsonProperty("startTime")
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    /**
     * Succeeded is the number of times this job succeeded.
     */
    @JsonProperty("succeeded")
    public Integer getSucceeded() {
        return succeeded;
    }

    /**
     * Succeeded is the number of times this job succeeded.
     */
    @JsonProperty("succeeded")
    public void setSucceeded(Integer succeeded) {
        this.succeeded = succeeded;
    }

    @JsonIgnore
    public RayJobStatusBuilder edit() {
        return new RayJobStatusBuilder(this);
    }

    @JsonIgnore
    public RayJobStatusBuilder toBuilder() {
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
