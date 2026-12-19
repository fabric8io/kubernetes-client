
package io.fabric8.kubernetes.api.model;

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
import io.sundr.builder.annotations.Buildable;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * SecurityProfileOCI references a security profile stored as an artifact in an OCI registry, with an optional base profile.
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "baseProfile",
    "ref"
})
@ToString
@EqualsAndHashCode
@Accessors(prefix = {
    "_",
    ""
})
@Buildable(editableEnabled = false, validationEnabled = false, generateBuilderPackage = false, lazyCollectionInitEnabled = false, builderPackage = "io.fabric8.kubernetes.api.builder")
@Generated("io.fabric8.kubernetes.schema.generator.model.ModelGenerator")
public class SecurityProfileOCI implements Editable<SecurityProfileOCIBuilder>, KubernetesResource
{

    @JsonProperty("baseProfile")
    private SecurityProfileOCIBase baseProfile;
    @JsonProperty("ref")
    private String ref;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public SecurityProfileOCI() {
    }

    public SecurityProfileOCI(SecurityProfileOCIBase baseProfile, String ref) {
        super();
        this.baseProfile = baseProfile;
        this.ref = ref;
    }

    /**
     * SecurityProfileOCI references a security profile stored as an artifact in an OCI registry, with an optional base profile.
     */
    @JsonProperty("baseProfile")
    public SecurityProfileOCIBase getBaseProfile() {
        return baseProfile;
    }

    /**
     * SecurityProfileOCI references a security profile stored as an artifact in an OCI registry, with an optional base profile.
     */
    @JsonProperty("baseProfile")
    public void setBaseProfile(SecurityProfileOCIBase baseProfile) {
        this.baseProfile = baseProfile;
    }

    /**
     * ref is the OCI reference of the profile. It must be a digest-pinned reference in canonical form, registry/repository@&lt;algorithm&gt;:&lt;digest&gt;, with the registry spelled out (for example docker.io/library/profile, not profile or docker.io/profile). Tags are rejected. The digest algorithm must be sha256, sha384, or sha512. The maximum length is 1024 characters. Pull secrets are assembled in the same way as for the container image by looking up node credentials, service account image pull secrets, and pod spec image pull secrets.
     */
    @JsonProperty("ref")
    public String getRef() {
        return ref;
    }

    /**
     * ref is the OCI reference of the profile. It must be a digest-pinned reference in canonical form, registry/repository@&lt;algorithm&gt;:&lt;digest&gt;, with the registry spelled out (for example docker.io/library/profile, not profile or docker.io/profile). Tags are rejected. The digest algorithm must be sha256, sha384, or sha512. The maximum length is 1024 characters. Pull secrets are assembled in the same way as for the container image by looking up node credentials, service account image pull secrets, and pod spec image pull secrets.
     */
    @JsonProperty("ref")
    public void setRef(String ref) {
        this.ref = ref;
    }

    @JsonIgnore
    public SecurityProfileOCIBuilder edit() {
        return new SecurityProfileOCIBuilder(this);
    }

    @JsonIgnore
    public SecurityProfileOCIBuilder toBuilder() {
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
