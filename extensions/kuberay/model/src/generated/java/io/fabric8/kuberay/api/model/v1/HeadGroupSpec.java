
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
 * HeadGroupSpec are the spec for the head pod
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "enableIngress",
    "headService",
    "ingressOptions",
    "labels",
    "rayStartParams",
    "resources",
    "serviceType",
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
public class HeadGroupSpec implements Editable<HeadGroupSpecBuilder>, KubernetesResource
{

    @JsonProperty("enableIngress")
    private Boolean enableIngress;
    @JsonProperty("headService")
    private Service headService;
    @JsonProperty("ingressOptions")
    private IngressOptions ingressOptions;
    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> labels = new LinkedHashMap<>();
    @JsonProperty("rayStartParams")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> rayStartParams = new LinkedHashMap<>();
    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, String> resources = new LinkedHashMap<>();
    @JsonProperty("serviceType")
    private String serviceType;
    @JsonProperty("template")
    private PodTemplateSpec template;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public HeadGroupSpec() {
    }

    public HeadGroupSpec(Boolean enableIngress, Service headService, IngressOptions ingressOptions, Map<String, String> labels, Map<String, String> rayStartParams, Map<String, String> resources, String serviceType, PodTemplateSpec template) {
        super();
        this.enableIngress = enableIngress;
        this.headService = headService;
        this.ingressOptions = ingressOptions;
        this.labels = labels;
        this.rayStartParams = rayStartParams;
        this.resources = resources;
        this.serviceType = serviceType;
        this.template = template;
    }

    /**
     * EnableIngress indicates whether operator should create ingress object for head service or not.
     */
    @JsonProperty("enableIngress")
    public Boolean getEnableIngress() {
        return enableIngress;
    }

    /**
     * EnableIngress indicates whether operator should create ingress object for head service or not.
     */
    @JsonProperty("enableIngress")
    public void setEnableIngress(Boolean enableIngress) {
        this.enableIngress = enableIngress;
    }

    /**
     * HeadGroupSpec are the spec for the head pod
     */
    @JsonProperty("headService")
    public Service getHeadService() {
        return headService;
    }

    /**
     * HeadGroupSpec are the spec for the head pod
     */
    @JsonProperty("headService")
    public void setHeadService(Service headService) {
        this.headService = headService;
    }

    /**
     * HeadGroupSpec are the spec for the head pod
     */
    @JsonProperty("ingressOptions")
    public IngressOptions getIngressOptions() {
        return ingressOptions;
    }

    /**
     * HeadGroupSpec are the spec for the head pod
     */
    @JsonProperty("ingressOptions")
    public void setIngressOptions(IngressOptions ingressOptions) {
        this.ingressOptions = ingressOptions;
    }

    /**
     * Labels specifies the Ray node labels for the head group. These labels will also be added to the Pods of this head group and override the `--labels` argument passed to `rayStartParams`.
     */
    @JsonProperty("labels")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getLabels() {
        return labels;
    }

    /**
     * Labels specifies the Ray node labels for the head group. These labels will also be added to the Pods of this head group and override the `--labels` argument passed to `rayStartParams`.
     */
    @JsonProperty("labels")
    public void setLabels(Map<String, String> labels) {
        this.labels = labels;
    }

    /**
     * RayStartParams are the params of the start command: node-manager-port, object-store-memory, ...
     */
    @JsonProperty("rayStartParams")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getRayStartParams() {
        return rayStartParams;
    }

    /**
     * RayStartParams are the params of the start command: node-manager-port, object-store-memory, ...
     */
    @JsonProperty("rayStartParams")
    public void setRayStartParams(Map<String, String> rayStartParams) {
        this.rayStartParams = rayStartParams;
    }

    /**
     * Resources specifies the resource quantities for the head group. These values override the resources passed to `rayStartParams` for the group, but have no effect on the resources set at the K8s Pod container level.
     */
    @JsonProperty("resources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public Map<String, String> getResources() {
        return resources;
    }

    /**
     * Resources specifies the resource quantities for the head group. These values override the resources passed to `rayStartParams` for the group, but have no effect on the resources set at the K8s Pod container level.
     */
    @JsonProperty("resources")
    public void setResources(Map<String, String> resources) {
        this.resources = resources;
    }

    /**
     * ServiceType is Kubernetes service type of the head service. it will be used by the workers to connect to the head pod
     */
    @JsonProperty("serviceType")
    public String getServiceType() {
        return serviceType;
    }

    /**
     * ServiceType is Kubernetes service type of the head service. it will be used by the workers to connect to the head pod
     */
    @JsonProperty("serviceType")
    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    /**
     * HeadGroupSpec are the spec for the head pod
     */
    @JsonProperty("template")
    public PodTemplateSpec getTemplate() {
        return template;
    }

    /**
     * HeadGroupSpec are the spec for the head pod
     */
    @JsonProperty("template")
    public void setTemplate(PodTemplateSpec template) {
        this.template = template;
    }

    @JsonIgnore
    public HeadGroupSpecBuilder edit() {
        return new HeadGroupSpecBuilder(this);
    }

    @JsonIgnore
    public HeadGroupSpecBuilder toBuilder() {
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
