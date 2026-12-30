
package io.fabric8.kubernetes.api.model.scheduling.v1alpha3;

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
 * WorkloadSpec defines the desired state of a Workload.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "compositePodGroupTemplates",
    "controllerRef",
    "podGroupTemplates"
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
public class WorkloadSpec implements Editable<WorkloadSpecBuilder>, KubernetesResource
{

    @JsonProperty("compositePodGroupTemplates")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<CompositePodGroupTemplate> compositePodGroupTemplates = new ArrayList<>();
    @JsonProperty("controllerRef")
    private TypedLocalObjectReference controllerRef;
    @JsonProperty("podGroupTemplates")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<PodGroupTemplate> podGroupTemplates = new ArrayList<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public WorkloadSpec() {
    }

    public WorkloadSpec(List<CompositePodGroupTemplate> compositePodGroupTemplates, TypedLocalObjectReference controllerRef, List<PodGroupTemplate> podGroupTemplates) {
        super();
        this.compositePodGroupTemplates = compositePodGroupTemplates;
        this.controllerRef = controllerRef;
        this.podGroupTemplates = podGroupTemplates;
    }

    /**
     * compositePodGroupTemplates is the list of CompositePodGroup templates that make up the Workload. The maximum number of templates is 8. Templates cannot be added or removed after the workload is created. Existing templates may still be updated where their individual fields allow it. Exactly one of CompositePodGroupTemplates and PodGroupTemplates must be set.<br><p> <br><p> This field is used only when the CompositePodGroup feature gate is enabled.
     */
    @JsonProperty("compositePodGroupTemplates")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<CompositePodGroupTemplate> getCompositePodGroupTemplates() {
        return compositePodGroupTemplates;
    }

    /**
     * compositePodGroupTemplates is the list of CompositePodGroup templates that make up the Workload. The maximum number of templates is 8. Templates cannot be added or removed after the workload is created. Existing templates may still be updated where their individual fields allow it. Exactly one of CompositePodGroupTemplates and PodGroupTemplates must be set.<br><p> <br><p> This field is used only when the CompositePodGroup feature gate is enabled.
     */
    @JsonProperty("compositePodGroupTemplates")
    public void setCompositePodGroupTemplates(List<CompositePodGroupTemplate> compositePodGroupTemplates) {
        this.compositePodGroupTemplates = compositePodGroupTemplates;
    }

    /**
     * WorkloadSpec defines the desired state of a Workload.
     */
    @JsonProperty("controllerRef")
    public TypedLocalObjectReference getControllerRef() {
        return controllerRef;
    }

    /**
     * WorkloadSpec defines the desired state of a Workload.
     */
    @JsonProperty("controllerRef")
    public void setControllerRef(TypedLocalObjectReference controllerRef) {
        this.controllerRef = controllerRef;
    }

    /**
     * podGroupTemplates is the list of templates that make up the Workload. The maximum number of templates is 8. Templates cannot be added or removed after the workload is created. Existing templates may still be updated where their individual fields allow it. Exactly one of CompositePodGroupTemplates and PodGroupTemplates must be set.
     */
    @JsonProperty("podGroupTemplates")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<PodGroupTemplate> getPodGroupTemplates() {
        return podGroupTemplates;
    }

    /**
     * podGroupTemplates is the list of templates that make up the Workload. The maximum number of templates is 8. Templates cannot be added or removed after the workload is created. Existing templates may still be updated where their individual fields allow it. Exactly one of CompositePodGroupTemplates and PodGroupTemplates must be set.
     */
    @JsonProperty("podGroupTemplates")
    public void setPodGroupTemplates(List<PodGroupTemplate> podGroupTemplates) {
        this.podGroupTemplates = podGroupTemplates;
    }

    @JsonIgnore
    public WorkloadSpecBuilder edit() {
        return new WorkloadSpecBuilder(this);
    }

    @JsonIgnore
    public WorkloadSpecBuilder toBuilder() {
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
