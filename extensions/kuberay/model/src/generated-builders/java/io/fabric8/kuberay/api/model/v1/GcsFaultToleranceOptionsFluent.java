package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class GcsFaultToleranceOptionsFluent<A extends io.fabric8.kuberay.api.model.v1.GcsFaultToleranceOptionsFluent<A>> extends BaseFluent<A>{

  private ActivePassiveHeadOptionsBuilder activePassiveHeadOptions;
  private Map<String,Object> additionalProperties;
  private String backend;
  private String externalStorageNamespace;
  private String redisAddress;
  private RedisCredentialBuilder redisPassword;
  private RedisCredentialBuilder redisUsername;
  private GcsEmbeddedStorageBuilder storage;

  public GcsFaultToleranceOptionsFluent() {
  }
  
  public GcsFaultToleranceOptionsFluent(GcsFaultToleranceOptions instance) {
    this.copyInstance(instance);
  }

  public A addToAdditionalProperties(Map<String,Object> map) {
    if (this.additionalProperties == null && map != null) {
      this.additionalProperties = new LinkedHashMap();
    }
    if (map != null) {
      this.additionalProperties.putAll(map);
    }
    return (A) this;
  }
  
  public A addToAdditionalProperties(String key,Object value) {
    if (this.additionalProperties == null && key != null && value != null) {
      this.additionalProperties = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.additionalProperties.put(key, value);
    }
    return (A) this;
  }
  
  public ActivePassiveHeadOptions buildActivePassiveHeadOptions() {
    return this.activePassiveHeadOptions != null ? this.activePassiveHeadOptions.build() : null;
  }
  
  public RedisCredential buildRedisPassword() {
    return this.redisPassword != null ? this.redisPassword.build() : null;
  }
  
  public RedisCredential buildRedisUsername() {
    return this.redisUsername != null ? this.redisUsername.build() : null;
  }
  
  public GcsEmbeddedStorage buildStorage() {
    return this.storage != null ? this.storage.build() : null;
  }
  
  protected void copyInstance(GcsFaultToleranceOptions instance) {
    instance = instance != null ? instance : new GcsFaultToleranceOptions();
    if (instance != null) {
        this.withActivePassiveHeadOptions(instance.getActivePassiveHeadOptions());
        this.withBackend(instance.getBackend());
        this.withExternalStorageNamespace(instance.getExternalStorageNamespace());
        this.withRedisAddress(instance.getRedisAddress());
        this.withRedisPassword(instance.getRedisPassword());
        this.withRedisUsername(instance.getRedisUsername());
        this.withStorage(instance.getStorage());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public ActivePassiveHeadOptionsNested<A> editActivePassiveHeadOptions() {
    return this.withNewActivePassiveHeadOptionsLike(Optional.ofNullable(this.buildActivePassiveHeadOptions()).orElse(null));
  }
  
  public ActivePassiveHeadOptionsNested<A> editOrNewActivePassiveHeadOptions() {
    return this.withNewActivePassiveHeadOptionsLike(Optional.ofNullable(this.buildActivePassiveHeadOptions()).orElse(new ActivePassiveHeadOptionsBuilder().build()));
  }
  
  public ActivePassiveHeadOptionsNested<A> editOrNewActivePassiveHeadOptionsLike(ActivePassiveHeadOptions item) {
    return this.withNewActivePassiveHeadOptionsLike(Optional.ofNullable(this.buildActivePassiveHeadOptions()).orElse(item));
  }
  
  public RedisPasswordNested<A> editOrNewRedisPassword() {
    return this.withNewRedisPasswordLike(Optional.ofNullable(this.buildRedisPassword()).orElse(new RedisCredentialBuilder().build()));
  }
  
  public RedisPasswordNested<A> editOrNewRedisPasswordLike(RedisCredential item) {
    return this.withNewRedisPasswordLike(Optional.ofNullable(this.buildRedisPassword()).orElse(item));
  }
  
  public RedisUsernameNested<A> editOrNewRedisUsername() {
    return this.withNewRedisUsernameLike(Optional.ofNullable(this.buildRedisUsername()).orElse(new RedisCredentialBuilder().build()));
  }
  
  public RedisUsernameNested<A> editOrNewRedisUsernameLike(RedisCredential item) {
    return this.withNewRedisUsernameLike(Optional.ofNullable(this.buildRedisUsername()).orElse(item));
  }
  
  public StorageNested<A> editOrNewStorage() {
    return this.withNewStorageLike(Optional.ofNullable(this.buildStorage()).orElse(new GcsEmbeddedStorageBuilder().build()));
  }
  
  public StorageNested<A> editOrNewStorageLike(GcsEmbeddedStorage item) {
    return this.withNewStorageLike(Optional.ofNullable(this.buildStorage()).orElse(item));
  }
  
  public RedisPasswordNested<A> editRedisPassword() {
    return this.withNewRedisPasswordLike(Optional.ofNullable(this.buildRedisPassword()).orElse(null));
  }
  
  public RedisUsernameNested<A> editRedisUsername() {
    return this.withNewRedisUsernameLike(Optional.ofNullable(this.buildRedisUsername()).orElse(null));
  }
  
  public StorageNested<A> editStorage() {
    return this.withNewStorageLike(Optional.ofNullable(this.buildStorage()).orElse(null));
  }
  
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || this.getClass() != o.getClass()) {
      return false;
    }
    if (!(super.equals(o))) {
      return false;
    }
    GcsFaultToleranceOptionsFluent that = (GcsFaultToleranceOptionsFluent) o;
    if (!(Objects.equals(activePassiveHeadOptions, that.activePassiveHeadOptions))) {
      return false;
    }
    if (!(Objects.equals(backend, that.backend))) {
      return false;
    }
    if (!(Objects.equals(externalStorageNamespace, that.externalStorageNamespace))) {
      return false;
    }
    if (!(Objects.equals(redisAddress, that.redisAddress))) {
      return false;
    }
    if (!(Objects.equals(redisPassword, that.redisPassword))) {
      return false;
    }
    if (!(Objects.equals(redisUsername, that.redisUsername))) {
      return false;
    }
    if (!(Objects.equals(storage, that.storage))) {
      return false;
    }
    if (!(Objects.equals(additionalProperties, that.additionalProperties))) {
      return false;
    }
    return true;
  }
  
  public Map<String,Object> getAdditionalProperties() {
    return this.additionalProperties;
  }
  
  public String getBackend() {
    return this.backend;
  }
  
  public String getExternalStorageNamespace() {
    return this.externalStorageNamespace;
  }
  
  public String getRedisAddress() {
    return this.redisAddress;
  }
  
  public boolean hasActivePassiveHeadOptions() {
    return this.activePassiveHeadOptions != null;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasBackend() {
    return this.backend != null;
  }
  
  public boolean hasExternalStorageNamespace() {
    return this.externalStorageNamespace != null;
  }
  
  public boolean hasRedisAddress() {
    return this.redisAddress != null;
  }
  
  public boolean hasRedisPassword() {
    return this.redisPassword != null;
  }
  
  public boolean hasRedisUsername() {
    return this.redisUsername != null;
  }
  
  public boolean hasStorage() {
    return this.storage != null;
  }
  
  public int hashCode() {
    return Objects.hash(activePassiveHeadOptions, backend, externalStorageNamespace, redisAddress, redisPassword, redisUsername, storage, additionalProperties);
  }
  
  public A removeFromAdditionalProperties(String key) {
    if (this.additionalProperties == null) {
      return (A) this;
    }
    if (key != null && this.additionalProperties != null) {
      this.additionalProperties.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromAdditionalProperties(Map<String,Object> map) {
    if (this.additionalProperties == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.additionalProperties != null) {
          this.additionalProperties.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(activePassiveHeadOptions == null)) {
        sb.append("activePassiveHeadOptions:");
        sb.append(activePassiveHeadOptions);
        sb.append(",");
    }
    if (!(backend == null)) {
        sb.append("backend:");
        sb.append(backend);
        sb.append(",");
    }
    if (!(externalStorageNamespace == null)) {
        sb.append("externalStorageNamespace:");
        sb.append(externalStorageNamespace);
        sb.append(",");
    }
    if (!(redisAddress == null)) {
        sb.append("redisAddress:");
        sb.append(redisAddress);
        sb.append(",");
    }
    if (!(redisPassword == null)) {
        sb.append("redisPassword:");
        sb.append(redisPassword);
        sb.append(",");
    }
    if (!(redisUsername == null)) {
        sb.append("redisUsername:");
        sb.append(redisUsername);
        sb.append(",");
    }
    if (!(storage == null)) {
        sb.append("storage:");
        sb.append(storage);
        sb.append(",");
    }
    if (!(additionalProperties == null) && !(additionalProperties.isEmpty())) {
        sb.append("additionalProperties:");
        sb.append(additionalProperties);
    }
    sb.append("}");
    return sb.toString();
  }
  
  public A withActivePassiveHeadOptions(ActivePassiveHeadOptions activePassiveHeadOptions) {
    this._visitables.remove("activePassiveHeadOptions");
    if (activePassiveHeadOptions != null) {
        this.activePassiveHeadOptions = new ActivePassiveHeadOptionsBuilder(activePassiveHeadOptions);
        this._visitables.get("activePassiveHeadOptions").add(this.activePassiveHeadOptions);
    } else {
        this.activePassiveHeadOptions = null;
        this._visitables.get("activePassiveHeadOptions").remove(this.activePassiveHeadOptions);
    }
    return (A) this;
  }
  
  public <K,V>A withAdditionalProperties(Map<String,Object> additionalProperties) {
    if (additionalProperties == null) {
      this.additionalProperties = null;
    } else {
      this.additionalProperties = new LinkedHashMap(additionalProperties);
    }
    return (A) this;
  }
  
  public A withBackend(String backend) {
    this.backend = backend;
    return (A) this;
  }
  
  public A withExternalStorageNamespace(String externalStorageNamespace) {
    this.externalStorageNamespace = externalStorageNamespace;
    return (A) this;
  }
  
  public ActivePassiveHeadOptionsNested<A> withNewActivePassiveHeadOptions() {
    return new ActivePassiveHeadOptionsNested(null);
  }
  
  public A withNewActivePassiveHeadOptions(Boolean enabled,Integer leaseDurationSeconds,Integer renewDeadlineSeconds,Integer retryPeriodSeconds) {
    return (A) this.withActivePassiveHeadOptions(new ActivePassiveHeadOptions(enabled, leaseDurationSeconds, renewDeadlineSeconds, retryPeriodSeconds));
  }
  
  public ActivePassiveHeadOptionsNested<A> withNewActivePassiveHeadOptionsLike(ActivePassiveHeadOptions item) {
    return new ActivePassiveHeadOptionsNested(item);
  }
  
  public RedisPasswordNested<A> withNewRedisPassword() {
    return new RedisPasswordNested(null);
  }
  
  public RedisPasswordNested<A> withNewRedisPasswordLike(RedisCredential item) {
    return new RedisPasswordNested(item);
  }
  
  public RedisUsernameNested<A> withNewRedisUsername() {
    return new RedisUsernameNested(null);
  }
  
  public RedisUsernameNested<A> withNewRedisUsernameLike(RedisCredential item) {
    return new RedisUsernameNested(item);
  }
  
  public StorageNested<A> withNewStorage() {
    return new StorageNested(null);
  }
  
  public StorageNested<A> withNewStorageLike(GcsEmbeddedStorage item) {
    return new StorageNested(item);
  }
  
  public A withRedisAddress(String redisAddress) {
    this.redisAddress = redisAddress;
    return (A) this;
  }
  
  public A withRedisPassword(RedisCredential redisPassword) {
    this._visitables.remove("redisPassword");
    if (redisPassword != null) {
        this.redisPassword = new RedisCredentialBuilder(redisPassword);
        this._visitables.get("redisPassword").add(this.redisPassword);
    } else {
        this.redisPassword = null;
        this._visitables.get("redisPassword").remove(this.redisPassword);
    }
    return (A) this;
  }
  
  public A withRedisUsername(RedisCredential redisUsername) {
    this._visitables.remove("redisUsername");
    if (redisUsername != null) {
        this.redisUsername = new RedisCredentialBuilder(redisUsername);
        this._visitables.get("redisUsername").add(this.redisUsername);
    } else {
        this.redisUsername = null;
        this._visitables.get("redisUsername").remove(this.redisUsername);
    }
    return (A) this;
  }
  
  public A withStorage(GcsEmbeddedStorage storage) {
    this._visitables.remove("storage");
    if (storage != null) {
        this.storage = new GcsEmbeddedStorageBuilder(storage);
        this._visitables.get("storage").add(this.storage);
    } else {
        this.storage = null;
        this._visitables.get("storage").remove(this.storage);
    }
    return (A) this;
  }
  public class ActivePassiveHeadOptionsNested<N> extends ActivePassiveHeadOptionsFluent<ActivePassiveHeadOptionsNested<N>> implements Nested<N>{
  
    ActivePassiveHeadOptionsBuilder builder;
  
    ActivePassiveHeadOptionsNested(ActivePassiveHeadOptions item) {
      this.builder = new ActivePassiveHeadOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) GcsFaultToleranceOptionsFluent.this.withActivePassiveHeadOptions(builder.build());
    }
    
    public N endActivePassiveHeadOptions() {
      return and();
    }
    
  }
  public class RedisPasswordNested<N> extends RedisCredentialFluent<RedisPasswordNested<N>> implements Nested<N>{
  
    RedisCredentialBuilder builder;
  
    RedisPasswordNested(RedisCredential item) {
      this.builder = new RedisCredentialBuilder(this, item);
    }
  
    public N and() {
      return (N) GcsFaultToleranceOptionsFluent.this.withRedisPassword(builder.build());
    }
    
    public N endRedisPassword() {
      return and();
    }
    
  }
  public class RedisUsernameNested<N> extends RedisCredentialFluent<RedisUsernameNested<N>> implements Nested<N>{
  
    RedisCredentialBuilder builder;
  
    RedisUsernameNested(RedisCredential item) {
      this.builder = new RedisCredentialBuilder(this, item);
    }
  
    public N and() {
      return (N) GcsFaultToleranceOptionsFluent.this.withRedisUsername(builder.build());
    }
    
    public N endRedisUsername() {
      return and();
    }
    
  }
  public class StorageNested<N> extends GcsEmbeddedStorageFluent<StorageNested<N>> implements Nested<N>{
  
    GcsEmbeddedStorageBuilder builder;
  
    StorageNested(GcsEmbeddedStorage item) {
      this.builder = new GcsEmbeddedStorageBuilder(this, item);
    }
  
    public N and() {
      return (N) GcsFaultToleranceOptionsFluent.this.withStorage(builder.build());
    }
    
    public N endStorage() {
      return and();
    }
    
  }
}