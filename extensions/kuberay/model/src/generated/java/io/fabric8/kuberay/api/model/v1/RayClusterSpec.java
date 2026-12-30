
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
 * RayClusterSpec defines the desired state of RayCluster
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "authOptions",
    "autoscalerOptions",
    "enableInTreeAutoscaling",
    "gcsFaultToleranceOptions",
    "headGroupSpec",
    "headServiceAnnotations",
    "historyServerOptions",
    "idleSuspend",
    "idleTerminationOptions",
    "managedBy",
    "networkPolicy",
    "rayVersion",
    "suspend",
    "tlsOptions",
    "upgradeStrategy",
    "workerGroupSpecs"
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
public class RayClusterSpec implements Editable<RayClusterSpecBuilder>, KubernetesResource
{

    @JsonProperty("authOptions")
    private AuthOptions authOptions;
    @JsonProperty("autoscalerOptions")
    private AutoscalerOptions autoscalerOptions;
    @JsonProperty("enableInTreeAutoscaling")
    private Boolean enableInTreeAutoscaling;
    @JsonProperty("gcsFaultToleranceOptions")
    private GcsFaultToleranceOptions gcsFaultToleranceOptions;
    @JsonProperty("headGroupSpec")
    private HeadGroupSpec headGroupSpec;
    @JsonProperty("headServiceAnnotations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> headServiceAnnotations = new LinkedHashMap<>();
    @JsonProperty("historyServerOptions")
    private HistoryServerOptions historyServerOptions;
    @JsonProperty("idleSuspend")
    private Boolean idleSuspend;
    @JsonProperty("idleTerminationOptions")
    private IdleTerminationOptions idleTerminationOptions;
    @JsonProperty("managedBy")
    private String managedBy;
    @JsonProperty("networkPolicy")
    private NetworkPolicyConfig networkPolicy;
    @JsonProperty("rayVersion")
    private String rayVersion;
    @JsonProperty("suspend")
    private Boolean suspend;
    @JsonProperty("tlsOptions")
    private TLSOptions tlsOptions;
    @JsonProperty("upgradeStrategy")
    private RayClusterUpgradeStrategy upgradeStrategy;
    @JsonProperty("workerGroupSpecs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<WorkerGroupSpec> workerGroupSpecs = new ArrayList<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayClusterSpec() {
    }

    public RayClusterSpec(AuthOptions authOptions, AutoscalerOptions autoscalerOptions, Boolean enableInTreeAutoscaling, GcsFaultToleranceOptions gcsFaultToleranceOptions, HeadGroupSpec headGroupSpec, Map<String, String> headServiceAnnotations, HistoryServerOptions historyServerOptions, Boolean idleSuspend, IdleTerminationOptions idleTerminationOptions, String managedBy, NetworkPolicyConfig networkPolicy, String rayVersion, Boolean suspend, TLSOptions tlsOptions, RayClusterUpgradeStrategy upgradeStrategy, List<WorkerGroupSpec> workerGroupSpecs) {
        super();
        this.authOptions = authOptions;
        this.autoscalerOptions = autoscalerOptions;
        this.enableInTreeAutoscaling = enableInTreeAutoscaling;
        this.gcsFaultToleranceOptions = gcsFaultToleranceOptions;
        this.headGroupSpec = headGroupSpec;
        this.headServiceAnnotations = headServiceAnnotations;
        this.historyServerOptions = historyServerOptions;
        this.idleSuspend = idleSuspend;
        this.idleTerminationOptions = idleTerminationOptions;
        this.managedBy = managedBy;
        this.networkPolicy = networkPolicy;
        this.rayVersion = rayVersion;
        this.suspend = suspend;
        this.tlsOptions = tlsOptions;
        this.upgradeStrategy = upgradeStrategy;
        this.workerGroupSpecs = workerGroupSpecs;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("authOptions")
    public AuthOptions getAuthOptions() {
        return authOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("authOptions")
    public void setAuthOptions(AuthOptions authOptions) {
        this.authOptions = authOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("autoscalerOptions")
    public AutoscalerOptions getAutoscalerOptions() {
        return autoscalerOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("autoscalerOptions")
    public void setAutoscalerOptions(AutoscalerOptions autoscalerOptions) {
        this.autoscalerOptions = autoscalerOptions;
    }

    /**
     * EnableInTreeAutoscaling indicates whether operator should create in tree autoscaling configs
     */
    @JsonProperty("enableInTreeAutoscaling")
    public Boolean getEnableInTreeAutoscaling() {
        return enableInTreeAutoscaling;
    }

    /**
     * EnableInTreeAutoscaling indicates whether operator should create in tree autoscaling configs
     */
    @JsonProperty("enableInTreeAutoscaling")
    public void setEnableInTreeAutoscaling(Boolean enableInTreeAutoscaling) {
        this.enableInTreeAutoscaling = enableInTreeAutoscaling;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("gcsFaultToleranceOptions")
    public GcsFaultToleranceOptions getGcsFaultToleranceOptions() {
        return gcsFaultToleranceOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("gcsFaultToleranceOptions")
    public void setGcsFaultToleranceOptions(GcsFaultToleranceOptions gcsFaultToleranceOptions) {
        this.gcsFaultToleranceOptions = gcsFaultToleranceOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("headGroupSpec")
    public HeadGroupSpec getHeadGroupSpec() {
        return headGroupSpec;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("headGroupSpec")
    public void setHeadGroupSpec(HeadGroupSpec headGroupSpec) {
        this.headGroupSpec = headGroupSpec;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("headServiceAnnotations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getHeadServiceAnnotations() {
        return headServiceAnnotations;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("headServiceAnnotations")
    public void setHeadServiceAnnotations(Map<String, String> headServiceAnnotations) {
        this.headServiceAnnotations = headServiceAnnotations;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("historyServerOptions")
    public HistoryServerOptions getHistoryServerOptions() {
        return historyServerOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("historyServerOptions")
    public void setHistoryServerOptions(HistoryServerOptions historyServerOptions) {
        this.historyServerOptions = historyServerOptions;
    }

    /**
     * IdleSuspend indicates whether a RayCluster should be suspended due to idleness. An idle-suspended RayCluster will have head pods and worker pods deleted.
     */
    @JsonProperty("idleSuspend")
    public Boolean getIdleSuspend() {
        return idleSuspend;
    }

    /**
     * IdleSuspend indicates whether a RayCluster should be suspended due to idleness. An idle-suspended RayCluster will have head pods and worker pods deleted.
     */
    @JsonProperty("idleSuspend")
    public void setIdleSuspend(Boolean idleSuspend) {
        this.idleSuspend = idleSuspend;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("idleTerminationOptions")
    public IdleTerminationOptions getIdleTerminationOptions() {
        return idleTerminationOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("idleTerminationOptions")
    public void setIdleTerminationOptions(IdleTerminationOptions idleTerminationOptions) {
        this.idleTerminationOptions = idleTerminationOptions;
    }

    /**
     * ManagedBy is an optional configuration for the controller or entity that manages a RayCluster. The value must be either 'ray.io/kuberay-operator' or 'kueue.x-k8s.io/multikueue'. The kuberay-operator reconciles a RayCluster which doesn't have this field at all or the field value is the reserved string 'ray.io/kuberay-operator', but delegates reconciling the RayCluster with 'kueue.x-k8s.io/multikueue' to the Kueue. The field is immutable.
     */
    @JsonProperty("managedBy")
    public String getManagedBy() {
        return managedBy;
    }

    /**
     * ManagedBy is an optional configuration for the controller or entity that manages a RayCluster. The value must be either 'ray.io/kuberay-operator' or 'kueue.x-k8s.io/multikueue'. The kuberay-operator reconciles a RayCluster which doesn't have this field at all or the field value is the reserved string 'ray.io/kuberay-operator', but delegates reconciling the RayCluster with 'kueue.x-k8s.io/multikueue' to the Kueue. The field is immutable.
     */
    @JsonProperty("managedBy")
    public void setManagedBy(String managedBy) {
        this.managedBy = managedBy;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("networkPolicy")
    public NetworkPolicyConfig getNetworkPolicy() {
        return networkPolicy;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("networkPolicy")
    public void setNetworkPolicy(NetworkPolicyConfig networkPolicy) {
        this.networkPolicy = networkPolicy;
    }

    /**
     * RayVersion is used to determine the command for the Kubernetes Job managed by RayJob
     */
    @JsonProperty("rayVersion")
    public String getRayVersion() {
        return rayVersion;
    }

    /**
     * RayVersion is used to determine the command for the Kubernetes Job managed by RayJob
     */
    @JsonProperty("rayVersion")
    public void setRayVersion(String rayVersion) {
        this.rayVersion = rayVersion;
    }

    /**
     * Suspend indicates whether a RayCluster should be suspended. A suspended RayCluster will have head pods and worker pods deleted.
     */
    @JsonProperty("suspend")
    public Boolean getSuspend() {
        return suspend;
    }

    /**
     * Suspend indicates whether a RayCluster should be suspended. A suspended RayCluster will have head pods and worker pods deleted.
     */
    @JsonProperty("suspend")
    public void setSuspend(Boolean suspend) {
        this.suspend = suspend;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("tlsOptions")
    public TLSOptions getTlsOptions() {
        return tlsOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("tlsOptions")
    public void setTlsOptions(TLSOptions tlsOptions) {
        this.tlsOptions = tlsOptions;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("upgradeStrategy")
    public RayClusterUpgradeStrategy getUpgradeStrategy() {
        return upgradeStrategy;
    }

    /**
     * RayClusterSpec defines the desired state of RayCluster
     */
    @JsonProperty("upgradeStrategy")
    public void setUpgradeStrategy(RayClusterUpgradeStrategy upgradeStrategy) {
        this.upgradeStrategy = upgradeStrategy;
    }

    /**
     * WorkerGroupSpecs are the specs for the worker pods
     */
    @JsonProperty("workerGroupSpecs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<WorkerGroupSpec> getWorkerGroupSpecs() {
        return workerGroupSpecs;
    }

    /**
     * WorkerGroupSpecs are the specs for the worker pods
     */
    @JsonProperty("workerGroupSpecs")
    public void setWorkerGroupSpecs(List<WorkerGroupSpec> workerGroupSpecs) {
        this.workerGroupSpecs = workerGroupSpecs;
    }

    @JsonIgnore
    public RayClusterSpecBuilder edit() {
        return new RayClusterSpecBuilder(this);
    }

    @JsonIgnore
    public RayClusterSpecBuilder toBuilder() {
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
