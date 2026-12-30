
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
import io.fabric8.kubernetes.api.model.Quantity;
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
 * GcsEmbeddedStorage configures the PVC backing the embedded RocksDB store.<br><p> <br><p> RocksDB tolerates only a single writer at a time. The operator mounts the volume on the head Pod but does not itself enforce mutual exclusion, so when a volume can be attached to more than one Pod concurrently (see AccessModes) the caller is responsible for ensuring only one Ray head writes to it at a time.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "accessModes",
    "claimName",
    "deletionPolicy",
    "size",
    "storageClassName",
    "subPath"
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
public class GcsEmbeddedStorage implements Editable<GcsEmbeddedStorageBuilder>, KubernetesResource
{

    @JsonProperty("accessModes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<String> accessModes = new ArrayList<>();
    @JsonProperty("claimName")
    private String claimName;
    @JsonProperty("deletionPolicy")
    private String deletionPolicy;
    @JsonProperty("size")
    private Quantity size;
    @JsonProperty("storageClassName")
    private String storageClassName;
    @JsonProperty("subPath")
    private String subPath;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public GcsEmbeddedStorage() {
    }

    public GcsEmbeddedStorage(List<String> accessModes, String claimName, String deletionPolicy, Quantity size, String storageClassName, String subPath) {
        super();
        this.accessModes = accessModes;
        this.claimName = claimName;
        this.deletionPolicy = deletionPolicy;
        this.size = size;
        this.storageClassName = storageClassName;
        this.subPath = subPath;
    }

    /**
     * AccessModes for the operator-managed PVC. Defaults to [ReadWriteOnce]. Ignored when ClaimName is set.<br><p> <br><p> ReadWriteOnce is the sane default for a standalone RayCluster (one head Pod attaches at a time). ReadWriteMany is a valid choice when you need the volume attached to multiple Pods concurrently (e.g. to overlap the old and new head during a RayService upgrade); RocksDB still requires that only one of them writes at a time, which you must coordinate externally.
     */
    @JsonProperty("accessModes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    public List<String> getAccessModes() {
        return accessModes;
    }

    /**
     * AccessModes for the operator-managed PVC. Defaults to [ReadWriteOnce]. Ignored when ClaimName is set.<br><p> <br><p> ReadWriteOnce is the sane default for a standalone RayCluster (one head Pod attaches at a time). ReadWriteMany is a valid choice when you need the volume attached to multiple Pods concurrently (e.g. to overlap the old and new head during a RayService upgrade); RocksDB still requires that only one of them writes at a time, which you must coordinate externally.
     */
    @JsonProperty("accessModes")
    public void setAccessModes(List<String> accessModes) {
        this.accessModes = accessModes;
    }

    /**
     * ClaimName is the name of an existing, user-provided PersistentVolumeClaim to use as the RocksDB store ("bring your own" PVC). When set, the operator consumes that PVC as-is: it does not create, delete, resize, or set ownerReferences on it -- the user owns its entire lifecycle. Mutually exclusive with Size/StorageClassName/AccessModes (those configure an operator-managed PVC, which is used instead when ClaimName is empty).<br><p> <br><p> This is the supported path for persisting GCS state across a RayService zero-downtime upgrade: point every RayService generation at the same claim. (An operator-managed PVC is keyed by and owned by the RayCluster, so it is not reused across upgrades.) Because the old and new head Pods overlap during a zero-downtime upgrade, the claim must permit concurrent attach (ReadWriteMany) with externally-coordinated single-writer semantics, or an active-passive handoff where only one Pod attaches at once.
     */
    @JsonProperty("claimName")
    public String getClaimName() {
        return claimName;
    }

    /**
     * ClaimName is the name of an existing, user-provided PersistentVolumeClaim to use as the RocksDB store ("bring your own" PVC). When set, the operator consumes that PVC as-is: it does not create, delete, resize, or set ownerReferences on it -- the user owns its entire lifecycle. Mutually exclusive with Size/StorageClassName/AccessModes (those configure an operator-managed PVC, which is used instead when ClaimName is empty).<br><p> <br><p> This is the supported path for persisting GCS state across a RayService zero-downtime upgrade: point every RayService generation at the same claim. (An operator-managed PVC is keyed by and owned by the RayCluster, so it is not reused across upgrades.) Because the old and new head Pods overlap during a zero-downtime upgrade, the claim must permit concurrent attach (ReadWriteMany) with externally-coordinated single-writer semantics, or an active-passive handoff where only one Pod attaches at once.
     */
    @JsonProperty("claimName")
    public void setClaimName(String claimName) {
        this.claimName = claimName;
    }

    /**
     * DeletionPolicy controls the lifecycle of the operator-managed PVC relative to the owning RayCluster. Defaults to DeleteWithCluster. Ignored when ClaimName is set (the operator never owns a bring-your-own PVC, so it is never deleted or retained by the operator).<br><p> <br><p> Recovery after Retain: a PVC left behind by a Retain delete can be recovered either by pointing a new cluster's ClaimName at it, or by recreating a RayCluster with the same name on the operator-managed path -- the operator adopts the existing {cluster}-gcs-pvc and reuses its RocksDB state. To start from a fresh store instead, delete the leftover PVC first.
     */
    @JsonProperty("deletionPolicy")
    public String getDeletionPolicy() {
        return deletionPolicy;
    }

    /**
     * DeletionPolicy controls the lifecycle of the operator-managed PVC relative to the owning RayCluster. Defaults to DeleteWithCluster. Ignored when ClaimName is set (the operator never owns a bring-your-own PVC, so it is never deleted or retained by the operator).<br><p> <br><p> Recovery after Retain: a PVC left behind by a Retain delete can be recovered either by pointing a new cluster's ClaimName at it, or by recreating a RayCluster with the same name on the operator-managed path -- the operator adopts the existing {cluster}-gcs-pvc and reuses its RocksDB state. To start from a fresh store instead, delete the leftover PVC first.
     */
    @JsonProperty("deletionPolicy")
    public void setDeletionPolicy(String deletionPolicy) {
        this.deletionPolicy = deletionPolicy;
    }

    /**
     * GcsEmbeddedStorage configures the PVC backing the embedded RocksDB store.<br><p> <br><p> RocksDB tolerates only a single writer at a time. The operator mounts the volume on the head Pod but does not itself enforce mutual exclusion, so when a volume can be attached to more than one Pod concurrently (see AccessModes) the caller is responsible for ensuring only one Ray head writes to it at a time.
     */
    @JsonProperty("size")
    public Quantity getSize() {
        return size;
    }

    /**
     * GcsEmbeddedStorage configures the PVC backing the embedded RocksDB store.<br><p> <br><p> RocksDB tolerates only a single writer at a time. The operator mounts the volume on the head Pod but does not itself enforce mutual exclusion, so when a volume can be attached to more than one Pod concurrently (see AccessModes) the caller is responsible for ensuring only one Ray head writes to it at a time.
     */
    @JsonProperty("size")
    public void setSize(Quantity size) {
        this.size = size;
    }

    /**
     * StorageClassName for the operator-managed PVC. Uses the cluster default StorageClass when omitted. Ignored when ClaimName is set.
     */
    @JsonProperty("storageClassName")
    public String getStorageClassName() {
        return storageClassName;
    }

    /**
     * StorageClassName for the operator-managed PVC. Uses the cluster default StorageClass when omitted. Ignored when ClaimName is set.
     */
    @JsonProperty("storageClassName")
    public void setStorageClassName(String storageClassName) {
        this.storageClassName = storageClassName;
    }

    /**
     * SubPath mounts a subdirectory of the volume instead of its root.
     */
    @JsonProperty("subPath")
    public String getSubPath() {
        return subPath;
    }

    /**
     * SubPath mounts a subdirectory of the volume instead of its root.
     */
    @JsonProperty("subPath")
    public void setSubPath(String subPath) {
        this.subPath = subPath;
    }

    @JsonIgnore
    public GcsEmbeddedStorageBuilder edit() {
        return new GcsEmbeddedStorageBuilder(this);
    }

    @JsonIgnore
    public GcsEmbeddedStorageBuilder toBuilder() {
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
