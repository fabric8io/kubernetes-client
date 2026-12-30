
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
 * AuthOptions defines the authentication options for a RayCluster.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "enableK8sTokenAuth",
    "mode",
    "secretName"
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
public class AuthOptions implements Editable<AuthOptionsBuilder>, KubernetesResource
{

    @JsonProperty("enableK8sTokenAuth")
    private Boolean enableK8sTokenAuth;
    @JsonProperty("mode")
    private String mode;
    @JsonProperty("secretName")
    private String secretName;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public AuthOptions() {
    }

    public AuthOptions(Boolean enableK8sTokenAuth, String mode, String secretName) {
        super();
        this.enableK8sTokenAuth = enableK8sTokenAuth;
        this.mode = mode;
        this.secretName = secretName;
    }

    /**
     * EnableK8sTokenAuth enables Kubernetes-delegated token authentication. When true, the RAY_ENABLE_K8S_TOKEN_AUTH environment variable is set to "true" across all Ray Pods, and Ray will delegate authentication to the K8s API server.<br><p> <br><p> NOTE: The Kubernetes ServiceAccount token mounted to Raylets must be granted the `ray:write` custom verb via RBAC for this to function correctly.<br><p> <br><p> WARNING: This feature is intended for standalone RayCluster objects and is currently unsupported for RayJob or RayService resources.
     */
    @JsonProperty("enableK8sTokenAuth")
    public Boolean getEnableK8sTokenAuth() {
        return enableK8sTokenAuth;
    }

    /**
     * EnableK8sTokenAuth enables Kubernetes-delegated token authentication. When true, the RAY_ENABLE_K8S_TOKEN_AUTH environment variable is set to "true" across all Ray Pods, and Ray will delegate authentication to the K8s API server.<br><p> <br><p> NOTE: The Kubernetes ServiceAccount token mounted to Raylets must be granted the `ray:write` custom verb via RBAC for this to function correctly.<br><p> <br><p> WARNING: This feature is intended for standalone RayCluster objects and is currently unsupported for RayJob or RayService resources.
     */
    @JsonProperty("enableK8sTokenAuth")
    public void setEnableK8sTokenAuth(Boolean enableK8sTokenAuth) {
        this.enableK8sTokenAuth = enableK8sTokenAuth;
    }

    /**
     * Mode specifies the authentication mode. Supported values are "disabled" and "token". Defaults to "token".
     */
    @JsonProperty("mode")
    public String getMode() {
        return mode;
    }

    /**
     * Mode specifies the authentication mode. Supported values are "disabled" and "token". Defaults to "token".
     */
    @JsonProperty("mode")
    public void setMode(String mode) {
        this.mode = mode;
    }

    /**
     * SecretName is the name of the Secret that contains the authentication token. If set, KubeRay will skip generating a Secret object per RayCluster containing a token. The Secret must have a data key `auth_token` that contains the value of the token.
     */
    @JsonProperty("secretName")
    public String getSecretName() {
        return secretName;
    }

    /**
     * SecretName is the name of the Secret that contains the authentication token. If set, KubeRay will skip generating a Secret object per RayCluster containing a token. The Secret must have a data key `auth_token` that contains the value of the token.
     */
    @JsonProperty("secretName")
    public void setSecretName(String secretName) {
        this.secretName = secretName;
    }

    @JsonIgnore
    public AuthOptionsBuilder edit() {
        return new AuthOptionsBuilder(this);
    }

    @JsonIgnore
    public AuthOptionsBuilder toBuilder() {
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
