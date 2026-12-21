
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
 * ExtraNodeAllocatableResource describes node allocatable resources that are added to the resources of a pod or of one of its containers.<br><p> <br><p> A list that is not empty must satisfy:<br><p>   - It has exactly one pod entry (empty containerName).<br><p>   - Each container entry names an init or regular container.<br><p>   - No two entries have the same containerName.<br><p>   - In each entry, requests must not exceed limits for the resources that have both.<br><p>   - The sum of the requests of the regular and sidecar container entries must not exceed the<br><p>     pod entry's requests.<br><p>   - The limits of each regular and sidecar container entry must not exceed the pod entry's limits<br><p>     for the resources that the pod entry limits.<br><p> <br><p> Non-restartable init container entries are not checked against the pod entry, because the spec of the containers that run after them may already cover them.<br><p> <br><p> For DRA, the scheduler fills the entries from the `nodeAllocatableResources` of the devices allocated to the pod's claims:<br><p>   - Each container entry, summed over the devices that the container uses:<br><p>     `overhead.perContainer` in requests, and `mapping` + `overhead.perPod` +<br><p>     `overhead.perContainer` in limits.<br><p>   - The pod entry: `mapping` + `overhead.perPod`, summed over all devices, plus what the<br><p>     container entries' requests add to the peak of the spec requests and limits.<br><p> <br><p> A container can use all the resources of its devices, while the pod entry caps the extra resources that the containers use together.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "containerName",
    "limits",
    "requests"
})
@ToString
@EqualsAndHashCode
@Accessors(prefix = {
    "_",
    ""
})
@Buildable(editableEnabled = false, validationEnabled = false, generateBuilderPackage = false, lazyCollectionInitEnabled = false, builderPackage = "io.fabric8.kubernetes.api.builder")
@Generated("io.fabric8.kubernetes.schema.generator.model.ModelGenerator")
public class ExtraNodeAllocatableResource implements Editable<ExtraNodeAllocatableResourceBuilder>, KubernetesResource
{

    @JsonProperty("containerName")
    private String containerName;
    @JsonProperty("limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Quantity> limits = new LinkedHashMap<>();
    @JsonProperty("requests")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Quantity> requests = new LinkedHashMap<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public ExtraNodeAllocatableResource() {
    }

    public ExtraNodeAllocatableResource(String containerName, Map<String, Quantity> limits, Map<String, Quantity> requests) {
        super();
        this.containerName = containerName;
        this.limits = limits;
        this.requests = requests;
    }

    /**
     * containerName is the name of the init or regular container that these resources are added to. An empty name marks the pod entry, whose requests and limits apply to the entire pod.
     */
    @JsonProperty("containerName")
    public String getContainerName() {
        return containerName;
    }

    /**
     * containerName is the name of the init or regular container that these resources are added to. An empty name marks the pod entry, whose requests and limits apply to the entire pod.
     */
    @JsonProperty("containerName")
    public void setContainerName(String containerName) {
        this.containerName = containerName;
    }

    /**
     * limits are added to the limits of the pod or container, as described in containerName. The kubelet applies them as follows: - Pod cgroup: the limits of the pod entry are added to the aggregate of the containers' spec<br><p>   limits when they are set, unless the pod level resources (`spec.resources`) set the resource.<br><p>   That value is then used as is and must already include the extra resources.<br><p> - Container cgroup: the limits of the container entry are added to the container's spec limits.<br><p>   For cpu and memory only when the container spec sets a limit; for hugepages also when it does<br><p>   not, unless the pod level resources (`spec.resources`) set a hugepages limit.<br><p> - Ephemeral-storage is not enforced through cgroups. The limits are added to the container's<br><p>   and the pod's limits that kubelet eviction uses, when the spec sets one.
     */
    @JsonProperty("limits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, Quantity> getLimits() {
        return limits;
    }

    /**
     * limits are added to the limits of the pod or container, as described in containerName. The kubelet applies them as follows: - Pod cgroup: the limits of the pod entry are added to the aggregate of the containers' spec<br><p>   limits when they are set, unless the pod level resources (`spec.resources`) set the resource.<br><p>   That value is then used as is and must already include the extra resources.<br><p> - Container cgroup: the limits of the container entry are added to the container's spec limits.<br><p>   For cpu and memory only when the container spec sets a limit; for hugepages also when it does<br><p>   not, unless the pod level resources (`spec.resources`) set a hugepages limit.<br><p> - Ephemeral-storage is not enforced through cgroups. The limits are added to the container's<br><p>   and the pod's limits that kubelet eviction uses, when the spec sets one.
     */
    @JsonProperty("limits")
    public void setLimits(Map<String, Quantity> limits) {
        this.limits = limits;
    }

    /**
     * requests are added to the requests of the pod or container, as described in containerName. A resource that is missing from requests counts as zero; it is not defaulted from limits. The kubelet applies them as follows: - Pod cgroup: the requests of the pod entry are added to the aggregate of the containers'<br><p>   spec requests, unless the pod level resources (`spec.resources`) set the resource. That value<br><p>   is then used as is and must already include the extra resources.<br><p> - Container cgroup: the requests of the container entry are added to the container's spec<br><p>   requests.
     */
    @JsonProperty("requests")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, Quantity> getRequests() {
        return requests;
    }

    /**
     * requests are added to the requests of the pod or container, as described in containerName. A resource that is missing from requests counts as zero; it is not defaulted from limits. The kubelet applies them as follows: - Pod cgroup: the requests of the pod entry are added to the aggregate of the containers'<br><p>   spec requests, unless the pod level resources (`spec.resources`) set the resource. That value<br><p>   is then used as is and must already include the extra resources.<br><p> - Container cgroup: the requests of the container entry are added to the container's spec<br><p>   requests.
     */
    @JsonProperty("requests")
    public void setRequests(Map<String, Quantity> requests) {
        this.requests = requests;
    }

    @JsonIgnore
    public ExtraNodeAllocatableResourceBuilder edit() {
        return new ExtraNodeAllocatableResourceBuilder(this);
    }

    @JsonIgnore
    public ExtraNodeAllocatableResourceBuilder toBuilder() {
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
