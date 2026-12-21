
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
 * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "allow",
    "conditionsMap",
    "deny",
    "noOpinion",
    "type",
    "union"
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
public class ConditionsAwareDecision implements Editable<ConditionsAwareDecisionBuilder>, KubernetesResource
{

    @JsonProperty("allow")
    private UnconditionalDecision allow;
    @JsonProperty("conditionsMap")
    private ConditionsMap conditionsMap;
    @JsonProperty("deny")
    private UnconditionalDecision deny;
    @JsonProperty("noOpinion")
    private UnconditionalDecision noOpinion;
    @JsonProperty("type")
    private String type;
    @JsonProperty("union")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<NamedConditionsAwareDecision> union = new ArrayList<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public ConditionsAwareDecision() {
    }

    public ConditionsAwareDecision(UnconditionalDecision allow, ConditionsMap conditionsMap, UnconditionalDecision deny, UnconditionalDecision noOpinion, String type, List<NamedConditionsAwareDecision> union) {
        super();
        this.allow = allow;
        this.conditionsMap = conditionsMap;
        this.deny = deny;
        this.noOpinion = noOpinion;
        this.type = type;
        this.union = union;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("allow")
    public UnconditionalDecision getAllow() {
        return allow;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("allow")
    public void setAllow(UnconditionalDecision allow) {
        this.allow = allow;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("conditionsMap")
    public ConditionsMap getConditionsMap() {
        return conditionsMap;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("conditionsMap")
    public void setConditionsMap(ConditionsMap conditionsMap) {
        this.conditionsMap = conditionsMap;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("deny")
    public UnconditionalDecision getDeny() {
        return deny;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("deny")
    public void setDeny(UnconditionalDecision deny) {
        this.deny = deny;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("noOpinion")
    public UnconditionalDecision getNoOpinion() {
        return noOpinion;
    }

    /**
     * ConditionsAwareDecision represents one authorizer's decision. It is an enum type, with variants described in ConditionsAwareDecisionType, plus a reason and error.
     */
    @JsonProperty("noOpinion")
    public void setNoOpinion(UnconditionalDecision noOpinion) {
        this.noOpinion = noOpinion;
    }

    /**
     * type describes the type of the decision, and acts as an enum discriminator.
     */
    @JsonProperty("type")
    public String getType() {
        return type;
    }

    /**
     * type describes the type of the decision, and acts as an enum discriminator.
     */
    @JsonProperty("type")
    public void setType(String type) {
        this.type = type;
    }

    /**
     * union forms an ordered tree of decisions, where the union decision is represented by an internal node, and all other decision types are leaf nodes. During evaluation, the leaf decisions are evaluated in depth-first order, until an Allow or Deny decision is found. The order of the decisions should match the order of the authorizers in the union authorizer for interpretability, but the authorizerName is the map key. At least one of the leaves must be of type ConditionsMap, as otherwise the union could be trivially reduced to just a single Allow/Deny/NoOpinion.<br><p> <br><p> Must have at least one element when type == "Union", otherwise this field must be unset.
     */
    @JsonProperty("union")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<NamedConditionsAwareDecision> getUnion() {
        return union;
    }

    /**
     * union forms an ordered tree of decisions, where the union decision is represented by an internal node, and all other decision types are leaf nodes. During evaluation, the leaf decisions are evaluated in depth-first order, until an Allow or Deny decision is found. The order of the decisions should match the order of the authorizers in the union authorizer for interpretability, but the authorizerName is the map key. At least one of the leaves must be of type ConditionsMap, as otherwise the union could be trivially reduced to just a single Allow/Deny/NoOpinion.<br><p> <br><p> Must have at least one element when type == "Union", otherwise this field must be unset.
     */
    @JsonProperty("union")
    public void setUnion(List<NamedConditionsAwareDecision> union) {
        this.union = union;
    }

    @JsonIgnore
    public ConditionsAwareDecisionBuilder edit() {
        return new ConditionsAwareDecisionBuilder(this);
    }

    @JsonIgnore
    public ConditionsAwareDecisionBuilder toBuilder() {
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
