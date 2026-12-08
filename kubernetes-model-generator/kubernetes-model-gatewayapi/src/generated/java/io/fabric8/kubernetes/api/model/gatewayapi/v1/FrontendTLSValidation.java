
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
 * FrontendTLSValidation holds configuration information that can be used to validate the frontend initiating the TLS connection
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "caCertificateRefs",
    "mode"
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
public class FrontendTLSValidation implements Editable<FrontendTLSValidationBuilder>, KubernetesResource
{

    @JsonProperty("caCertificateRefs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<ObjectReference> caCertificateRefs = new ArrayList<>();
    @JsonProperty("mode")
    private String mode;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public FrontendTLSValidation() {
    }

    public FrontendTLSValidation(List<ObjectReference> caCertificateRefs, String mode) {
        super();
        this.caCertificateRefs = caCertificateRefs;
        this.mode = mode;
    }

    /**
     * CACertificateRefs contains one or more references to Kubernetes objects that contain a PEM-encoded TLS CA certificate bundle, which is used as a trust anchor to validate the certificates presented by the client.<br><p> <br><p> A CACertificateRef is invalid if:<br><p> <br><p> &#42; It refers to a resource that cannot be resolved (e.g., the<br><p>   referenced resource does not exist) or is misconfigured (e.g., a<br><p>   ConfigMap does not contain a key named `ca.crt`). In this case, the<br><p>   Reason on all matching HTTPS listeners must be set to `InvalidCACertificateRef`<br><p>   and the Message of the Condition must indicate which reference is invalid and why.<br><p> <br><p> &#42; It refers to an unknown or unsupported kind of resource. In this<br><p>   case, the Reason on all matching HTTPS listeners must be set to<br><p>   `InvalidCACertificateKind` and the Message of the Condition must explain<br><p>   which kind of resource is unknown or unsupported.<br><p> <br><p> &#42; It refers to a resource in another namespace UNLESS there is a<br><p>   ReferenceGrant in the target namespace that allows the CA<br><p>   certificate to be attached. If a ReferenceGrant does not allow this<br><p>   reference, the `ResolvedRefs` on all matching HTTPS listeners condition<br><p>   MUST be set with the Reason `RefNotPermitted`.<br><p> <br><p> &lt;gateway:experimental:description&gt; For cluster-scoped resources (such as ClusterTrustBundle), the `namespace` field MUST be unset. The implementation resolves the scope based on the kind. &lt;/gateway:experimental:description&gt;<br><p> <br><p> Implementations MAY choose to perform further validation of the certificate content (e.g., checking expiry or enforcing specific formats). In such cases, an implementation-specific Reason and Message MUST be set.<br><p> <br><p> In all cases, the implementation MUST ensure that the `ResolvedRefs` condition is set to `status: False` on all targeted listeners (i.e., listeners serving HTTPS on a matching port). The condition MUST include a Reason and Message that indicate the cause of the error. If ALL CACertificateRefs are invalid, the implementation MUST also ensure the `Accepted` condition on the listener is set to `status: False`, with the Reason `NoValidCACertificate`. Implementations MAY choose to support attaching multiple CA certificates to a listener, but this behavior is implementation-specific.<br><p> <br><p> Support: Core - A single reference to a Kubernetes ConfigMap, with the CA certificate in a key named `ca.crt`.<br><p> <br><p> &lt;gateway:experimental:description&gt; Support: Extended - References to ClusterTrustBundle (certificates.k8s.io), with `namespace` unset. &lt;/gateway:experimental:description&gt;<br><p> <br><p> Support: Implementation-specific - More than one reference, other kinds of resources, or a single reference that includes multiple certificates.<br><p> <br><p> &lt;gateway:experimental:validation:XValidation:message="ClusterTrustBundle references must not specify namespace",rule="self.all(r, !(r.group == 'certificates.k8s.io' &amp;&amp; r.kind == 'ClusterTrustBundle' &amp;&amp; has(r.namespace)))"&gt;
     */
    @JsonProperty("caCertificateRefs")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<ObjectReference> getCaCertificateRefs() {
        return caCertificateRefs;
    }

    /**
     * CACertificateRefs contains one or more references to Kubernetes objects that contain a PEM-encoded TLS CA certificate bundle, which is used as a trust anchor to validate the certificates presented by the client.<br><p> <br><p> A CACertificateRef is invalid if:<br><p> <br><p> &#42; It refers to a resource that cannot be resolved (e.g., the<br><p>   referenced resource does not exist) or is misconfigured (e.g., a<br><p>   ConfigMap does not contain a key named `ca.crt`). In this case, the<br><p>   Reason on all matching HTTPS listeners must be set to `InvalidCACertificateRef`<br><p>   and the Message of the Condition must indicate which reference is invalid and why.<br><p> <br><p> &#42; It refers to an unknown or unsupported kind of resource. In this<br><p>   case, the Reason on all matching HTTPS listeners must be set to<br><p>   `InvalidCACertificateKind` and the Message of the Condition must explain<br><p>   which kind of resource is unknown or unsupported.<br><p> <br><p> &#42; It refers to a resource in another namespace UNLESS there is a<br><p>   ReferenceGrant in the target namespace that allows the CA<br><p>   certificate to be attached. If a ReferenceGrant does not allow this<br><p>   reference, the `ResolvedRefs` on all matching HTTPS listeners condition<br><p>   MUST be set with the Reason `RefNotPermitted`.<br><p> <br><p> &lt;gateway:experimental:description&gt; For cluster-scoped resources (such as ClusterTrustBundle), the `namespace` field MUST be unset. The implementation resolves the scope based on the kind. &lt;/gateway:experimental:description&gt;<br><p> <br><p> Implementations MAY choose to perform further validation of the certificate content (e.g., checking expiry or enforcing specific formats). In such cases, an implementation-specific Reason and Message MUST be set.<br><p> <br><p> In all cases, the implementation MUST ensure that the `ResolvedRefs` condition is set to `status: False` on all targeted listeners (i.e., listeners serving HTTPS on a matching port). The condition MUST include a Reason and Message that indicate the cause of the error. If ALL CACertificateRefs are invalid, the implementation MUST also ensure the `Accepted` condition on the listener is set to `status: False`, with the Reason `NoValidCACertificate`. Implementations MAY choose to support attaching multiple CA certificates to a listener, but this behavior is implementation-specific.<br><p> <br><p> Support: Core - A single reference to a Kubernetes ConfigMap, with the CA certificate in a key named `ca.crt`.<br><p> <br><p> &lt;gateway:experimental:description&gt; Support: Extended - References to ClusterTrustBundle (certificates.k8s.io), with `namespace` unset. &lt;/gateway:experimental:description&gt;<br><p> <br><p> Support: Implementation-specific - More than one reference, other kinds of resources, or a single reference that includes multiple certificates.<br><p> <br><p> &lt;gateway:experimental:validation:XValidation:message="ClusterTrustBundle references must not specify namespace",rule="self.all(r, !(r.group == 'certificates.k8s.io' &amp;&amp; r.kind == 'ClusterTrustBundle' &amp;&amp; has(r.namespace)))"&gt;
     */
    @JsonProperty("caCertificateRefs")
    public void setCaCertificateRefs(List<ObjectReference> caCertificateRefs) {
        this.caCertificateRefs = caCertificateRefs;
    }

    /**
     * FrontendValidationMode defines the mode for validating the client certificate. There are two possible modes:<br><p> <br><p> - AllowValidOnly: In this mode, the gateway will accept connections only if<br><p>   the client presents a valid certificate. This certificate must successfully<br><p>   pass validation against the CA certificates specified in `CACertificateRefs`.<br><p> - AllowInsecureFallback: In this mode, the gateway will accept connections<br><p>   even if the client certificate is not presented or fails verification.<br><p> <br><p>   This approach delegates client authorization to the backend and introduce<br><p>   a significant security risk. It should be used in testing environments or<br><p>   on a temporary basis in non-testing environments.<br><p> <br><p> Defaults to AllowValidOnly.<br><p> <br><p> Support: Core
     */
    @JsonProperty("mode")
    public String getMode() {
        return mode;
    }

    /**
     * FrontendValidationMode defines the mode for validating the client certificate. There are two possible modes:<br><p> <br><p> - AllowValidOnly: In this mode, the gateway will accept connections only if<br><p>   the client presents a valid certificate. This certificate must successfully<br><p>   pass validation against the CA certificates specified in `CACertificateRefs`.<br><p> - AllowInsecureFallback: In this mode, the gateway will accept connections<br><p>   even if the client certificate is not presented or fails verification.<br><p> <br><p>   This approach delegates client authorization to the backend and introduce<br><p>   a significant security risk. It should be used in testing environments or<br><p>   on a temporary basis in non-testing environments.<br><p> <br><p> Defaults to AllowValidOnly.<br><p> <br><p> Support: Core
     */
    @JsonProperty("mode")
    public void setMode(String mode) {
        this.mode = mode;
    }

    @JsonIgnore
    public FrontendTLSValidationBuilder edit() {
        return new FrontendTLSValidationBuilder(this);
    }

    @JsonIgnore
    public FrontendTLSValidationBuilder toBuilder() {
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
        if (!(o instanceof FrontendTLSValidation)) {
            return false;
        }
        FrontendTLSValidation other = (FrontendTLSValidation) o;
        if (!other.canEqual(this)) {
            return false;
        }
        Object this$caCertificateRefs = this.getCaCertificateRefs();
        Object other$caCertificateRefs = other.getCaCertificateRefs();
        if (this$caCertificateRefs == null ? other$caCertificateRefs != null : !this$caCertificateRefs.equals(other$caCertificateRefs)) {
            return false;
        }
        Object this$mode = this.getMode();
        Object other$mode = other.getMode();
        if (this$mode == null ? other$mode != null : !this$mode.equals(other$mode)) {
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
        return other instanceof FrontendTLSValidation;
    }

    @Override
    public int hashCode() {
        final int prime = 59;
        int result = 1;
        Object $caCertificateRefs = this.getCaCertificateRefs();
        result = result * prime + ($caCertificateRefs == null ? 43 : $caCertificateRefs.hashCode());
        Object $mode = this.getMode();
        result = result * prime + ($mode == null ? 43 : $mode.hashCode());
        Object $additionalProperties = this.getAdditionalProperties();
        result = result * prime + ($additionalProperties == null ? 43 : $additionalProperties.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "FrontendTLSValidation(" + "caCertificateRefs=" + this.getCaCertificateRefs() + ", mode=" + this.getMode() + ", additionalProperties=" + this.getAdditionalProperties() + ")";
    }

}
