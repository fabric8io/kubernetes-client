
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

@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "applicationStatuses",
    "lastTrafficMigratedTime",
    "rayClusterName",
    "rayClusterStatus",
    "targetCapacity",
    "trafficRoutedPercent"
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
public class RayServiceStatus implements Editable<RayServiceStatusBuilder>, KubernetesResource
{

    @JsonProperty("applicationStatuses")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, AppStatus> applicationStatuses = new LinkedHashMap<>();
    @JsonProperty("lastTrafficMigratedTime")
    private String lastTrafficMigratedTime;
    @JsonProperty("rayClusterName")
    private String rayClusterName;
    @JsonProperty("rayClusterStatus")
    private RayClusterStatus rayClusterStatus;
    @JsonProperty("targetCapacity")
    private Integer targetCapacity;
    @JsonProperty("trafficRoutedPercent")
    private Integer trafficRoutedPercent;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayServiceStatus() {
    }

    public RayServiceStatus(Map<String, AppStatus> applicationStatuses, String lastTrafficMigratedTime, String rayClusterName, RayClusterStatus rayClusterStatus, Integer targetCapacity, Integer trafficRoutedPercent) {
        super();
        this.applicationStatuses = applicationStatuses;
        this.lastTrafficMigratedTime = lastTrafficMigratedTime;
        this.rayClusterName = rayClusterName;
        this.rayClusterStatus = rayClusterStatus;
        this.targetCapacity = targetCapacity;
        this.trafficRoutedPercent = trafficRoutedPercent;
    }

    /**
     * Important: Run "make" to regenerate code after modifying this file
     */
    @JsonProperty("applicationStatuses")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, AppStatus> getApplicationStatuses() {
        return applicationStatuses;
    }

    /**
     * Important: Run "make" to regenerate code after modifying this file
     */
    @JsonProperty("applicationStatuses")
    public void setApplicationStatuses(Map<String, AppStatus> applicationStatuses) {
        this.applicationStatuses = applicationStatuses;
    }

    @JsonProperty("lastTrafficMigratedTime")
    public String getLastTrafficMigratedTime() {
        return lastTrafficMigratedTime;
    }

    @JsonProperty("lastTrafficMigratedTime")
    public void setLastTrafficMigratedTime(String lastTrafficMigratedTime) {
        this.lastTrafficMigratedTime = lastTrafficMigratedTime;
    }

    @JsonProperty("rayClusterName")
    public String getRayClusterName() {
        return rayClusterName;
    }

    @JsonProperty("rayClusterName")
    public void setRayClusterName(String rayClusterName) {
        this.rayClusterName = rayClusterName;
    }

    @JsonProperty("rayClusterStatus")
    public RayClusterStatus getRayClusterStatus() {
        return rayClusterStatus;
    }

    @JsonProperty("rayClusterStatus")
    public void setRayClusterStatus(RayClusterStatus rayClusterStatus) {
        this.rayClusterStatus = rayClusterStatus;
    }

    /**
     * TargetCapacity is the `target_capacity` percentage for all Serve replicas across the cluster for this RayService. The `num_replicas`, `min_replicas`, `max_replicas`, and `initial_replicas` for each deployment will be scaled by this percentage."
     */
    @JsonProperty("targetCapacity")
    public Integer getTargetCapacity() {
        return targetCapacity;
    }

    /**
     * TargetCapacity is the `target_capacity` percentage for all Serve replicas across the cluster for this RayService. The `num_replicas`, `min_replicas`, `max_replicas`, and `initial_replicas` for each deployment will be scaled by this percentage."
     */
    @JsonProperty("targetCapacity")
    public void setTargetCapacity(Integer targetCapacity) {
        this.targetCapacity = targetCapacity;
    }

    /**
     * TrafficRoutedPercent is the percentage of traffic that is routed to the Serve service for this RayService. TrafficRoutedPercent is updated to reflect the weight on the HTTPRoute created for this RayService during incremental upgrades to a new cluster.
     */
    @JsonProperty("trafficRoutedPercent")
    public Integer getTrafficRoutedPercent() {
        return trafficRoutedPercent;
    }

    /**
     * TrafficRoutedPercent is the percentage of traffic that is routed to the Serve service for this RayService. TrafficRoutedPercent is updated to reflect the weight on the HTTPRoute created for this RayService during incremental upgrades to a new cluster.
     */
    @JsonProperty("trafficRoutedPercent")
    public void setTrafficRoutedPercent(Integer trafficRoutedPercent) {
        this.trafficRoutedPercent = trafficRoutedPercent;
    }

    @JsonIgnore
    public RayServiceStatusBuilder edit() {
        return new RayServiceStatusBuilder(this);
    }

    @JsonIgnore
    public RayServiceStatusBuilder toBuilder() {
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
