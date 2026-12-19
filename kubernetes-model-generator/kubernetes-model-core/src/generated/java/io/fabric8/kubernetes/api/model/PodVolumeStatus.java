
package io.fabric8.kubernetes.api.model;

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
import io.sundr.builder.annotations.Buildable;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * PodVolumeStatus represents the status of an individual volume used by a pod.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "healthStatus",
    "hostPhase",
    "name"
})
@ToString
@EqualsAndHashCode
@Accessors(prefix = {
    "_",
    ""
})
@Buildable(editableEnabled = false, validationEnabled = false, generateBuilderPackage = false, lazyCollectionInitEnabled = false, builderPackage = "io.fabric8.kubernetes.api.builder")
@Generated("io.fabric8.kubernetes.schema.generator.model.ModelGenerator")
public class PodVolumeStatus implements Editable<PodVolumeStatusBuilder>, KubernetesResource
{

    @JsonProperty("healthStatus")
    private VolumeHealthStatus healthStatus;
    @JsonProperty("hostPhase")
    private String hostPhase;
    @JsonProperty("name")
    private String name;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public PodVolumeStatus() {
    }

    public PodVolumeStatus(VolumeHealthStatus healthStatus, String hostPhase, String name) {
        super();
        this.healthStatus = healthStatus;
        this.hostPhase = hostPhase;
        this.name = name;
    }

    /**
     * PodVolumeStatus represents the status of an individual volume used by a pod.
     */
    @JsonProperty("healthStatus")
    public VolumeHealthStatus getHealthStatus() {
        return healthStatus;
    }

    /**
     * PodVolumeStatus represents the status of an individual volume used by a pod.
     */
    @JsonProperty("healthStatus")
    public void setHealthStatus(VolumeHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
    }

    /**
     * hostPhase represents the host-level preparation phase of the volume: Pending, HostMounted, Unmounting. Currently populated only for node-local ephemeral volume types supported for dynamic updates (configMap, secret, projected, emptyDir, and image). This is an alpha field and requires enabling the DynamicNodeLocalEphemeralVolumes feature gate.
     */
    @JsonProperty("hostPhase")
    public String getHostPhase() {
        return hostPhase;
    }

    /**
     * hostPhase represents the host-level preparation phase of the volume: Pending, HostMounted, Unmounting. Currently populated only for node-local ephemeral volume types supported for dynamic updates (configMap, secret, projected, emptyDir, and image). This is an alpha field and requires enabling the DynamicNodeLocalEphemeralVolumes feature gate.
     */
    @JsonProperty("hostPhase")
    public void setHostPhase(String hostPhase) {
        this.hostPhase = hostPhase;
    }

    /**
     * name matches an entry in pod.spec.volumes, or the name of a dynamically removed volume that is still unmounting on the node.
     */
    @JsonProperty("name")
    public String getName() {
        return name;
    }

    /**
     * name matches an entry in pod.spec.volumes, or the name of a dynamically removed volume that is still unmounting on the node.
     */
    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    @JsonIgnore
    public PodVolumeStatusBuilder edit() {
        return new PodVolumeStatusBuilder(this);
    }

    @JsonIgnore
    public PodVolumeStatusBuilder toBuilder() {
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
