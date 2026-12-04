
package io.fabric8.kubernetes.api.model.gatewayapi.v1;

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
import io.fabric8.kubernetes.api.model.ObjectMeta;
import io.fabric8.kubernetes.api.model.PersistentVolumeClaim;
import io.fabric8.kubernetes.api.model.PodTemplateSpec;
import io.fabric8.kubernetes.api.model.ResourceRequirements;
import io.fabric8.kubernetes.api.model.Volume;
import io.fabric8.kubernetes.api.model.VolumeMount;
import io.sundr.builder.annotations.Buildable;
import io.sundr.builder.annotations.BuildableReference;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * BackendTLSPolicyValidation contains backend TLS validation configuration. &lt;gateway:util:excludeFromCRD&gt; Standard channel only: exactly one of caCertificateRefs or wellKnownCACertificates must be set. &lt;/gateway:util:excludeFromCRD&gt; &lt;gateway:standard:validation:XValidation:message="must not contain both CACertificateRefs and WellKnownCACertificates",rule="!(has(self.caCertificateRefs) &amp;&amp; size(self.caCertificateRefs) &gt; 0 &amp;&amp; has(self.wellKnownCACertificates) &amp;&amp; self.wellKnownCACertificates != \"\")"&gt; &lt;gateway:standard:validation:XValidation:message="must specify either CACertificateRefs or WellKnownCACertificates",rule="(has(self.caCertificateRefs) &amp;&amp; size(self.caCertificateRefs) &gt; 0 || has(self.wellKnownCACertificates) &amp;&amp; self.wellKnownCACertificates != \"\")"&gt; &lt;gateway:experimental:validation:ExactlyOneOf=caCertificateRefs;wellKnownCACertificates&gt;
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "caCertificateRefs",
    "hostname",
    "subjectAltNames",
    "wellKnownCACertificates"
})
@Buildable(editableEnabled = false, validationEnabled = false, generateBuilderPackage = false, lazyCollectionInitEnabled = false, builderPackage = "io.fabric8.kubernetes.api.builder", refs = {
    @BuildableReference(ObjectMeta.class),
    @BuildableReference(LabelSelector.class),
    @BuildableReference(Container.class),
    @BuildableReference(PodTemplateSpec.class),
    @BuildableReference(ResourceRequirements.class),
    @BuildableReference(IntOrString.class),
    @BuildableReference(io.fabric8.kubernetes.api.model.ObjectReference.class),
    @BuildableReference(io.fabric8.kubernetes.api.model.LocalObjectReference.class),
    @BuildableReference(PersistentVolumeClaim.class),
    @BuildableReference(EnvVar.class),
    @BuildableReference(ContainerPort.class),
    @BuildableReference(Volume.class),
    @BuildableReference(VolumeMount.class)
})
@Generated("io.fabric8.kubernetes.schema.generator.model.ModelGenerator")
public class BackendTLSPolicyValidation implements Editable<BackendTLSPolicyValidationBuilder>, KubernetesResource
{

