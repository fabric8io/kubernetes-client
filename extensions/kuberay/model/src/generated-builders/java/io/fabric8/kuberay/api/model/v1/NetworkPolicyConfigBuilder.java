package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class NetworkPolicyConfigBuilder extends NetworkPolicyConfigFluent<NetworkPolicyConfigBuilder> implements VisitableBuilder<NetworkPolicyConfig,NetworkPolicyConfigBuilder>{

  NetworkPolicyConfigFluent<?> fluent;

  public NetworkPolicyConfigBuilder() {
    this(new NetworkPolicyConfig());
  }
  
  public NetworkPolicyConfigBuilder(NetworkPolicyConfigFluent<?> fluent) {
    this(fluent, new NetworkPolicyConfig());
  }
  
  public NetworkPolicyConfigBuilder(NetworkPolicyConfig instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public NetworkPolicyConfigBuilder(NetworkPolicyConfigFluent<?> fluent,NetworkPolicyConfig instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public NetworkPolicyConfig build() {
    NetworkPolicyConfig buildable = new NetworkPolicyConfig(fluent.buildHead(), fluent.getMode(), fluent.buildWorker(), fluent.buildWorkerGroups());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}