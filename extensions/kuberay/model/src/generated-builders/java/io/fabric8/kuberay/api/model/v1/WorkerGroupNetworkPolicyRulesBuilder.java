package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class WorkerGroupNetworkPolicyRulesBuilder extends WorkerGroupNetworkPolicyRulesFluent<WorkerGroupNetworkPolicyRulesBuilder> implements VisitableBuilder<WorkerGroupNetworkPolicyRules,WorkerGroupNetworkPolicyRulesBuilder>{

  WorkerGroupNetworkPolicyRulesFluent<?> fluent;

  public WorkerGroupNetworkPolicyRulesBuilder() {
    this(new WorkerGroupNetworkPolicyRules());
  }
  
  public WorkerGroupNetworkPolicyRulesBuilder(WorkerGroupNetworkPolicyRulesFluent<?> fluent) {
    this(fluent, new WorkerGroupNetworkPolicyRules());
  }
  
  public WorkerGroupNetworkPolicyRulesBuilder(WorkerGroupNetworkPolicyRules instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public WorkerGroupNetworkPolicyRulesBuilder(WorkerGroupNetworkPolicyRulesFluent<?> fluent,WorkerGroupNetworkPolicyRules instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public WorkerGroupNetworkPolicyRules build() {
    WorkerGroupNetworkPolicyRules buildable = new WorkerGroupNetworkPolicyRules(fluent.getEgressRules(), fluent.getGroupName(), fluent.getIngressRules());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}