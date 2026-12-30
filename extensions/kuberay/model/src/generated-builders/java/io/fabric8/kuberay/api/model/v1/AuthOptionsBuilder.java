package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class AuthOptionsBuilder extends AuthOptionsFluent<AuthOptionsBuilder> implements VisitableBuilder<AuthOptions,AuthOptionsBuilder>{

  AuthOptionsFluent<?> fluent;

  public AuthOptionsBuilder() {
    this(new AuthOptions());
  }
  
  public AuthOptionsBuilder(AuthOptionsFluent<?> fluent) {
    this(fluent, new AuthOptions());
  }
  
  public AuthOptionsBuilder(AuthOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public AuthOptionsBuilder(AuthOptionsFluent<?> fluent,AuthOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public AuthOptions build() {
    AuthOptions buildable = new AuthOptions(fluent.getEnableK8sTokenAuth(), fluent.getMode(), fluent.getSecretName());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}