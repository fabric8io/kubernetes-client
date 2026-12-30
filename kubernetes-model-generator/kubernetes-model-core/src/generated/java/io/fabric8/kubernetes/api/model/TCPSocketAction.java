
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
 * TCPSocketAction describes an action based on opening a socket
 */
@JsonDeserialize(using = tools.jackson.databind.ValueDeserializer.None.class)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "host",
    "port"
})
@ToString
@EqualsAndHashCode
@Accessors(prefix = {
    "_",
    ""
})
@Buildable(editableEnabled = false, validationEnabled = false, generateBuilderPackage = false, lazyCollectionInitEnabled = false, builderPackage = "io.fabric8.kubernetes.api.builder")
@Generated("io.fabric8.kubernetes.schema.generator.model.ModelGenerator")
public class TCPSocketAction implements Editable<TCPSocketActionBuilder>, KubernetesResource
{

    @JsonProperty("host")
    private String host;
    @JsonProperty("port")
    private IntOrString port;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * No args constructor for use in serialization
     */
    public TCPSocketAction() {
    }

    public TCPSocketAction(String host, IntOrString port) {
        super();
        this.host = host;
        this.port = port;
    }

    /**
     * host is the optional host name to connect to, defaults to the pod IP.
     */
    @JsonProperty("host")
    public String getHost() {
        return host;
    }

    /**
     * host is the optional host name to connect to, defaults to the pod IP.
     */
    @JsonProperty("host")
    public void setHost(String host) {
        this.host = host;
    }

    /**
     * TCPSocketAction describes an action based on opening a socket
     */
    @JsonProperty("port")
    public IntOrString getPort() {
        return port;
    }

    /**
     * TCPSocketAction describes an action based on opening a socket
     */
    @JsonProperty("port")
    public void setPort(IntOrString port) {
        this.port = port;
    }

    @JsonIgnore
    public TCPSocketActionBuilder edit() {
        return new TCPSocketActionBuilder(this);
    }

    @JsonIgnore
    public TCPSocketActionBuilder toBuilder() {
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
