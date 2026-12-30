package io.fabric8.kubernetes.api.model.authorization.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ConditionsMapBuilder extends ConditionsMapFluent<ConditionsMapBuilder> implements VisitableBuilder<ConditionsMap,ConditionsMapBuilder>{

  ConditionsMapFluent<?> fluent;

  public ConditionsMapBuilder() {
    this(new ConditionsMap());
  }
  
  public ConditionsMapBuilder(ConditionsMapFluent<?> fluent) {
    this(fluent, new ConditionsMap());
  }
  
  public ConditionsMapBuilder(ConditionsMap instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ConditionsMapBuilder(ConditionsMapFluent<?> fluent,ConditionsMap instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ConditionsMap build() {
    ConditionsMap buildable = new ConditionsMap(fluent.buildAllowConditions(), fluent.buildDenyConditions(), fluent.buildNoOpinionConditions());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}