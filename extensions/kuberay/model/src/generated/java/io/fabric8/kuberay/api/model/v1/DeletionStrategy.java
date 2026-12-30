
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
 * DeletionStrategy configures automated cleanup after the RayJob reaches a terminal state. Two mutually exclusive styles are supported:<br><p> <br><p>   - Legacy: provide both onSuccess and onFailure (deprecated; removal planned for 1.6.0). May be combined with shutdownAfterJobFinishes and (optionally) global TTLSecondsAfterFinished.<br><p>   - Rules: provide deletionRules (non-empty list). Rules mode is incompatible with shutdownAfterJobFinishes, legacy fields, and the global TTLSecondsAfterFinished (use per-rule condition.ttlSeconds instead).<br><p> <br><p> Semantics:<br><p>   - A non-empty deletionRules selects rules mode; empty lists are treated as unset.<br><p>   - Legacy requires both onSuccess and onFailure; specifying only one is invalid.<br><p>   - Global TTLSecondsAfterFinished &gt; 0 requires shutdownAfterJobFinishes=true; therefore it cannot be used with rules mode or with legacy alone (no shutdown).<br><p>   - Feature gate RayJobDeletionPolicy must be enabled when this block is present.<br><p> <br><p> Validation:<br><p>   - CRD XValidations prevent mixing legacy fields with deletionRules and enforce legacy completeness.<br><p>   - Controller logic enforces rules vs shutdown exclusivity and TTL constraints.<br><p>   - onSuccess/onFailure are deprecated; migration to deletionRules is encouraged.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "deletionRules",
    "onFailure",
    "onSuccess"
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
public class DeletionStrategy implements Editable<DeletionStrategyBuilder>, KubernetesResource
{

