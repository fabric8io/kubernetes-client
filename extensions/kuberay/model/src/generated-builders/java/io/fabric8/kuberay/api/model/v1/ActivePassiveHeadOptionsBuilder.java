package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class ActivePassiveHeadOptionsBuilder extends ActivePassiveHeadOptionsFluent<ActivePassiveHeadOptionsBuilder> implements VisitableBuilder<ActivePassiveHeadOptions,ActivePassiveHeadOptionsBuilder>{

  ActivePassiveHeadOptionsFluent<?> fluent;

  public ActivePassiveHeadOptionsBuilder() {
    this(new ActivePassiveHeadOptions());
  }
  
  public ActivePassiveHeadOptionsBuilder(ActivePassiveHeadOptionsFluent<?> fluent) {
    this(fluent, new ActivePassiveHeadOptions());
  }
  
  public ActivePassiveHeadOptionsBuilder(ActivePassiveHeadOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public ActivePassiveHeadOptionsBuilder(ActivePassiveHeadOptionsFluent<?> fluent,ActivePassiveHeadOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public ActivePassiveHeadOptions build() {
    ActivePassiveHeadOptions buildable = new ActivePassiveHeadOptions(fluent.getEnabled(), fluent.getLeaseDurationSeconds(), fluent.getRenewDeadlineSeconds(), fluent.getRetryPeriodSeconds());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}