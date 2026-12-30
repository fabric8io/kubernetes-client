package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class NetworkPolicyRulesBuilder extends NetworkPolicyRulesFluent<NetworkPolicyRulesBuilder> implements VisitableBuilder<NetworkPolicyRules,NetworkPolicyRulesBuilder>{

  NetworkPolicyRulesFluent<?> fluent;

  public NetworkPolicyRulesBuilder() {
    this(new NetworkPolicyRules());
  }
  
  public NetworkPolicyRulesBuilder(NetworkPolicyRulesFluent<?> fluent) {
    this(fluent, new NetworkPolicyRules());
  }
  
  public NetworkPolicyRulesBuilder(NetworkPolicyRules instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public NetworkPolicyRulesBuilder(NetworkPolicyRulesFluent<?> fluent,NetworkPolicyRules instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public NetworkPolicyRules build() {
    NetworkPolicyRules buildable = new NetworkPolicyRules(fluent.getEgressRules(), fluent.getIngressRules());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}