package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RedisCredentialBuilder extends RedisCredentialFluent<RedisCredentialBuilder> implements VisitableBuilder<RedisCredential,RedisCredentialBuilder>{

  RedisCredentialFluent<?> fluent;

  public RedisCredentialBuilder() {
    this(new RedisCredential());
  }
  
  public RedisCredentialBuilder(RedisCredentialFluent<?> fluent) {
    this(fluent, new RedisCredential());
  }
  
  public RedisCredentialBuilder(RedisCredential instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RedisCredentialBuilder(RedisCredentialFluent<?> fluent,RedisCredential instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RedisCredential build() {
    RedisCredential buildable = new RedisCredential(fluent.getValue(), fluent.getValueFrom());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}