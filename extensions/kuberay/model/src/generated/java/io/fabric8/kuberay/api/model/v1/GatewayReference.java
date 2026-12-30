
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
import io.fabric8.kubernetes.api.model.Volume;
import io.fabric8.kubernetes.api.model.VolumeMount;
import io.sundr.builder.annotations.Buildable;
import io.sundr.builder.annotations.BuildableReference;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * GatewayReference identifies the existing Gateway and listener the RayService's HTTPRoute attaches to. It becomes the HTTPRoute's parentRef. KubeRay never creates, updates, or deletes the referenced Gateway; it must already exist and must allow HTTPRoutes from the RayService's namespace.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "name",
    "namespace",
    "port",
    "sectionName"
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
public class GatewayReference implements Editable<GatewayReferenceBuilder>, KubernetesResource
{

    @JsonProperty("name")
    private String name;
    @JsonProperty("namespace")
    private String namespace;
    @JsonProperty("port")
    private Integer port;
    @JsonProperty("sectionName")
    private String sectionName;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public GatewayReference() {
    }

    public GatewayReference(String name, String namespace, Integer port, String sectionName) {
        super();
        this.name = name;
        this.namespace = namespace;
        this.port = port;
        this.sectionName = sectionName;
    }

    /**
     * Name of the existing Gateway. Must be a valid Gateway resource name (an RFC 1123 subdomain).
     */
    @JsonProperty("name")
    public String getName() {
        return name;
    }

    /**
     * Name of the existing Gateway. Must be a valid Gateway resource name (an RFC 1123 subdomain).
     */
    @JsonProperty("name")
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Namespace of the existing Gateway. Defaults to the RayService's namespace when omitted. Must be a valid namespace name (an RFC 1123 label).
     */
    @JsonProperty("namespace")
    public String getNamespace() {
        return namespace;
    }

    /**
     * Namespace of the existing Gateway. Defaults to the RayService's namespace when omitted. Must be a valid namespace name (an RFC 1123 label).
     */
    @JsonProperty("namespace")
    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    /**
     * Port is the network port of the referenced Gateway's listener to attach the HTTPRoute to. When both SectionName and Port are set, the selected listener must match both. When omitted, listener selection is not constrained by port.
     */
    @JsonProperty("port")
    public Integer getPort() {
        return port;
    }

    /**
     * Port is the network port of the referenced Gateway's listener to attach the HTTPRoute to. When both SectionName and Port are set, the selected listener must match both. When omitted, listener selection is not constrained by port.
     */
    @JsonProperty("port")
    public void setPort(Integer port) {
        this.port = port;
    }

    /**
     * SectionName is the name of a listener on the referenced Gateway to attach the HTTPRoute to. When omitted, the HTTPRoute attaches to every listener on the Gateway that accepts it. Useful for a shared Gateway with multiple listeners. Must be a valid Gateway API SectionName (an RFC 1123 subdomain).
     */
    @JsonProperty("sectionName")
    public String getSectionName() {
        return sectionName;
    }

    /**
     * SectionName is the name of a listener on the referenced Gateway to attach the HTTPRoute to. When omitted, the HTTPRoute attaches to every listener on the Gateway that accepts it. Useful for a shared Gateway with multiple listeners. Must be a valid Gateway API SectionName (an RFC 1123 subdomain).
     */
    @JsonProperty("sectionName")
    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    @JsonIgnore
    public GatewayReferenceBuilder edit() {
        return new GatewayReferenceBuilder(this);
    }

    @JsonIgnore
    public GatewayReferenceBuilder toBuilder() {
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
