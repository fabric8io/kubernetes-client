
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
 * PodGroupStatus represents information about the status of a pod group.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "conditions",
    "resourceClaimStatuses"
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
public class PodGroupStatus implements Editable<PodGroupStatusBuilder>, KubernetesResource
{

    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Condition> conditions = new ArrayList<>();
    @JsonProperty("resourceClaimStatuses")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<PodGroupResourceClaimStatus> resourceClaimStatuses = new ArrayList<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public PodGroupStatus() {
    }

    public PodGroupStatus(List<Condition> conditions, List<PodGroupResourceClaimStatus> resourceClaimStatuses) {
        super();
        this.conditions = conditions;
        this.resourceClaimStatuses = resourceClaimStatuses;
    }

    /**
     * conditions represent the latest observations of the PodGroup's state.<br><p> <br><p> Known condition types: - "PodGroupInitiallyScheduled": Indicates whether the scheduling requirement has been satisfied.<br><p>   Once this condition transitions to True, it serves as a terminal state and will never revert to False,<br><p>   even if pods are subsequently evicted and group constraints are no longer met.<br><p> - "DisruptionTarget": Indicates whether the PodGroup is about to be terminated<br><p>   due to disruption such as preemption.<br><p> <br><p> Known reasons for the PodGroupInitiallyScheduled condition: - "Scheduled": All required pods in the PodGroup have been successfully scheduled. - "Unschedulable": The PodGroup cannot be scheduled due to resource constraints,<br><p>   affinity/anti-affinity rules, or insufficient capacity for the gang.<br><p> - "SchedulerError": The PodGroup cannot be scheduled due to some internal error<br><p>   that happened during scheduling, for example due to nodeAffinity parsing errors.<br><p> - "PodGroupError": The PodGroup cannot be scheduled due to an invalid group configuration<br><p>   detected during runtime validation (such as conflicting scheduler names, or priority/preemption policy conflicts).<br><p> <br><p> Known reasons for the DisruptionTarget condition: - "PreemptionByScheduler": The PodGroup was preempted by the scheduler to make room for<br><p>   higher-priority CompositePodGroups, PodGroups or Pods.
     */
    @JsonProperty("conditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<Condition> getConditions() {
        return conditions;
    }

    /**
     * conditions represent the latest observations of the PodGroup's state.<br><p> <br><p> Known condition types: - "PodGroupInitiallyScheduled": Indicates whether the scheduling requirement has been satisfied.<br><p>   Once this condition transitions to True, it serves as a terminal state and will never revert to False,<br><p>   even if pods are subsequently evicted and group constraints are no longer met.<br><p> - "DisruptionTarget": Indicates whether the PodGroup is about to be terminated<br><p>   due to disruption such as preemption.<br><p> <br><p> Known reasons for the PodGroupInitiallyScheduled condition: - "Scheduled": All required pods in the PodGroup have been successfully scheduled. - "Unschedulable": The PodGroup cannot be scheduled due to resource constraints,<br><p>   affinity/anti-affinity rules, or insufficient capacity for the gang.<br><p> - "SchedulerError": The PodGroup cannot be scheduled due to some internal error<br><p>   that happened during scheduling, for example due to nodeAffinity parsing errors.<br><p> - "PodGroupError": The PodGroup cannot be scheduled due to an invalid group configuration<br><p>   detected during runtime validation (such as conflicting scheduler names, or priority/preemption policy conflicts).<br><p> <br><p> Known reasons for the DisruptionTarget condition: - "PreemptionByScheduler": The PodGroup was preempted by the scheduler to make room for<br><p>   higher-priority CompositePodGroups, PodGroups or Pods.
     */
    @JsonProperty("conditions")
    public void setConditions(List<Condition> conditions) {
        this.conditions = conditions;
    }

    /**
     * resourceClaimStatuses is status of resource claims.
     */
    @JsonProperty("resourceClaimStatuses")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<PodGroupResourceClaimStatus> getResourceClaimStatuses() {
        return resourceClaimStatuses;
    }

    /**
     * resourceClaimStatuses is status of resource claims.
     */
    @JsonProperty("resourceClaimStatuses")
    public void setResourceClaimStatuses(List<PodGroupResourceClaimStatus> resourceClaimStatuses) {
        this.resourceClaimStatuses = resourceClaimStatuses;
    }

    @JsonIgnore
    public PodGroupStatusBuilder edit() {
        return new PodGroupStatusBuilder(this);
    }

    @JsonIgnore
    public PodGroupStatusBuilder toBuilder() {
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