    @JsonProperty("caCertificateRefs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<LocalObjectReference> caCertificateRefs = new ArrayList<>();
    @JsonProperty("hostname")
    private String hostname;
    @JsonProperty("subjectAltNames")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<SubjectAltName> subjectAltNames = new ArrayList<>();
    @JsonProperty("wellKnownCACertificates")
    private String wellKnownCACertificates;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public BackendTLSPolicyValidation() {
    }

    public BackendTLSPolicyValidation(List<LocalObjectReference> caCertificateRefs, String hostname, List<SubjectAltName> subjectAltNames, String wellKnownCACertificates) {
        super();
        this.caCertificateRefs = caCertificateRefs;
        this.hostname = hostname;
        this.subjectAltNames = subjectAltNames;
        this.wellKnownCACertificates = wellKnownCACertificates;
    }

    /**
     * CACertificateRefs contains one or more references to Kubernetes objects that contain a PEM-encoded TLS CA certificate bundle, which is used to validate a TLS handshake between the Gateway and backend Pod.<br><p> <br><p> If CACertificateRefs is empty or unspecified, then WellKnownCACertificates must be specified. Only one of CACertificateRefs or WellKnownCACertificates may be specified, not both. If CACertificateRefs is empty or unspecified, the configuration for WellKnownCACertificates MUST be honored instead if supported by the implementation.<br><p> <br><p> A CACertificateRef is invalid if:<br><p> <br><p> &#42; It refers to a resource that cannot be resolved (e.g., the referenced resource<br><p>   does not exist) or is misconfigured (e.g., a ConfigMap does not contain a key<br><p>   named `ca.crt`). In this case, the Reason must be set to `InvalidCACertificateRef`<br><p>   and the Message of the Condition must indicate which reference is invalid and why.<br><p> <br><p> &#42; It refers to an unknown or unsupported kind of resource. In this case, the Reason<br><p>   must be set to `InvalidKind` and the Message of the Condition must explain which<br><p>   kind of resource is unknown or unsupported.<br><p> <br><p> &#42; It refers to a resource in another namespace. This may change in future<br><p>   spec updates.<br><p> <br><p> Implementations MAY choose to perform further validation of the certificate content (e.g., checking expiry or enforcing specific formats). In such cases, an implementation-specific Reason and Message must be set for the invalid reference.<br><p> <br><p> In all cases, the implementation MUST ensure the `ResolvedRefs` Condition on the BackendTLSPolicy is set to `status: False`, with a Reason and Message that indicate the cause of the error. Connections using an invalid CACertificateRef MUST fail, and the client MUST receive an HTTP 5xx error response. If ALL CACertificateRefs are invalid, the implementation MUST also ensure the `Accepted` Condition on the BackendTLSPolicy is set to `status: False`, with a Reason `NoValidCACertificate`.<br><p> <br><p> &lt;gateway:experimental:description&gt; References to cluster-scoped resources (such as ClusterTrustBundle) are supported: the implementation resolves the scope based on the kind. A single CACertificateRef to a ClusterTrustBundle uses the cluster-scoped resource by name. A reference to a namespaced resource (such as ConfigMap or Secret) uses the local namespace. &lt;/gateway:experimental:description&gt;<br><p> <br><p> A single CACertificateRef to a Kubernetes ConfigMap kind has "Core" support. Implementations MAY choose to support attaching multiple certificates to a backend, but this behavior is implementation-specific.<br><p> <br><p> Support: Core - An optional single reference to a Kubernetes ConfigMap, with the CA certificate in a key named `ca.crt`.<br><p> <br><p> &lt;gateway:experimental:description&gt; Support: Extended - A single reference to a ClusterTrustBundle (certificates.k8s.io). &lt;/gateway:experimental:description&gt;<br><p> <br><p> Support: Implementation-specific - More than one reference, other kinds of resources, or a single reference that includes multiple certificates.<br><p> <br><p> &lt;gateway:util:excludeFromCRD&gt; The standard channel rules reject an empty list via `size(...) &gt; 0`, while the experimental ExactlyOneOf rule only tests for presence. MinItems keeps an empty list invalid in the experimental channel too. &lt;/gateway:util:excludeFromCRD&gt; &lt;gateway:experimental:validation:MinItems=1&gt;
     */
    @JsonProperty("caCertificateRefs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<LocalObjectReference> getCaCertificateRefs() {
        return caCertificateRefs;
    }

    /**
     * CACertificateRefs contains one or more references to Kubernetes objects that contain a PEM-encoded TLS CA certificate bundle, which is used to validate a TLS handshake between the Gateway and backend Pod.<br><p> <br><p> If CACertificateRefs is empty or unspecified, then WellKnownCACertificates must be specified. Only one of CACertificateRefs or WellKnownCACertificates may be specified, not both. If CACertificateRefs is empty or unspecified, the configuration for WellKnownCACertificates MUST be honored instead if supported by the implementation.<br><p> <br><p> A CACertificateRef is invalid if:<br><p> <br><p> &#42; It refers to a resource that cannot be resolved (e.g., the referenced resource<br><p>   does not exist) or is misconfigured (e.g., a ConfigMap does not contain a key<br><p>   named `ca.crt`). In this case, the Reason must be set to `InvalidCACertificateRef`<br><p>   and the Message of the Condition must indicate which reference is invalid and why.<br><p> <br><p> &#42; It refers to an unknown or unsupported kind of resource. In this case, the Reason<br><p>   must be set to `InvalidKind` and the Message of the Condition must explain which<br><p>   kind of resource is unknown or unsupported.<br><p> <br><p> &#42; It refers to a resource in another namespace. This may change in future<br><p>   spec updates.<br><p> <br><p> Implementations MAY choose to perform further validation of the certificate content (e.g., checking expiry or enforcing specific formats). In such cases, an implementation-specific Reason and Message must be set for the invalid reference.<br><p> <br><p> In all cases, the implementation MUST ensure the `ResolvedRefs` Condition on the BackendTLSPolicy is set to `status: False`, with a Reason and Message that indicate the cause of the error. Connections using an invalid CACertificateRef MUST fail, and the client MUST receive an HTTP 5xx error response. If ALL CACertificateRefs are invalid, the implementation MUST also ensure the `Accepted` Condition on the BackendTLSPolicy is set to `status: False`, with a Reason `NoValidCACertificate`.<br><p> <br><p> &lt;gateway:experimental:description&gt; References to cluster-scoped resources (such as ClusterTrustBundle) are supported: the implementation resolves the scope based on the kind. A single CACertificateRef to a ClusterTrustBundle uses the cluster-scoped resource by name. A reference to a namespaced resource (such as ConfigMap or Secret) uses the local namespace. &lt;/gateway:experimental:description&gt;<br><p> <br><p> A single CACertificateRef to a Kubernetes ConfigMap kind has "Core" support. Implementations MAY choose to support attaching multiple certificates to a backend, but this behavior is implementation-specific.<br><p> <br><p> Support: Core - An optional single reference to a Kubernetes ConfigMap, with the CA certificate in a key named `ca.crt`.<br><p> <br><p> &lt;gateway:experimental:description&gt; Support: Extended - A single reference to a ClusterTrustBundle (certificates.k8s.io). &lt;/gateway:experimental:description&gt;<br><p> <br><p> Support: Implementation-specific - More than one reference, other kinds of resources, or a single reference that includes multiple certificates.<br><p> <br><p> &lt;gateway:util:excludeFromCRD&gt; The standard channel rules reject an empty list via `size(...) &gt; 0`, while the experimental ExactlyOneOf rule only tests for presence. MinItems keeps an empty list invalid in the experimental channel too. &lt;/gateway:util:excludeFromCRD&gt; &lt;gateway:experimental:validation:MinItems=1&gt;
     */
    @JsonProperty("caCertificateRefs")
    public void setCaCertificateRefs(List<LocalObjectReference> caCertificateRefs) {
        this.caCertificateRefs = caCertificateRefs;
    }

    /**
     * Hostname is used for two purposes in the connection between Gateways and backends:<br><p> <br><p> 1. Hostname MUST be used as the SNI to connect to the backend (RFC 6066). 2. Hostname MUST be used for authentication and MUST match the certificate<br><p>    served by the matching backend, unless SubjectAltNames is specified.<br><p> 3. If SubjectAltNames are specified, Hostname can be used for certificate selection<br><p>    but MUST NOT be used for authentication. If you want to use the value<br><p>    of the Hostname field for authentication, you MUST add it to the SubjectAltNames list.<br><p> <br><p> Support: Core
     */
    @JsonProperty("hostname")
    public String getHostname() {
        return hostname;
    }

    /**
     * Hostname is used for two purposes in the connection between Gateways and backends:<br><p> <br><p> 1. Hostname MUST be used as the SNI to connect to the backend (RFC 6066). 2. Hostname MUST be used for authentication and MUST match the certificate<br><p>    served by the matching backend, unless SubjectAltNames is specified.<br><p> 3. If SubjectAltNames are specified, Hostname can be used for certificate selection<br><p>    but MUST NOT be used for authentication. If you want to use the value<br><p>    of the Hostname field for authentication, you MUST add it to the SubjectAltNames list.<br><p> <br><p> Support: Core
     */
    @JsonProperty("hostname")
    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    /**
     * SubjectAltNames contains one or more Subject Alternative Names. When specified the certificate served from the backend MUST have at least one Subject Alternate Name matching one of the specified SubjectAltNames.<br><p> <br><p> Support: Extended
     */
    @JsonProperty("subjectAltNames")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<SubjectAltName> getSubjectAltNames() {
        return subjectAltNames;
    }

    /**
     * SubjectAltNames contains one or more Subject Alternative Names. When specified the certificate served from the backend MUST have at least one Subject Alternate Name matching one of the specified SubjectAltNames.<br><p> <br><p> Support: Extended
     */
    @JsonProperty("subjectAltNames")
    public void setSubjectAltNames(List<SubjectAltName> subjectAltNames) {
        this.subjectAltNames = subjectAltNames;
    }

    /**
     * WellKnownCACertificates specifies whether a well-known set of CA certificates may be used in the TLS handshake between the gateway and backend pod.<br><p> <br><p> If WellKnownCACertificates is unspecified or empty (""), then CACertificateRefs must be specified with at least one entry for a valid configuration. Only one of CACertificateRefs or WellKnownCACertificates may be specified, not both. If an implementation does not support the WellKnownCACertificates field, or the supplied value is not recognized, the implementation MUST ensure the `Accepted` Condition on the BackendTLSPolicy is set to `status: False`, with a Reason `Invalid`.<br><p> <br><p> Valid values include: &#42; "System" - indicates that well-known system CA certificates should be used.<br><p> <br><p> Implementations MAY define their own sets of CA certificates. Such definitions MUST use an implementation-specific, prefixed name, such as `mycompany.com/my-custom-ca-certificates`.<br><p> <br><p> Support: Implementation-specific
     */
    @JsonProperty("wellKnownCACertificates")
    public String getWellKnownCACertificates() {
        return wellKnownCACertificates;
    }

    /**
     * WellKnownCACertificates specifies whether a well-known set of CA certificates may be used in the TLS handshake between the gateway and backend pod.<br><p> <br><p> If WellKnownCACertificates is unspecified or empty (""), then CACertificateRefs must be specified with at least one entry for a valid configuration. Only one of CACertificateRefs or WellKnownCACertificates may be specified, not both. If an implementation does not support the WellKnownCACertificates field, or the supplied value is not recognized, the implementation MUST ensure the `Accepted` Condition on the BackendTLSPolicy is set to `status: False`, with a Reason `Invalid`.<br><p> <br><p> Valid values include: &#42; "System" - indicates that well-known system CA certificates should be used.<br><p> <br><p> Implementations MAY define their own sets of CA certificates. Such definitions MUST use an implementation-specific, prefixed name, such as `mycompany.com/my-custom-ca-certificates`.<br><p> <br><p> Support: Implementation-specific
     */
    @JsonProperty("wellKnownCACertificates")
    public void setWellKnownCACertificates(String wellKnownCACertificates) {
        this.wellKnownCACertificates = wellKnownCACertificates;
    }

    @JsonIgnore
    public BackendTLSPolicyValidationBuilder edit() {
        return new BackendTLSPolicyValidationBuilder(this);
    }

    @JsonIgnore
    public BackendTLSPolicyValidationBuilder toBuilder() {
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
    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BackendTLSPolicyValidation)) {
            return false;
        }
        BackendTLSPolicyValidation other = (BackendTLSPolicyValidation) o;
        if (!other.canEqual(this)) {
            return false;
        }
        Object this$caCertificateRefs = this.getCaCertificateRefs();
        Object other$caCertificateRefs = other.getCaCertificateRefs();
        if (this$caCertificateRefs == null ? other$caCertificateRefs != null : !this$caCertificateRefs.equals(other$caCertificateRefs)) {
            return false;
        }
        Object this$hostname = this.getHostname();
        Object other$hostname = other.getHostname();
        if (this$hostname == null ? other$hostname != null : !this$hostname.equals(other$hostname)) {
            return false;
        }
        Object this$subjectAltNames = this.getSubjectAltNames();
        Object other$subjectAltNames = other.getSubjectAltNames();
        if (this$subjectAltNames == null ? other$subjectAltNames != null : !this$subjectAltNames.equals(other$subjectAltNames)) {
            return false;
        }
        Object this$wellKnownCACertificates = this.getWellKnownCACertificates();
        Object other$wellKnownCACertificates = other.getWellKnownCACertificates();
        if (this$wellKnownCACertificates == null ? other$wellKnownCACertificates != null : !this$wellKnownCACertificates.equals(other$wellKnownCACertificates)) {
            return false;
        }
        Object this$additionalProperties = this.getAdditionalProperties();
        Object other$additionalProperties = other.getAdditionalProperties();
        if (this$additionalProperties == null ? other$additionalProperties != null : !this$additionalProperties.equals(other$additionalProperties)) {
            return false;
        }
        return true;
    }

    protected boolean canEqual(Object other) {
        return other instanceof BackendTLSPolicyValidation;
    }

    @Override
    public int hashCode() {
        final int prime = 59;
        int result = 1;
        Object $caCertificateRefs = this.getCaCertificateRefs();
        result = result * prime + ($caCertificateRefs == null ? 43 : $caCertificateRefs.hashCode());
        Object $hostname = this.getHostname();
        result = result * prime + ($hostname == null ? 43 : $hostname.hashCode());
        Object $subjectAltNames = this.getSubjectAltNames();
        result = result * prime + ($subjectAltNames == null ? 43 : $subjectAltNames.hashCode());
        Object $wellKnownCACertificates = this.getWellKnownCACertificates();
        result = result * prime + ($wellKnownCACertificates == null ? 43 : $wellKnownCACertificates.hashCode());
        Object $additionalProperties = this.getAdditionalProperties();
        result = result * prime + ($additionalProperties == null ? 43 : $additionalProperties.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "BackendTLSPolicyValidation(" + "caCertificateRefs=" + this.getCaCertificateRefs() + ", hostname=" + this.getHostname() + ", subjectAltNames=" + this.getSubjectAltNames() + ", wellKnownCACertificates=" + this.getWellKnownCACertificates() + ", additionalProperties=" + this.getAdditionalProperties() + ")";
    }

}
