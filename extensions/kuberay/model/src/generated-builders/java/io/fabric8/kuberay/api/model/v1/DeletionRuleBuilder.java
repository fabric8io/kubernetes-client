package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class DeletionRuleBuilder extends DeletionRuleFluent<DeletionRuleBuilder> implements VisitableBuilder<DeletionRule,DeletionRuleBuilder>{

  DeletionRuleFluent<?> fluent;

  public DeletionRuleBuilder() {
    this(new DeletionRule());
  }
  
  public DeletionRuleBuilder(DeletionRuleFluent<?> fluent) {
    this(fluent, new DeletionRule());
  }
  
  public DeletionRuleBuilder(DeletionRule instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public DeletionRuleBuilder(DeletionRuleFluent<?> fluent,DeletionRule instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public DeletionRule build() {
    DeletionRule buildable = new DeletionRule(fluent.buildCondition(), fluent.getPolicy());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}