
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
import io.fabric8.kubernetes.api.model.networking.v1.NetworkPolicyEgressRule;
import io.fabric8.kubernetes.api.model.networking.v1.NetworkPolicyIngressRule;
import io.sundr.builder.annotations.Buildable;
import io.sundr.builder.annotations.BuildableReference;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * WorkerGroupNetworkPolicyRules is NetworkPolicyRules bound to one worker group.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "egressRules",
    "groupName",
    "ingressRules"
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
public class WorkerGroupNetworkPolicyRules implements Editable<WorkerGroupNetworkPolicyRulesBuilder>, KubernetesResource
{

    @JsonProperty("egressRules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<NetworkPolicyEgressRule> egressRules = new ArrayList<>();
    @JsonProperty("groupName")
    private String groupName;
    @JsonProperty("ingressRules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<NetworkPolicyIngressRule> ingressRules = new ArrayList<>();
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public WorkerGroupNetworkPolicyRules() {
    }

    public WorkerGroupNetworkPolicyRules(List<NetworkPolicyEgressRule> egressRules, String groupName, List<NetworkPolicyIngressRule> ingressRules) {
        super();
        this.egressRules = egressRules;
        this.groupName = groupName;
        this.ingressRules = ingressRules;
    }

    /**
     * EgressRules specifies custom egress rules appended to the base policy. Only meaningful when the mode includes egress denial (DenyAll or DenyAllEgress). DNS egress is NOT added automatically: under DenyAll/DenyAllEgress you MUST add a DNS rule here (e.g. to kube-system pods labeled k8s-app=kube-dns on port 53), because Ray workers reach the head via its service FQDN and cannot resolve it without DNS. See the network-policy-deny-all sample.
     */
    @JsonProperty("egressRules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<NetworkPolicyEgressRule> getEgressRules() {
        return egressRules;
    }

    /**
     * EgressRules specifies custom egress rules appended to the base policy. Only meaningful when the mode includes egress denial (DenyAll or DenyAllEgress). DNS egress is NOT added automatically: under DenyAll/DenyAllEgress you MUST add a DNS rule here (e.g. to kube-system pods labeled k8s-app=kube-dns on port 53), because Ray workers reach the head via its service FQDN and cannot resolve it without DNS. See the network-policy-deny-all sample.
     */
    @JsonProperty("egressRules")
    public void setEgressRules(List<NetworkPolicyEgressRule> egressRules) {
        this.egressRules = egressRules;
    }

    /**
     * GroupName matches WorkerGroupSpec.GroupName.
     */
    @JsonProperty("groupName")
    public String getGroupName() {
        return groupName;
    }

    /**
     * GroupName matches WorkerGroupSpec.GroupName.
     */
    @JsonProperty("groupName")
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    /**
     * IngressRules specifies custom ingress rules appended to the base policy. Only meaningful when the mode includes ingress denial (DenyAll or DenyAllIngress).
     */
    @JsonProperty("ingressRules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<NetworkPolicyIngressRule> getIngressRules() {
        return ingressRules;
    }

    /**
     * IngressRules specifies custom ingress rules appended to the base policy. Only meaningful when the mode includes ingress denial (DenyAll or DenyAllIngress).
     */
    @JsonProperty("ingressRules")
    public void setIngressRules(List<NetworkPolicyIngressRule> ingressRules) {
        this.ingressRules = ingressRules;
    }

    @JsonIgnore
    public WorkerGroupNetworkPolicyRulesBuilder edit() {
        return new WorkerGroupNetworkPolicyRulesBuilder(this);
    }

    @JsonIgnore
    public WorkerGroupNetworkPolicyRulesBuilder toBuilder() {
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
