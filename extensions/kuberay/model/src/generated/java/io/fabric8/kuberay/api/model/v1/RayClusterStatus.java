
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
import io.fabric8.kubernetes.api.model.Quantity;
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
 * RayClusterStatus defines the observed state of RayCluster
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "availableWorkerReplicas",
    "conditions",
    "desiredCPU",
    "desiredGPU",
    "desiredMemory",
    "desiredTPU",
    "desiredWorkerReplicas",
    "endpoints",
    "head",
    "lastUpdateTime",
    "maxWorkerReplicas",
    "minWorkerReplicas",
    "observedGeneration",
    "readyWorkerReplicas",
    "reason",
    "state",
    "stateTransitionTimes"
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
public class RayClusterStatus implements Editable<RayClusterStatusBuilder>, KubernetesResource
{

    @JsonProperty("availableWorkerReplicas")
    private Integer availableWorkerReplicas;
    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Condition> conditions = new ArrayList<>();
    @JsonProperty("desiredCPU")
    private Quantity desiredCPU;
    @JsonProperty("desiredGPU")
    private Quantity desiredGPU;
    @JsonProperty("desiredMemory")
    private Quantity desiredMemory;
    @JsonProperty("desiredTPU")
    private Quantity desiredTPU;
    @JsonProperty("desiredWorkerReplicas")
    private Integer desiredWorkerReplicas;
    @JsonProperty("endpoints")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> endpoints = new LinkedHashMap<>();
    @JsonProperty("head")
    private HeadInfo head;
    @JsonProperty("lastUpdateTime")
    private String lastUpdateTime;
    @JsonProperty("maxWorkerReplicas")
    private Integer maxWorkerReplicas;
    @JsonProperty("minWorkerReplicas")
    private Integer minWorkerReplicas;
    @JsonProperty("observedGeneration")
    private Long observedGeneration;
    @JsonProperty("readyWorkerReplicas")
    private Integer readyWorkerReplicas;
    @JsonProperty("reason")
    private String reason;
    @JsonProperty("state")
    private String state;
    @JsonProperty("stateTransitionTimes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> stateTransitionTimes = new LinkedHashMap<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayClusterStatus() {
    }

    public RayClusterStatus(Integer availableWorkerReplicas, List<Condition> conditions, Quantity desiredCPU, Quantity desiredGPU, Quantity desiredMemory, Quantity desiredTPU, Integer desiredWorkerReplicas, Map<String, String> endpoints, HeadInfo head, String lastUpdateTime, Integer maxWorkerReplicas, Integer minWorkerReplicas, Long observedGeneration, Integer readyWorkerReplicas, String reason, String state, Map<String, String> stateTransitionTimes) {
        super();
        this.availableWorkerReplicas = availableWorkerReplicas;
        this.conditions = conditions;
        this.desiredCPU = desiredCPU;
        this.desiredGPU = desiredGPU;
        this.desiredMemory = desiredMemory;
        this.desiredTPU = desiredTPU;
        this.desiredWorkerReplicas = desiredWorkerReplicas;
        this.endpoints = endpoints;
        this.head = head;
        this.lastUpdateTime = lastUpdateTime;
        this.maxWorkerReplicas = maxWorkerReplicas;
        this.minWorkerReplicas = minWorkerReplicas;
        this.observedGeneration = observedGeneration;
        this.readyWorkerReplicas = readyWorkerReplicas;
        this.reason = reason;
        this.state = state;
        this.stateTransitionTimes = stateTransitionTimes;
    }

    /**
     * AvailableWorkerReplicas indicates how many worker pods are currently available (i.e., running). It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("availableWorkerReplicas")
    public Integer getAvailableWorkerReplicas() {
        return availableWorkerReplicas;
    }

    /**
     * AvailableWorkerReplicas indicates how many worker pods are currently available (i.e., running). It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("availableWorkerReplicas")
    public void setAvailableWorkerReplicas(Integer availableWorkerReplicas) {
        this.availableWorkerReplicas = availableWorkerReplicas;
    }

    /**
     * Represents the latest available observations of a RayCluster's current state.
     */
    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<Condition> getConditions() {
        return conditions;
    }