    @JsonProperty("deletionRules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<DeletionRule> deletionRules = new ArrayList<>();
    @JsonProperty("onFailure")
    private DeletionPolicy onFailure;
    @JsonProperty("onSuccess")
    private DeletionPolicy onSuccess;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public DeletionStrategy() {
    }

    public DeletionStrategy(List<DeletionRule> deletionRules, DeletionPolicy onFailure, DeletionPolicy onSuccess) {
        super();
        this.deletionRules = deletionRules;
        this.onFailure = onFailure;
        this.onSuccess = onSuccess;
    }

    /**
     * DeletionRules is a list of deletion rules, processed based on their trigger conditions. While the rules can be used to define a sequence, if multiple rules are overdue (e.g., due to controller downtime), the most impactful rule (e.g., DeleteSelf) will be executed first to prioritize resource cleanup.
     */
    @JsonProperty("deletionRules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<DeletionRule> getDeletionRules() {
        return deletionRules;
    }

    /**
     * DeletionRules is a list of deletion rules, processed based on their trigger conditions. While the rules can be used to define a sequence, if multiple rules are overdue (e.g., due to controller downtime), the most impactful rule (e.g., DeleteSelf) will be executed first to prioritize resource cleanup.
     */
    @JsonProperty("deletionRules")
    public void setDeletionRules(List<DeletionRule> deletionRules) {
        this.deletionRules = deletionRules;
    }

    /**
     * DeletionStrategy configures automated cleanup after the RayJob reaches a terminal state. Two mutually exclusive styles are supported:<br><p> <br><p>   - Legacy: provide both onSuccess and onFailure (deprecated; removal planned for 1.6.0). May be combined with shutdownAfterJobFinishes and (optionally) global TTLSecondsAfterFinished.<br><p>   - Rules: provide deletionRules (non-empty list). Rules mode is incompatible with shutdownAfterJobFinishes, legacy fields, and the global TTLSecondsAfterFinished (use per-rule condition.ttlSeconds instead).<br><p> <br><p> Semantics:<br><p>   - A non-empty deletionRules selects rules mode; empty lists are treated as unset.<br><p>   - Legacy requires both onSuccess and onFailure; specifying only one is invalid.<br><p>   - Global TTLSecondsAfterFinished &gt; 0 requires shutdownAfterJobFinishes=true; therefore it cannot be used with rules mode or with legacy alone (no shutdown).<br><p>   - Feature gate RayJobDeletionPolicy must be enabled when this block is present.<br><p> <br><p> Validation:<br><p>   - CRD XValidations prevent mixing legacy fields with deletionRules and enforce legacy completeness.<br><p>   - Controller logic enforces rules vs shutdown exclusivity and TTL constraints.<br><p>   - onSuccess/onFailure are deprecated; migration to deletionRules is encouraged.
     */
    @JsonProperty("onFailure")
    public DeletionPolicy getOnFailure() {
        return onFailure;
    }

    /**
     * DeletionStrategy configures automated cleanup after the RayJob reaches a terminal state. Two mutually exclusive styles are supported:<br><p> <br><p>   - Legacy: provide both onSuccess and onFailure (deprecated; removal planned for 1.6.0). May be combined with shutdownAfterJobFinishes and (optionally) global TTLSecondsAfterFinished.<br><p>   - Rules: provide deletionRules (non-empty list). Rules mode is incompatible with shutdownAfterJobFinishes, legacy fields, and the global TTLSecondsAfterFinished (use per-rule condition.ttlSeconds instead).<br><p> <br><p> Semantics:<br><p>   - A non-empty deletionRules selects rules mode; empty lists are treated as unset.<br><p>   - Legacy requires both onSuccess and onFailure; specifying only one is invalid.<br><p>   - Global TTLSecondsAfterFinished &gt; 0 requires shutdownAfterJobFinishes=true; therefore it cannot be used with rules mode or with legacy alone (no shutdown).<br><p>   - Feature gate RayJobDeletionPolicy must be enabled when this block is present.<br><p> <br><p> Validation:<br><p>   - CRD XValidations prevent mixing legacy fields with deletionRules and enforce legacy completeness.<br><p>   - Controller logic enforces rules vs shutdown exclusivity and TTL constraints.<br><p>   - onSuccess/onFailure are deprecated; migration to deletionRules is encouraged.
     */
    @JsonProperty("onFailure")
    public void setOnFailure(DeletionPolicy onFailure) {
        this.onFailure = onFailure;
    }

    /**
     * DeletionStrategy configures automated cleanup after the RayJob reaches a terminal state. Two mutually exclusive styles are supported:<br><p> <br><p>   - Legacy: provide both onSuccess and onFailure (deprecated; removal planned for 1.6.0). May be combined with shutdownAfterJobFinishes and (optionally) global TTLSecondsAfterFinished.<br><p>   - Rules: provide deletionRules (non-empty list). Rules mode is incompatible with shutdownAfterJobFinishes, legacy fields, and the global TTLSecondsAfterFinished (use per-rule condition.ttlSeconds instead).<br><p> <br><p> Semantics:<br><p>   - A non-empty deletionRules selects rules mode; empty lists are treated as unset.<br><p>   - Legacy requires both onSuccess and onFailure; specifying only one is invalid.<br><p>   - Global TTLSecondsAfterFinished &gt; 0 requires shutdownAfterJobFinishes=true; therefore it cannot be used with rules mode or with legacy alone (no shutdown).<br><p>   - Feature gate RayJobDeletionPolicy must be enabled when this block is present.<br><p> <br><p> Validation:<br><p>   - CRD XValidations prevent mixing legacy fields with deletionRules and enforce legacy completeness.<br><p>   - Controller logic enforces rules vs shutdown exclusivity and TTL constraints.<br><p>   - onSuccess/onFailure are deprecated; migration to deletionRules is encouraged.
     */
    @JsonProperty("onSuccess")
    public DeletionPolicy getOnSuccess() {
        return onSuccess;
    }

    /**
     * DeletionStrategy configures automated cleanup after the RayJob reaches a terminal state. Two mutually exclusive styles are supported:<br><p> <br><p>   - Legacy: provide both onSuccess and onFailure (deprecated; removal planned for 1.6.0). May be combined with shutdownAfterJobFinishes and (optionally) global TTLSecondsAfterFinished.<br><p>   - Rules: provide deletionRules (non-empty list). Rules mode is incompatible with shutdownAfterJobFinishes, legacy fields, and the global TTLSecondsAfterFinished (use per-rule condition.ttlSeconds instead).<br><p> <br><p> Semantics:<br><p>   - A non-empty deletionRules selects rules mode; empty lists are treated as unset.<br><p>   - Legacy requires both onSuccess and onFailure; specifying only one is invalid.<br><p>   - Global TTLSecondsAfterFinished &gt; 0 requires shutdownAfterJobFinishes=true; therefore it cannot be used with rules mode or with legacy alone (no shutdown).<br><p>   - Feature gate RayJobDeletionPolicy must be enabled when this block is present.<br><p> <br><p> Validation:<br><p>   - CRD XValidations prevent mixing legacy fields with deletionRules and enforce legacy completeness.<br><p>   - Controller logic enforces rules vs shutdown exclusivity and TTL constraints.<br><p>   - onSuccess/onFailure are deprecated; migration to deletionRules is encouraged.
     */
    @JsonProperty("onSuccess")
    public void setOnSuccess(DeletionPolicy onSuccess) {
        this.onSuccess = onSuccess;
    }

    @JsonIgnore
    public DeletionStrategyBuilder edit() {
        return new DeletionStrategyBuilder(this);
    }

    @JsonIgnore
    public DeletionStrategyBuilder toBuilder() {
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
