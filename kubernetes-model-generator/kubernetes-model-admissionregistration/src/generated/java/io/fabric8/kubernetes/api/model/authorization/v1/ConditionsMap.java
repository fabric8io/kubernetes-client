
package io.fabric8.kubernetes.api.model.authorization.v1;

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
 * ConditionsMap represents a map of conditions, keyed by ID across all conditions, across all effects. The ConditionsMap must have at least one Allow condition or at least one Deny condition. It cannot contain more than 128 conditions in total. The conditions are evaluated against data available later, to determine whether the authorizer that authored the conditions allows or denies the request. If all conditions in the map evaluate to false, the final decision must be NoOpinion.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "allowConditions",
    "denyConditions",
    "noOpinionConditions"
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
public class ConditionsMap implements Editable<ConditionsMapBuilder>, KubernetesResource
{

    @JsonProperty("allowConditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Condition> allowConditions = new ArrayList<>();
    @JsonProperty("denyConditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Condition> denyConditions = new ArrayList<>();
    @JsonProperty("noOpinionConditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Condition> noOpinionConditions = new ArrayList<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public ConditionsMap() {
    }

    public ConditionsMap(List<Condition> allowConditions, List<Condition> denyConditions, List<Condition> noOpinionConditions) {
        super();
        this.allowConditions = allowConditions;
        this.denyConditions = denyConditions;
        this.noOpinionConditions = noOpinionConditions;
    }

    /**
     * allowConditions contains the conditions with Allow effect. If any such condition evaluates to true, the ConditionsMap as a whole must evaluate to Allow.
     */
    @JsonProperty("allowConditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<Condition> getAllowConditions() {
        return allowConditions;
    }

    /**
     * allowConditions contains the conditions with Allow effect. If any such condition evaluates to true, the ConditionsMap as a whole must evaluate to Allow.
     */
    @JsonProperty("allowConditions")
    public void setAllowConditions(List<Condition> allowConditions) {
        this.allowConditions = allowConditions;
    }

    /**
     * denyConditions contains the conditions with Deny effect. If any such condition evaluates to true or error, the ConditionsMap as a whole must evaluate to Deny.
     */
    @JsonProperty("denyConditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<Condition> getDenyConditions() {
        return denyConditions;
    }

    /**
     * denyConditions contains the conditions with Deny effect. If any such condition evaluates to true or error, the ConditionsMap as a whole must evaluate to Deny.
     */
    @JsonProperty("denyConditions")
    public void setDenyConditions(List<Condition> denyConditions) {
        this.denyConditions = denyConditions;
    }

    /**
     * noOpinionConditions contains the conditions with NoOpinion effect. If any such condition evaluates to true or error, the ConditionsMap as a whole must evaluate to NoOpinion.
     */
    @JsonProperty("noOpinionConditions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<Condition> getNoOpinionConditions() {
        return noOpinionConditions;
    }

    /**
     * noOpinionConditions contains the conditions with NoOpinion effect. If any such condition evaluates to true or error, the ConditionsMap as a whole must evaluate to NoOpinion.
     */
    @JsonProperty("noOpinionConditions")
    public void setNoOpinionConditions(List<Condition> noOpinionConditions) {
        this.noOpinionConditions = noOpinionConditions;
    }

    @JsonIgnore
    public ConditionsMapBuilder edit() {
        return new ConditionsMapBuilder(this);
    }

    @JsonIgnore
    public ConditionsMapBuilder toBuilder() {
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
