package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class UnconditionalDecisionBuilder extends UnconditionalDecisionFluent<UnconditionalDecisionBuilder> implements VisitableBuilder<UnconditionalDecision,UnconditionalDecisionBuilder>{

  UnconditionalDecisionFluent<?> fluent;

  public UnconditionalDecisionBuilder() {
    this(new UnconditionalDecision());
  }
  
  public UnconditionalDecisionBuilder(UnconditionalDecisionFluent<?> fluent) {
    this(fluent, new UnconditionalDecision());
  }
  
  public UnconditionalDecisionBuilder(UnconditionalDecision instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public UnconditionalDecisionBuilder(UnconditionalDecisionFluent<?> fluent,UnconditionalDecision instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public UnconditionalDecision build() {
    UnconditionalDecision buildable = new UnconditionalDecision(fluent.getEvaluationError(), fluent.getReason());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}