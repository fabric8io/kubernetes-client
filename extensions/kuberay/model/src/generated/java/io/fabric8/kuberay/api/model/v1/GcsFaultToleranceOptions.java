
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
 * GcsFaultToleranceOptions contains configs for GCS FT
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "activePassiveHeadOptions",
    "backend",
    "externalStorageNamespace",
    "redisAddress",
    "redisPassword",
    "redisUsername",
    "storage"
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
public class GcsFaultToleranceOptions implements Editable<GcsFaultToleranceOptionsBuilder>, KubernetesResource
{

    @JsonProperty("activePassiveHeadOptions")
    private ActivePassiveHeadOptions activePassiveHeadOptions;
    @JsonProperty("backend")
    private String backend;
    @JsonProperty("externalStorageNamespace")
    private String externalStorageNamespace;
    @JsonProperty("redisAddress")
    private String redisAddress;
    @JsonProperty("redisPassword")
    private RedisCredential redisPassword;
    @JsonProperty("redisUsername")
    private RedisCredential redisUsername;
    @JsonProperty("storage")
    private GcsEmbeddedStorage storage;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public GcsFaultToleranceOptions() {
    }

    public GcsFaultToleranceOptions(ActivePassiveHeadOptions activePassiveHeadOptions, String backend, String externalStorageNamespace, String redisAddress, RedisCredential redisPassword, RedisCredential redisUsername, GcsEmbeddedStorage storage) {
        super();
        this.activePassiveHeadOptions = activePassiveHeadOptions;
        this.backend = backend;
        this.externalStorageNamespace = externalStorageNamespace;
        this.redisAddress = redisAddress;
        this.redisPassword = redisPassword;
        this.redisUsername = redisUsername;
        this.storage = storage;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("activePassiveHeadOptions")
    public ActivePassiveHeadOptions getActivePassiveHeadOptions() {
        return activePassiveHeadOptions;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("activePassiveHeadOptions")
    public void setActivePassiveHeadOptions(ActivePassiveHeadOptions activePassiveHeadOptions) {
        this.activePassiveHeadOptions = activePassiveHeadOptions;
    }

    /**
     * Backend selects the GCS FT persistence backend. Defaults to "redis" for backward compatibility. Immutable: the backend cannot be switched on an existing RayCluster (doing so would swap the entire GCS store and head-Pod wiring, losing fault-tolerance state).
     */
    @JsonProperty("backend")
    public String getBackend() {
        return backend;
    }

    /**
     * Backend selects the GCS FT persistence backend. Defaults to "redis" for backward compatibility. Immutable: the backend cannot be switched on an existing RayCluster (doing so would swap the entire GCS store and head-Pod wiring, losing fault-tolerance state).
     */
    @JsonProperty("backend")
    public void setBackend(String backend) {
        this.backend = backend;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("externalStorageNamespace")
    public String getExternalStorageNamespace() {
        return externalStorageNamespace;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("externalStorageNamespace")
    public void setExternalStorageNamespace(String externalStorageNamespace) {
        this.externalStorageNamespace = externalStorageNamespace;
    }

    /**
     * RedisAddress is the address of the external Redis service. Required when Backend is "redis"; must be empty for "rocksdb".
     */
    @JsonProperty("redisAddress")
    public String getRedisAddress() {
        return redisAddress;
    }

    /**
     * RedisAddress is the address of the external Redis service. Required when Backend is "redis"; must be empty for "rocksdb".
     */
    @JsonProperty("redisAddress")
    public void setRedisAddress(String redisAddress) {
        this.redisAddress = redisAddress;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("redisPassword")
    public RedisCredential getRedisPassword() {
        return redisPassword;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("redisPassword")
    public void setRedisPassword(RedisCredential redisPassword) {
        this.redisPassword = redisPassword;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("redisUsername")
    public RedisCredential getRedisUsername() {
        return redisUsername;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("redisUsername")
    public void setRedisUsername(RedisCredential redisUsername) {
        this.redisUsername = redisUsername;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("storage")
    public GcsEmbeddedStorage getStorage() {
        return storage;
    }

    /**
     * GcsFaultToleranceOptions contains configs for GCS FT
     */
    @JsonProperty("storage")
    public void setStorage(GcsEmbeddedStorage storage) {
        this.storage = storage;
    }

    @JsonIgnore
    public GcsFaultToleranceOptionsBuilder edit() {
        return new GcsFaultToleranceOptionsBuilder(this);
    }

    @JsonIgnore
    public GcsFaultToleranceOptionsBuilder toBuilder() {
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
