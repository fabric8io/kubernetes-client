
package io.fabric8.kubernetes.api.model.resource.v1alpha3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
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
 * ShareableSummaryStatus reports aggregate capacity for a pool that contains devices with AllowMultipleAllocations.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "capacity",
    "fullyAvailableDevices",
    "partiallyAvailableDevices"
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
public class ShareableSummaryStatus implements Editable<ShareableSummaryStatusBuilder>, KubernetesResource
{

    @JsonProperty("capacity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<ShareableCapacityStatus> capacity = new ArrayList<>();
    @JsonProperty("fullyAvailableDevices")
    private Integer fullyAvailableDevices;
    @JsonProperty("partiallyAvailableDevices")
    private Integer partiallyAvailableDevices;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public ShareableSummaryStatus() {
    }

    public ShareableSummaryStatus(List<ShareableCapacityStatus> capacity, Integer fullyAvailableDevices, Integer partiallyAvailableDevices) {
        super();
        this.capacity = capacity;
        this.fullyAvailableDevices = fullyAvailableDevices;
        this.partiallyAvailableDevices = partiallyAvailableDevices;
    }

    /**
     * capacity reports aggregate total, consumed, and available amounts per shareable capacity key across the pool.
     */
    @JsonProperty("capacity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<ShareableCapacityStatus> getCapacity() {
        return capacity;
    }

    /**
     * capacity reports aggregate total, consumed, and available amounts per shareable capacity key across the pool.
     */
    @JsonProperty("capacity")
    public void setCapacity(List<ShareableCapacityStatus> capacity) {
        this.capacity = capacity;
    }

    /**
     * fullyAvailableDevices is the number of shareable devices with no allocation other than for admin access.
     */
    @JsonProperty("fullyAvailableDevices")
    public Integer getFullyAvailableDevices() {
        return fullyAvailableDevices;
    }

    /**
     * fullyAvailableDevices is the number of shareable devices with no allocation other than for admin access.
     */
    @JsonProperty("fullyAvailableDevices")
    public void setFullyAvailableDevices(Integer fullyAvailableDevices) {
        this.fullyAvailableDevices = fullyAvailableDevices;
    }

    /**
     * partiallyAvailableDevices is the number of shareable devices with at least one allocation other than for admin access, regardless of remaining capacity.
     */
    @JsonProperty("partiallyAvailableDevices")
    public Integer getPartiallyAvailableDevices() {
        return partiallyAvailableDevices;
    }

    /**
     * partiallyAvailableDevices is the number of shareable devices with at least one allocation other than for admin access, regardless of remaining capacity.
     */
    @JsonProperty("partiallyAvailableDevices")
    public void setPartiallyAvailableDevices(Integer partiallyAvailableDevices) {
        this.partiallyAvailableDevices = partiallyAvailableDevices;
    }

    @JsonIgnore
    public ShareableSummaryStatusBuilder edit() {
        return new ShareableSummaryStatusBuilder(this);
    }

    @JsonIgnore
    public ShareableSummaryStatusBuilder toBuilder() {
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
