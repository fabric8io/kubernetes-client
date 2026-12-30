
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
 * WorkerGroupSpec are the specs for the worker pods
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "groupName",
    "idleTimeoutSeconds",
    "labelRefs",
    "labels",
    "maxReplicas",
    "minReplicas",
    "numOfHosts",
    "priority",
    "rayStartParams",
    "replicas",
    "resources",
    "scaleStrategy",
    "suspend",
    "template"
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
public class WorkerGroupSpec implements Editable<WorkerGroupSpecBuilder>, KubernetesResource
{

    @JsonProperty("groupName")
    private String groupName;
    @JsonProperty("idleTimeoutSeconds")
    private Integer idleTimeoutSeconds;
    @JsonProperty("labelRefs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<LabelRef> labelRefs = new ArrayList<>();
    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> labels = new LinkedHashMap<>();
    @JsonProperty("maxReplicas")
    private Integer maxReplicas;
    @JsonProperty("minReplicas")
    private Integer minReplicas;
    @JsonProperty("numOfHosts")
    private Integer numOfHosts;
    @JsonProperty("priority")
    private Integer priority;
    @JsonProperty("rayStartParams")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> rayStartParams = new LinkedHashMap<>();
    @JsonProperty("replicas")
    private Integer replicas;
    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> resources = new LinkedHashMap<>();
    @JsonProperty("scaleStrategy")
    private ScaleStrategy scaleStrategy;
    @JsonProperty("suspend")
    private Boolean suspend;
    @JsonProperty("template")
    private PodTemplateSpec template;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public WorkerGroupSpec() {
    }

    public WorkerGroupSpec(String groupName, Integer idleTimeoutSeconds, List<LabelRef> labelRefs, Map<String, String> labels, Integer maxReplicas, Integer minReplicas, Integer numOfHosts, Integer priority, Map<String, String> rayStartParams, Integer replicas, Map<String, String> resources, ScaleStrategy scaleStrategy, Boolean suspend, PodTemplateSpec template) {
        super();
        this.groupName = groupName;
        this.idleTimeoutSeconds = idleTimeoutSeconds;
        this.labelRefs = labelRefs;
        this.labels = labels;
        this.maxReplicas = maxReplicas;
        this.minReplicas = minReplicas;
        this.numOfHosts = numOfHosts;
        this.priority = priority;
        this.rayStartParams = rayStartParams;
        this.replicas = replicas;
        this.resources = resources;
        this.scaleStrategy = scaleStrategy;
        this.suspend = suspend;
        this.template = template;
    }

    /**
     * we can have multiple worker groups, we distinguish them by name
     */
    @JsonProperty("groupName")
    public String getGroupName() {
        return groupName;
    }

    /**
     * we can have multiple worker groups, we distinguish them by name
     */
    @JsonProperty("groupName")
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    /**
     * IdleTimeoutSeconds denotes the number of seconds to wait before the v2 autoscaler terminates an idle worker pod of this type. This value is only used with the Ray Autoscaler enabled and defaults to the value set by the AutoscalingConfig if not specified for this worker group.
     */
    @JsonProperty("idleTimeoutSeconds")
    public Integer getIdleTimeoutSeconds() {
        return idleTimeoutSeconds;
    }

    /**
     * IdleTimeoutSeconds denotes the number of seconds to wait before the v2 autoscaler terminates an idle worker pod of this type. This value is only used with the Ray Autoscaler enabled and defaults to the value set by the AutoscalingConfig if not specified for this worker group.
     */
    @JsonProperty("idleTimeoutSeconds")
    public void setIdleTimeoutSeconds(Integer idleTimeoutSeconds) {
        this.idleTimeoutSeconds = idleTimeoutSeconds;
    }

    /**
     * LabelRefs delivers labels of the node each worker pod is bound to as Ray node labels. This enables Ray scheduling based on node attributes, such as topology placement (e.g., rack, zone, or topology domain). Only allowlisted node labels can be delivered. Every referenced label must exist on the node or pod startup fails. Empty means no labels are delivered. Requires the `NodeLabelDelivery` feature gate and `ENABLE_WEBHOOKS` enabled on the operator, and Ray 2.45.0 or later (`--labels-file`).
     */
    @JsonProperty("labelRefs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<LabelRef> getLabelRefs() {
        return labelRefs;
    }

    /**
     * LabelRefs delivers labels of the node each worker pod is bound to as Ray node labels. This enables Ray scheduling based on node attributes, such as topology placement (e.g., rack, zone, or topology domain). Only allowlisted node labels can be delivered. Every referenced label must exist on the node or pod startup fails. Empty means no labels are delivered. Requires the `NodeLabelDelivery` feature gate and `ENABLE_WEBHOOKS` enabled on the operator, and Ray 2.45.0 or later (`--labels-file`).
     */
    @JsonProperty("labelRefs")
    public void setLabelRefs(List<LabelRef> labelRefs) {
        this.labelRefs = labelRefs;
    }

    /**
     * Labels specifies the Ray node labels for this worker group. These labels will also be added to the Pods of this worker group and override the `--labels` argument passed to `rayStartParams`.
     */
    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getLabels() {
        return labels;
    }

    /**
     * Labels specifies the Ray node labels for this worker group. These labels will also be added to the Pods of this worker group and override the `--labels` argument passed to `rayStartParams`.
     */
    @JsonProperty("labels")
    public void setLabels(Map<String, String> labels) {
        this.labels = labels;
    }

    /**
     * MaxReplicas denotes the maximum number of desired Pods for this worker group, and the default value is maxInt32.
     */
    @JsonProperty("maxReplicas")
    public Integer getMaxReplicas() {
        return maxReplicas;
    }

    /**
     * MaxReplicas denotes the maximum number of desired Pods for this worker group, and the default value is maxInt32.
     */
    @JsonProperty("maxReplicas")
    public void setMaxReplicas(Integer maxReplicas) {
        this.maxReplicas = maxReplicas;
    }

    /**
     * MinReplicas denotes the minimum number of desired Pods for this worker group.
     */
    @JsonProperty("minReplicas")
    public Integer getMinReplicas() {
        return minReplicas;
    }

    /**
     * MinReplicas denotes the minimum number of desired Pods for this worker group.
     */
    @JsonProperty("minReplicas")
    public void setMinReplicas(Integer minReplicas) {
        this.minReplicas = minReplicas;
    }

    /**
     * NumOfHosts denotes the number of hosts to create per replica. The default value is 1.
     */
    @JsonProperty("numOfHosts")
    public Integer getNumOfHosts() {
        return numOfHosts;
    }

    /**
     * NumOfHosts denotes the number of hosts to create per replica. The default value is 1.
     */
    @JsonProperty("numOfHosts")
    public void setNumOfHosts(Integer numOfHosts) {
        this.numOfHosts = numOfHosts;
    }

    /**
     * Priority influences which worker group the autoscaler prefers when multiple groups can satisfy the same resource demand. Higher priority groups are preferred for scale-up. Only honored by Ray Autoscaler v2 (Ray &gt;= 2.56).
     */
    @JsonProperty("priority")
    public Integer getPriority() {
        return priority;
    }

    /**
     * Priority influences which worker group the autoscaler prefers when multiple groups can satisfy the same resource demand. Higher priority groups are preferred for scale-up. Only honored by Ray Autoscaler v2 (Ray &gt;= 2.56).
     */
    @JsonProperty("priority")
    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    /**
     * RayStartParams are the params of the start command: address, object-store-memory, ...
     */
    @JsonProperty("rayStartParams")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getRayStartParams() {
        return rayStartParams;
    }

    /**
     * RayStartParams are the params of the start command: address, object-store-memory, ...
     */
    @JsonProperty("rayStartParams")
    public void setRayStartParams(Map<String, String> rayStartParams) {
        this.rayStartParams = rayStartParams;
    }

    /**
     * Replicas is the number of desired Pods for this worker group. See https://github.com/ray-project/kuberay/pull/1443 for more details about the reason for making this field optional.
     */
    @JsonProperty("replicas")
    public Integer getReplicas() {
        return replicas;
    }

    /**
     * Replicas is the number of desired Pods for this worker group. See https://github.com/ray-project/kuberay/pull/1443 for more details about the reason for making this field optional.
     */
    @JsonProperty("replicas")
    public void setReplicas(Integer replicas) {
        this.replicas = replicas;
    }

    /**
     * Resources specifies the resource quantities for this worker group. These values override the resources passed to `rayStartParams` for the group, but have no effect on the resources set at the K8s Pod container level.
     */
    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getResources() {
        return resources;
    }

    /**
     * Resources specifies the resource quantities for this worker group. These values override the resources passed to `rayStartParams` for the group, but have no effect on the resources set at the K8s Pod container level.
     */
    @JsonProperty("resources")
    public void setResources(Map<String, String> resources) {
        this.resources = resources;
    }

    /**
     * WorkerGroupSpec are the specs for the worker pods
     */
    @JsonProperty("scaleStrategy")
    public ScaleStrategy getScaleStrategy() {
        return scaleStrategy;
    }

    /**
     * WorkerGroupSpec are the specs for the worker pods
     */
    @JsonProperty("scaleStrategy")
    public void setScaleStrategy(ScaleStrategy scaleStrategy) {
        this.scaleStrategy = scaleStrategy;
    }

    /**
     * Suspend indicates whether a worker group should be suspended. A suspended worker group will have all pods deleted. This is not a user-facing API and is only used by RayJob DeletionStrategy.
     */
    @JsonProperty("suspend")
    public Boolean getSuspend() {
        return suspend;
    }

    /**
     * Suspend indicates whether a worker group should be suspended. A suspended worker group will have all pods deleted. This is not a user-facing API and is only used by RayJob DeletionStrategy.
     */
    @JsonProperty("suspend")
    public void setSuspend(Boolean suspend) {
        this.suspend = suspend;
    }

    /**
     * WorkerGroupSpec are the specs for the worker pods
     */
    @JsonProperty("template")
    public PodTemplateSpec getTemplate() {
        return template;
    }

    /**
     * WorkerGroupSpec are the specs for the worker pods
     */
    @JsonProperty("template")
    public void setTemplate(PodTemplateSpec template) {
        this.template = template;
    }

    @JsonIgnore
    public WorkerGroupSpecBuilder edit() {
        return new WorkerGroupSpecBuilder(this);
    }

    @JsonIgnore
    public WorkerGroupSpecBuilder toBuilder() {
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