    /**
     * Represents the latest available observations of a RayCluster's current state.
     */
    @JsonProperty("conditions")
    public void setConditions(List<Condition> conditions) {
        this.conditions = conditions;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredCPU")
    public Quantity getDesiredCPU() {
        return desiredCPU;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredCPU")
    public void setDesiredCPU(Quantity desiredCPU) {
        this.desiredCPU = desiredCPU;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredGPU")
    public Quantity getDesiredGPU() {
        return desiredGPU;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredGPU")
    public void setDesiredGPU(Quantity desiredGPU) {
        this.desiredGPU = desiredGPU;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredMemory")
    public Quantity getDesiredMemory() {
        return desiredMemory;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredMemory")
    public void setDesiredMemory(Quantity desiredMemory) {
        this.desiredMemory = desiredMemory;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredTPU")
    public Quantity getDesiredTPU() {
        return desiredTPU;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("desiredTPU")
    public void setDesiredTPU(Quantity desiredTPU) {
        this.desiredTPU = desiredTPU;
    }

    /**
     * DesiredWorkerReplicas indicates the desired total number of worker Pods at the cluster level, calculated as the sum of `replicas &#42; numOfHosts` for each worker group. It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("desiredWorkerReplicas")
    public Integer getDesiredWorkerReplicas() {
        return desiredWorkerReplicas;
    }

    /**
     * DesiredWorkerReplicas indicates the desired total number of worker Pods at the cluster level, calculated as the sum of `replicas &#42; numOfHosts` for each worker group. It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("desiredWorkerReplicas")
    public void setDesiredWorkerReplicas(Integer desiredWorkerReplicas) {
        this.desiredWorkerReplicas = desiredWorkerReplicas;
    }

    /**
     * Service Endpoints
     */
    @JsonProperty("endpoints")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getEndpoints() {
        return endpoints;
    }

    /**
     * Service Endpoints
     */
    @JsonProperty("endpoints")
    public void setEndpoints(Map<String, String> endpoints) {
        this.endpoints = endpoints;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("head")
    public HeadInfo getHead() {
        return head;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("head")
    public void setHead(HeadInfo head) {
        this.head = head;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("lastUpdateTime")
    public String getLastUpdateTime() {
        return lastUpdateTime;
    }

    /**
     * RayClusterStatus defines the observed state of RayCluster
     */
    @JsonProperty("lastUpdateTime")
    public void setLastUpdateTime(String lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    /**
     * MaxWorkerReplicas indicates the maximum number of worker pods across all worker groups, calculated as the sum of `maxReplicas &#42; numOfHosts` for each worker group. It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("maxWorkerReplicas")
    public Integer getMaxWorkerReplicas() {
        return maxWorkerReplicas;
    }

    /**
     * MaxWorkerReplicas indicates the maximum number of worker pods across all worker groups, calculated as the sum of `maxReplicas &#42; numOfHosts` for each worker group. It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("maxWorkerReplicas")
    public void setMaxWorkerReplicas(Integer maxWorkerReplicas) {
        this.maxWorkerReplicas = maxWorkerReplicas;
    }

    /**
     * MinWorkerReplicas indicates the minimum number of worker pods across all worker groups, calculated as the sum of `minReplicas &#42; numOfHosts` for each worker group. It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("minWorkerReplicas")
    public Integer getMinWorkerReplicas() {
        return minWorkerReplicas;
    }

    /**
     * MinWorkerReplicas indicates the minimum number of worker pods across all worker groups, calculated as the sum of `minReplicas &#42; numOfHosts` for each worker group. It is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("minWorkerReplicas")
    public void setMinWorkerReplicas(Integer minWorkerReplicas) {
        this.minWorkerReplicas = minWorkerReplicas;
    }

    /**
     * observedGeneration is the most recent generation observed for this RayCluster. It corresponds to the RayCluster's generation, which is updated on mutation by the API Server.
     */
    @JsonProperty("observedGeneration")
    public Long getObservedGeneration() {
        return observedGeneration;
    }

    /**
     * observedGeneration is the most recent generation observed for this RayCluster. It corresponds to the RayCluster's generation, which is updated on mutation by the API Server.
     */
    @JsonProperty("observedGeneration")
    public void setObservedGeneration(Long observedGeneration) {
        this.observedGeneration = observedGeneration;
    }

    /**
     * ReadyWorkerReplicas indicates the number of worker pods currently in the Ready state in the cluster. It actually reflects the number of Ready pods, although it is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("readyWorkerReplicas")
    public Integer getReadyWorkerReplicas() {
        return readyWorkerReplicas;
    }

    /**
     * ReadyWorkerReplicas indicates the number of worker pods currently in the Ready state in the cluster. It actually reflects the number of Ready pods, although it is named "replicas" to maintain backward compatibility.
     */
    @JsonProperty("readyWorkerReplicas")
    public void setReadyWorkerReplicas(Integer readyWorkerReplicas) {
        this.readyWorkerReplicas = readyWorkerReplicas;
    }

    /**
     * Reason provides more information about current State
     */
    @JsonProperty("reason")
    public String getReason() {
        return reason;
    }

    /**
     * Reason provides more information about current State
     */
    @JsonProperty("reason")
    public void setReason(String reason) {
        this.reason = reason;
    }

    /**
     * INSERT ADDITIONAL STATUS FIELD - define observed state of cluster Important: Run "make" to regenerate code after modifying this file Status reflects the status of the cluster<br><p> <br><p> Deprecated: the State field is replaced by the Conditions field.
     */
    @JsonProperty("state")
    public String getState() {
        return state;
    }

    /**
     * INSERT ADDITIONAL STATUS FIELD - define observed state of cluster Important: Run "make" to regenerate code after modifying this file Status reflects the status of the cluster<br><p> <br><p> Deprecated: the State field is replaced by the Conditions field.
     */
    @JsonProperty("state")
    public void setState(String state) {
        this.state = state;
    }

    /**
     * StateTransitionTimes indicates the time of the last state transition for each state.
     */
    @JsonProperty("stateTransitionTimes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getStateTransitionTimes() {
        return stateTransitionTimes;
    }

    /**
     * StateTransitionTimes indicates the time of the last state transition for each state.
     */
    @JsonProperty("stateTransitionTimes")
    public void setStateTransitionTimes(Map<String, String> stateTransitionTimes) {
        this.stateTransitionTimes = stateTransitionTimes;
    }

    @JsonIgnore
    public RayClusterStatusBuilder edit() {
        return new RayClusterStatusBuilder(this);
    }

    @JsonIgnore
    public RayClusterStatusBuilder toBuilder() {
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
