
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
 * ActivePassiveHeadOptions configures active-passive head high availability for the GCS via leader election.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "enabled",
    "leaseDurationSeconds",
    "renewDeadlineSeconds",
    "retryPeriodSeconds"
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
public class ActivePassiveHeadOptions implements Editable<ActivePassiveHeadOptionsBuilder>, KubernetesResource
{

    @JsonProperty("enabled")
    private Boolean enabled;
    @JsonProperty("leaseDurationSeconds")
    private Integer leaseDurationSeconds;
    @JsonProperty("renewDeadlineSeconds")
    private Integer renewDeadlineSeconds;
    @JsonProperty("retryPeriodSeconds")
    private Integer retryPeriodSeconds;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public ActivePassiveHeadOptions() {
    }

    public ActivePassiveHeadOptions(Boolean enabled, Integer leaseDurationSeconds, Integer renewDeadlineSeconds, Integer retryPeriodSeconds) {
        super();
        this.enabled = enabled;
        this.leaseDurationSeconds = leaseDurationSeconds;
        this.renewDeadlineSeconds = renewDeadlineSeconds;
        this.retryPeriodSeconds = retryPeriodSeconds;
    }

    /**
     * Enabled turns on active-passive head HA for the RayCluster. When true, KubeRay provisions a standby head Pod. Defaults to false.
     */
    @JsonProperty("enabled")
    public Boolean getEnabled() {
        return enabled;
    }

    /**
     * Enabled turns on active-passive head HA for the RayCluster. When true, KubeRay provisions a standby head Pod. Defaults to false.
     */
    @JsonProperty("enabled")
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    /**
     * LeaseDurationSeconds is the duration that non-leader candidates wait before forcing leadership acquisition.
     */
    @JsonProperty("leaseDurationSeconds")
    public Integer getLeaseDurationSeconds() {
        return leaseDurationSeconds;
    }

    /**
     * LeaseDurationSeconds is the duration that non-leader candidates wait before forcing leadership acquisition.
     */
    @JsonProperty("leaseDurationSeconds")
    public void setLeaseDurationSeconds(Integer leaseDurationSeconds) {
        this.leaseDurationSeconds = leaseDurationSeconds;
    }

    /**
     * RenewDeadlineSeconds is the acting leader's bounded deadline for executing consecutive renewal sequences.
     */
    @JsonProperty("renewDeadlineSeconds")
    public Integer getRenewDeadlineSeconds() {
        return renewDeadlineSeconds;
    }

    /**
     * RenewDeadlineSeconds is the acting leader's bounded deadline for executing consecutive renewal sequences.
     */
    @JsonProperty("renewDeadlineSeconds")
    public void setRenewDeadlineSeconds(Integer renewDeadlineSeconds) {
        this.renewDeadlineSeconds = renewDeadlineSeconds;
    }

    /**
     * RetryPeriodSeconds is the duration clients wait between sequential resource acquisition attempts.
     */
    @JsonProperty("retryPeriodSeconds")
    public Integer getRetryPeriodSeconds() {
        return retryPeriodSeconds;
    }

    /**
     * RetryPeriodSeconds is the duration clients wait between sequential resource acquisition attempts.
     */
    @JsonProperty("retryPeriodSeconds")
    public void setRetryPeriodSeconds(Integer retryPeriodSeconds) {
        this.retryPeriodSeconds = retryPeriodSeconds;
    }

    @JsonIgnore
    public ActivePassiveHeadOptionsBuilder edit() {
        return new ActivePassiveHeadOptionsBuilder(this);
    }

    @JsonIgnore
    public ActivePassiveHeadOptionsBuilder toBuilder() {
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
