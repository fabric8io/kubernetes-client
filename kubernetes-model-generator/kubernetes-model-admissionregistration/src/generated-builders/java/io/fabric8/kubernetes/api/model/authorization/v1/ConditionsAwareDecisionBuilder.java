package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ConditionsAwareDecisionBuilder extends ConditionsAwareDecisionFluent<ConditionsAwareDecisionBuilder> implements VisitableBuilder<ConditionsAwareDecision,ConditionsAwareDecisionBuilder>{

  ConditionsAwareDecisionFluent<?> fluent;

  public ConditionsAwareDecisionBuilder() {
    this(new ConditionsAwareDecision());
  }
  
  public ConditionsAwareDecisionBuilder(ConditionsAwareDecisionFluent<?> fluent) {
    this(fluent, new ConditionsAwareDecision());
  }
  
  public ConditionsAwareDecisionBuilder(ConditionsAwareDecision instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ConditionsAwareDecisionBuilder(ConditionsAwareDecisionFluent<?> fluent,ConditionsAwareDecision instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ConditionsAwareDecision build() {
    ConditionsAwareDecision buildable = new ConditionsAwareDecision(fluent.buildAllow(), fluent.buildConditionsMap(), fluent.buildDeny(), fluent.buildNoOpinion(), fluent.getType(), fluent.buildUnion());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}