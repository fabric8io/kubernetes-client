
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
 * DeletionCondition specifies the trigger conditions for a deletion action. Exactly one of JobStatus or JobDeploymentStatus must be specified:<br><p>   - JobStatus (application-level): Match the Ray job execution status.<br><p>   - JobDeploymentStatus (infrastructure-level): Match the RayJob deployment lifecycle status. This is particularly useful for cleaning up resources when Ray jobs fail to be submitted.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "jobDeploymentStatus",
    "jobStatus",
    "ttlSeconds"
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
public class DeletionCondition implements Editable<DeletionConditionBuilder>, KubernetesResource
{

    @JsonProperty("jobDeploymentStatus")
    private String jobDeploymentStatus;
    @JsonProperty("jobStatus")
    private String jobStatus;
    @JsonProperty("ttlSeconds")
    private Integer ttlSeconds;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public DeletionCondition() {
    }

    public DeletionCondition(String jobDeploymentStatus, String jobStatus, Integer ttlSeconds) {
        super();
        this.jobDeploymentStatus = jobDeploymentStatus;
        this.jobStatus = jobStatus;
        this.ttlSeconds = ttlSeconds;
    }

    /**
     * JobDeploymentStatus is the terminal status of the RayJob deployment that triggers this condition. For the initial implementation, only "Failed" is supported.
     */
    @JsonProperty("jobDeploymentStatus")
    public String getJobDeploymentStatus() {
        return jobDeploymentStatus;
    }

    /**
     * JobDeploymentStatus is the terminal status of the RayJob deployment that triggers this condition. For the initial implementation, only "Failed" is supported.
     */
    @JsonProperty("jobDeploymentStatus")
    public void setJobDeploymentStatus(String jobDeploymentStatus) {
        this.jobDeploymentStatus = jobDeploymentStatus;
    }

    /**
     * JobStatus is the terminal status of the RayJob that triggers this condition. For the initial implementation, only "SUCCEEDED" and "FAILED" are supported.
     */
    @JsonProperty("jobStatus")
    public String getJobStatus() {
        return jobStatus;
    }

    /**
     * JobStatus is the terminal status of the RayJob that triggers this condition. For the initial implementation, only "SUCCEEDED" and "FAILED" are supported.
     */
    @JsonProperty("jobStatus")
    public void setJobStatus(String jobStatus) {
        this.jobStatus = jobStatus;
    }

    /**
     * TTLSeconds is the time in seconds from when the JobStatus or JobDeploymentStatus reaches the specified terminal state to when this deletion action should be triggered. The value must be a non-negative integer.
     */
    @JsonProperty("ttlSeconds")
    public Integer getTtlSeconds() {
        return ttlSeconds;
    }

    /**
     * TTLSeconds is the time in seconds from when the JobStatus or JobDeploymentStatus reaches the specified terminal state to when this deletion action should be triggered. The value must be a non-negative integer.
     */
    @JsonProperty("ttlSeconds")
    public void setTtlSeconds(Integer ttlSeconds) {
        this.ttlSeconds = ttlSeconds;
    }

    @JsonIgnore
    public DeletionConditionBuilder edit() {
        return new DeletionConditionBuilder(this);
    }

    @JsonIgnore
    public DeletionConditionBuilder toBuilder() {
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
