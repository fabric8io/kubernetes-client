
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
import io.fabric8.kubernetes.api.model.Service;
import io.fabric8.kubernetes.api.model.Volume;
import io.fabric8.kubernetes.api.model.VolumeMount;
import io.sundr.builder.annotations.Buildable;
import io.sundr.builder.annotations.BuildableReference;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * RayServiceSpec defines the desired state of RayService
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "deploymentUnhealthySecondThreshold",
    "excludeHeadPodFromServeSvc",
    "managedBy",
    "rayClusterConfig",
    "rayClusterDeletionDelaySeconds",
    "serveConfigV2",
    "serveService",
    "serviceUnhealthySecondThreshold",
    "suspend",
    "upgradeStrategy"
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
public class RayServiceSpec implements Editable<RayServiceSpecBuilder>, KubernetesResource
{

    @JsonProperty("deploymentUnhealthySecondThreshold")
    private Integer deploymentUnhealthySecondThreshold;
    @JsonProperty("excludeHeadPodFromServeSvc")
    private Boolean excludeHeadPodFromServeSvc;
    @JsonProperty("managedBy")
    private String managedBy;
    @JsonProperty("rayClusterConfig")
    private RayClusterSpec rayClusterConfig;
    @JsonProperty("rayClusterDeletionDelaySeconds")
    private Integer rayClusterDeletionDelaySeconds;
    @JsonProperty("serveConfigV2")
    private String serveConfigV2;
    @JsonProperty("serveService")
    private Service serveService;
    @JsonProperty("serviceUnhealthySecondThreshold")
    private Integer serviceUnhealthySecondThreshold;
    @JsonProperty("suspend")
    private Boolean suspend;
    @JsonProperty("upgradeStrategy")
    private RayServiceUpgradeStrategy upgradeStrategy;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public RayServiceSpec() {
    }

    public RayServiceSpec(Integer deploymentUnhealthySecondThreshold, Boolean excludeHeadPodFromServeSvc, String managedBy, RayClusterSpec rayClusterConfig, Integer rayClusterDeletionDelaySeconds, String serveConfigV2, Service serveService, Integer serviceUnhealthySecondThreshold, Boolean suspend, RayServiceUpgradeStrategy upgradeStrategy) {
        super();
        this.deploymentUnhealthySecondThreshold = deploymentUnhealthySecondThreshold;
        this.excludeHeadPodFromServeSvc = excludeHeadPodFromServeSvc;
        this.managedBy = managedBy;
        this.rayClusterConfig = rayClusterConfig;
        this.rayClusterDeletionDelaySeconds = rayClusterDeletionDelaySeconds;
        this.serveConfigV2 = serveConfigV2;
        this.serveService = serveService;
        this.serviceUnhealthySecondThreshold = serviceUnhealthySecondThreshold;
        this.suspend = suspend;
        this.upgradeStrategy = upgradeStrategy;
    }

    /**
     * Deprecated: This field is not used anymore. ref: https://github.com/ray-project/kuberay/issues/1685
     */
    @JsonProperty("deploymentUnhealthySecondThreshold")
    public Integer getDeploymentUnhealthySecondThreshold() {
        return deploymentUnhealthySecondThreshold;
    }

    /**
     * Deprecated: This field is not used anymore. ref: https://github.com/ray-project/kuberay/issues/1685
     */
    @JsonProperty("deploymentUnhealthySecondThreshold")
    public void setDeploymentUnhealthySecondThreshold(Integer deploymentUnhealthySecondThreshold) {
        this.deploymentUnhealthySecondThreshold = deploymentUnhealthySecondThreshold;
    }

    /**
     * If the field is set to true, the value of the label `ray.io/serve` on the head Pod should always be false. Therefore, the head Pod's endpoint will not be added to the Kubernetes Serve service.
     */
    @JsonProperty("excludeHeadPodFromServeSvc")
    public Boolean getExcludeHeadPodFromServeSvc() {
        return excludeHeadPodFromServeSvc;
    }

    /**
     * If the field is set to true, the value of the label `ray.io/serve` on the head Pod should always be false. Therefore, the head Pod's endpoint will not be added to the Kubernetes Serve service.
     */
    @JsonProperty("excludeHeadPodFromServeSvc")
    public void setExcludeHeadPodFromServeSvc(Boolean excludeHeadPodFromServeSvc) {
        this.excludeHeadPodFromServeSvc = excludeHeadPodFromServeSvc;
    }

    /**
     * ManagedBy is an optional configuration for the controller or entity that manages a RayService. The value must be either 'ray.io/kuberay-operator' or 'kueue.x-k8s.io/multikueue'. The kuberay-operator reconciles a RayService which doesn't have this field at all or the field value is the reserved string 'ray.io/kuberay-operator', but delegates reconciling the RayService with 'kueue.x-k8s.io/multikueue' to the Kueue. The field is immutable.
     */
    @JsonProperty("managedBy")
    public String getManagedBy() {
        return managedBy;
    }

