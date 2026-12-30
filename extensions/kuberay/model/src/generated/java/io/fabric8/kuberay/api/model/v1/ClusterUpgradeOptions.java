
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
 * These options are currently only supported for the IncrementalUpgrade type.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "gatewayClassName",
    "gatewayRef",
    "intervalSeconds",
    "maxSurgePercent",
    "stepSizePercent"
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
public class ClusterUpgradeOptions implements Editable<ClusterUpgradeOptionsBuilder>, KubernetesResource
{

    @JsonProperty("gatewayClassName")
    private String gatewayClassName;
    @JsonProperty("gatewayRef")
    private GatewayReference gatewayRef;
    @JsonProperty("intervalSeconds")
    private Integer intervalSeconds;
    @JsonProperty("maxSurgePercent")
    private Integer maxSurgePercent;
    @JsonProperty("stepSizePercent")
    private Integer stepSizePercent;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public ClusterUpgradeOptions() {
    }

    public ClusterUpgradeOptions(String gatewayClassName, GatewayReference gatewayRef, Integer intervalSeconds, Integer maxSurgePercent, Integer stepSizePercent) {
        super();
        this.gatewayClassName = gatewayClassName;
        this.gatewayRef = gatewayRef;
        this.intervalSeconds = intervalSeconds;
        this.maxSurgePercent = maxSurgePercent;
        this.stepSizePercent = stepSizePercent;
    }

    /**
     * The name of the Gateway Class installed by the Kubernetes Cluster admin. Exactly one of GatewayClassName or GatewayRef must be set.
     */
    @JsonProperty("gatewayClassName")
    public String getGatewayClassName() {
        return gatewayClassName;
    }

    /**
     * The name of the Gateway Class installed by the Kubernetes Cluster admin. Exactly one of GatewayClassName or GatewayRef must be set.
     */
    @JsonProperty("gatewayClassName")
    public void setGatewayClassName(String gatewayClassName) {
        this.gatewayClassName = gatewayClassName;
    }

    /**
     * These options are currently only supported for the IncrementalUpgrade type.
     */
    @JsonProperty("gatewayRef")
    public GatewayReference getGatewayRef() {
        return gatewayRef;
    }

    /**
     * These options are currently only supported for the IncrementalUpgrade type.
     */
    @JsonProperty("gatewayRef")
    public void setGatewayRef(GatewayReference gatewayRef) {
        this.gatewayRef = gatewayRef;
    }

    /**
     * The interval in seconds between transferring StepSize traffic from the old to new RayCluster.
     */
    @JsonProperty("intervalSeconds")
    public Integer getIntervalSeconds() {
        return intervalSeconds;
    }

    /**
     * The interval in seconds between transferring StepSize traffic from the old to new RayCluster.
     */
    @JsonProperty("intervalSeconds")
    public void setIntervalSeconds(Integer intervalSeconds) {
        this.intervalSeconds = intervalSeconds;
    }

    /**
     * The capacity of serve requests the upgraded cluster should scale to handle each interval. Defaults to 100%.
     */
    @JsonProperty("maxSurgePercent")
    public Integer getMaxSurgePercent() {
        return maxSurgePercent;
    }

    /**
     * The capacity of serve requests the upgraded cluster should scale to handle each interval. Defaults to 100%.
     */
    @JsonProperty("maxSurgePercent")
    public void setMaxSurgePercent(Integer maxSurgePercent) {
        this.maxSurgePercent = maxSurgePercent;
    }

    /**
     * The percentage of traffic to switch to the upgraded RayCluster at a set interval after scaling by MaxSurgePercent. StepSizePercent must be less than or equal to MaxSurgePercent.
     */
    @JsonProperty("stepSizePercent")
    public Integer getStepSizePercent() {
        return stepSizePercent;
    }

    /**
     * The percentage of traffic to switch to the upgraded RayCluster at a set interval after scaling by MaxSurgePercent. StepSizePercent must be less than or equal to MaxSurgePercent.
     */
    @JsonProperty("stepSizePercent")
    public void setStepSizePercent(Integer stepSizePercent) {
        this.stepSizePercent = stepSizePercent;
    }

    @JsonIgnore
    public ClusterUpgradeOptionsBuilder edit() {
        return new ClusterUpgradeOptionsBuilder(this);
    }

    @JsonIgnore
    public ClusterUpgradeOptionsBuilder toBuilder() {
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
