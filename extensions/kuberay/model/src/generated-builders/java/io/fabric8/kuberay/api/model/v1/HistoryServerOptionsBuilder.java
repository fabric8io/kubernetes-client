package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class HistoryServerOptionsBuilder extends HistoryServerOptionsFluent<HistoryServerOptionsBuilder> implements VisitableBuilder<HistoryServerOptions,HistoryServerOptionsBuilder>{

  HistoryServerOptionsFluent<?> fluent;

  public HistoryServerOptionsBuilder() {
    this(new HistoryServerOptions());
  }
  
  public HistoryServerOptionsBuilder(HistoryServerOptionsFluent<?> fluent) {
    this(fluent, new HistoryServerOptions());
  }
  
  public HistoryServerOptionsBuilder(HistoryServerOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public HistoryServerOptionsBuilder(HistoryServerOptionsFluent<?> fluent,HistoryServerOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public HistoryServerOptions build() {
    HistoryServerOptions buildable = new HistoryServerOptions(fluent.buildCollectorOptions());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}