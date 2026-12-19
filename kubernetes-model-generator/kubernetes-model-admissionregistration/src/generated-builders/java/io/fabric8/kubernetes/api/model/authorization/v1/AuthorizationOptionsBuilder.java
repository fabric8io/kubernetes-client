package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class AuthorizationOptionsBuilder extends AuthorizationOptionsFluent<AuthorizationOptionsBuilder> implements VisitableBuilder<AuthorizationOptions,AuthorizationOptionsBuilder>{

  AuthorizationOptionsFluent<?> fluent;

  public AuthorizationOptionsBuilder() {
    this(new AuthorizationOptions());
  }
  
  public AuthorizationOptionsBuilder(AuthorizationOptionsFluent<?> fluent) {
    this(fluent, new AuthorizationOptions());
  }
  
  public AuthorizationOptionsBuilder(AuthorizationOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public AuthorizationOptionsBuilder(AuthorizationOptionsFluent<?> fluent,AuthorizationOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public AuthorizationOptions build() {
    AuthorizationOptions buildable = new AuthorizationOptions(fluent.getHandledDecisionTypes());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}