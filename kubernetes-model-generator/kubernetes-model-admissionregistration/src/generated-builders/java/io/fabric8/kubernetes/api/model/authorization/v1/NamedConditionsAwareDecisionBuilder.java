package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class NamedConditionsAwareDecisionBuilder extends NamedConditionsAwareDecisionFluent<NamedConditionsAwareDecisionBuilder> implements VisitableBuilder<NamedConditionsAwareDecision,NamedConditionsAwareDecisionBuilder>{

  NamedConditionsAwareDecisionFluent<?> fluent;

  public NamedConditionsAwareDecisionBuilder() {
    this(new NamedConditionsAwareDecision());
  }
  
  public NamedConditionsAwareDecisionBuilder(NamedConditionsAwareDecisionFluent<?> fluent) {
    this(fluent, new NamedConditionsAwareDecision());
  }
  
  public NamedConditionsAwareDecisionBuilder(NamedConditionsAwareDecision instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public NamedConditionsAwareDecisionBuilder(NamedConditionsAwareDecisionFluent<?> fluent,NamedConditionsAwareDecision instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public NamedConditionsAwareDecision build() {
    NamedConditionsAwareDecision buildable = new NamedConditionsAwareDecision(fluent.getAuthorizerName(), fluent.buildDecision());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}