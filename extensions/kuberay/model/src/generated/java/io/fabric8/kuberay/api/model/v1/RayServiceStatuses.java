
package io.fabric8.kuberay.api.model.v1;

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
import io.fabric8.kubernetes.api.model.Condition;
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
 * RayServiceStatuses defines the observed state of RayService
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "activeServiceStatus",
    "conditions",
    "lastUpdateTime",
    "numServeEndpoints",
    "observedGeneration",
    "pendingServiceStatus",
    "serviceStatus"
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
public class RayServiceStatuses implements Editable<RayServiceStatusesBuilder>, KubernetesResource
{

    @JsonProperty("activeServiceStatus")
    private RayServiceStatus activeServiceStatus;
    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Condition> conditions = new ArrayList<>();
    @JsonProperty("lastUpdateTime")
    private String lastUpdateTime;
    @JsonProperty("numServeEndpoints")
    private Integer numServeEndpoints;
    @JsonProperty("observedGeneration")
    private Long observedGeneration;
    @JsonProperty("pendingServiceStatus")
    private RayServiceStatus pendingServiceStatus;
    @JsonProperty("serviceStatus")
    private String serviceStatus;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayServiceStatuses() {
    }

    public RayServiceStatuses(RayServiceStatus activeServiceStatus, List<Condition> conditions, String lastUpdateTime, Integer numServeEndpoints, Long observedGeneration, RayServiceStatus pendingServiceStatus, String serviceStatus) {
        super();
        this.activeServiceStatus = activeServiceStatus;
        this.conditions = conditions;
        this.lastUpdateTime = lastUpdateTime;
        this.numServeEndpoints = numServeEndpoints;
        this.observedGeneration = observedGeneration;
        this.pendingServiceStatus = pendingServiceStatus;
        this.serviceStatus = serviceStatus;
    }

    /**
     * RayServiceStatuses defines the observed state of RayService
     */
    @JsonProperty("activeServiceStatus")
    public RayServiceStatus getActiveServiceStatus() {
        return activeServiceStatus;
    }

    /**
     * RayServiceStatuses defines the observed state of RayService
     */
    @JsonProperty("activeServiceStatus")
    public void setActiveServiceStatus(RayServiceStatus activeServiceStatus) {
        this.activeServiceStatus = activeServiceStatus;
    }

    /**
     * Represents the latest available observations of a RayService's current state.
     */
    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<Condition> getConditions() {
        return conditions;
    }

    /**
     * Represents the latest available observations of a RayService's current state.
     */
    @JsonProperty("conditions")
    public void setConditions(List<Condition> conditions) {
        this.conditions = conditions;
    }

    /**
     * RayServiceStatuses defines the observed state of RayService
     */
    @JsonProperty("lastUpdateTime")
    public String getLastUpdateTime() {
        return lastUpdateTime;
    }

    /**
     * RayServiceStatuses defines the observed state of RayService
     */
    @JsonProperty("lastUpdateTime")
    public void setLastUpdateTime(String lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    /**
     * NumServeEndpoints indicates the number of Ray Pods that are actively serving or have been selected by the serve service. Ray Pods without a proxy actor or those that are unhealthy will not be counted.
     */
    @JsonProperty("numServeEndpoints")
    public Integer getNumServeEndpoints() {
        return numServeEndpoints;
    }

    /**
     * NumServeEndpoints indicates the number of Ray Pods that are actively serving or have been selected by the serve service. Ray Pods without a proxy actor or those that are unhealthy will not be counted.
     */
    @JsonProperty("numServeEndpoints")
    public void setNumServeEndpoints(Integer numServeEndpoints) {
        this.numServeEndpoints = numServeEndpoints;
    }

    /**
     * observedGeneration is the most recent generation observed for this RayService. It corresponds to the RayService's generation, which is updated on mutation by the API Server.
     */
    @JsonProperty("observedGeneration")
    public Long getObservedGeneration() {
        return observedGeneration;
    }

    /**
     * observedGeneration is the most recent generation observed for this RayService. It corresponds to the RayService's generation, which is updated on mutation by the API Server.
     */
    @JsonProperty("observedGeneration")
    public void setObservedGeneration(Long observedGeneration) {
        this.observedGeneration = observedGeneration;
    }

    /**
     * RayServiceStatuses defines the observed state of RayService
     */
    @JsonProperty("pendingServiceStatus")
    public RayServiceStatus getPendingServiceStatus() {
        return pendingServiceStatus;
    }

    /**
     * RayServiceStatuses defines the observed state of RayService
     */
    @JsonProperty("pendingServiceStatus")
    public void setPendingServiceStatus(RayServiceStatus pendingServiceStatus) {
        this.pendingServiceStatus = pendingServiceStatus;
    }

    /**
     * Deprecated: `ServiceStatus` is deprecated - use `Conditions` instead. `Running` means the RayService is ready to serve requests. An empty `ServiceStatus` means the RayService is not ready to serve requests. The definition of `ServiceStatus` is equivalent to the `RayServiceReady` condition.
     */
    @JsonProperty("serviceStatus")
    public String getServiceStatus() {
        return serviceStatus;
    }

    /**
     * Deprecated: `ServiceStatus` is deprecated - use `Conditions` instead. `Running` means the RayService is ready to serve requests. An empty `ServiceStatus` means the RayService is not ready to serve requests. The definition of `ServiceStatus` is equivalent to the `RayServiceReady` condition.
     */
    @JsonProperty("serviceStatus")
    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
    }

    @JsonIgnore
    public RayServiceStatusesBuilder edit() {
        return new RayServiceStatusesBuilder(this);
    }

    @JsonIgnore
    public RayServiceStatusesBuilder toBuilder() {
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