    /**
     * ManagedBy is an optional configuration for the controller or entity that manages a RayService. The value must be either 'ray.io/kuberay-operator' or 'kueue.x-k8s.io/multikueue'. The kuberay-operator reconciles a RayService which doesn't have this field at all or the field value is the reserved string 'ray.io/kuberay-operator', but delegates reconciling the RayService with 'kueue.x-k8s.io/multikueue' to the Kueue. The field is immutable.
     */
    @JsonProperty("managedBy")
    public void setManagedBy(String managedBy) {
        this.managedBy = managedBy;
    }

    /**
     * RayServiceSpec defines the desired state of RayService
     */
    @JsonProperty("rayClusterConfig")
    public RayClusterSpec getRayClusterConfig() {
        return rayClusterConfig;
    }

    /**
     * RayServiceSpec defines the desired state of RayService
     */
    @JsonProperty("rayClusterConfig")
    public void setRayClusterConfig(RayClusterSpec rayClusterConfig) {
        this.rayClusterConfig = rayClusterConfig;
    }

    /**
     * RayClusterDeletionDelaySeconds specifies the delay, in seconds, before deleting old RayClusters. The default value is 60 seconds.
     */
    @JsonProperty("rayClusterDeletionDelaySeconds")
    public Integer getRayClusterDeletionDelaySeconds() {
        return rayClusterDeletionDelaySeconds;
    }

    /**
     * RayClusterDeletionDelaySeconds specifies the delay, in seconds, before deleting old RayClusters. The default value is 60 seconds.
     */
    @JsonProperty("rayClusterDeletionDelaySeconds")
    public void setRayClusterDeletionDelaySeconds(Integer rayClusterDeletionDelaySeconds) {
        this.rayClusterDeletionDelaySeconds = rayClusterDeletionDelaySeconds;
    }

    /**
     * Important: Run "make" to regenerate code after modifying this file Defines the applications and deployments to deploy, should be a YAML multi-line scalar string.
     */
    @JsonProperty("serveConfigV2")
    public String getServeConfigV2() {
        return serveConfigV2;
    }

    /**
     * Important: Run "make" to regenerate code after modifying this file Defines the applications and deployments to deploy, should be a YAML multi-line scalar string.
     */
    @JsonProperty("serveConfigV2")
    public void setServeConfigV2(String serveConfigV2) {
        this.serveConfigV2 = serveConfigV2;
    }

    /**
     * RayServiceSpec defines the desired state of RayService
     */
    @JsonProperty("serveService")
    public Service getServeService() {
        return serveService;
    }

    /**
     * RayServiceSpec defines the desired state of RayService
     */
    @JsonProperty("serveService")
    public void setServeService(Service serveService) {
        this.serveService = serveService;
    }

    /**
     * Deprecated: This field is not used anymore. ref: https://github.com/ray-project/kuberay/issues/1685
     */
    @JsonProperty("serviceUnhealthySecondThreshold")
    public Integer getServiceUnhealthySecondThreshold() {
        return serviceUnhealthySecondThreshold;
    }

    /**
     * Deprecated: This field is not used anymore. ref: https://github.com/ray-project/kuberay/issues/1685
     */
    @JsonProperty("serviceUnhealthySecondThreshold")
    public void setServiceUnhealthySecondThreshold(Integer serviceUnhealthySecondThreshold) {
        this.serviceUnhealthySecondThreshold = serviceUnhealthySecondThreshold;
    }

    /**
     * Suspend indicates whether the RayService should suspend its execution. When set to true, all Kubernetes resources owned by the RayService controller will be deleted. Setting it back to false will allow the RayService controller to recreate the resources.
     */
    @JsonProperty("suspend")
    public Boolean getSuspend() {
        return suspend;
    }

    /**
     * Suspend indicates whether the RayService should suspend its execution. When set to true, all Kubernetes resources owned by the RayService controller will be deleted. Setting it back to false will allow the RayService controller to recreate the resources.
     */
    @JsonProperty("suspend")
    public void setSuspend(Boolean suspend) {
        this.suspend = suspend;
    }

    /**
     * RayServiceSpec defines the desired state of RayService
     */
    @JsonProperty("upgradeStrategy")
    public RayServiceUpgradeStrategy getUpgradeStrategy() {
        return upgradeStrategy;
    }

    /**
     * RayServiceSpec defines the desired state of RayService
     */
    @JsonProperty("upgradeStrategy")
    public void setUpgradeStrategy(RayServiceUpgradeStrategy upgradeStrategy) {
        this.upgradeStrategy = upgradeStrategy;
    }

    @JsonIgnore
    public RayServiceSpecBuilder edit() {
        return new RayServiceSpecBuilder(this);
    }

    @JsonIgnore
    public RayServiceSpecBuilder toBuilder() {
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
