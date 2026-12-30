package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class GcsFaultToleranceOptionsBuilder extends GcsFaultToleranceOptionsFluent<GcsFaultToleranceOptionsBuilder> implements VisitableBuilder<GcsFaultToleranceOptions,GcsFaultToleranceOptionsBuilder>{

  GcsFaultToleranceOptionsFluent<?> fluent;

  public GcsFaultToleranceOptionsBuilder() {
    this(new GcsFaultToleranceOptions());
  }
  
  public GcsFaultToleranceOptionsBuilder(GcsFaultToleranceOptionsFluent<?> fluent) {
    this(fluent, new GcsFaultToleranceOptions());
  }
  
  public GcsFaultToleranceOptionsBuilder(GcsFaultToleranceOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public GcsFaultToleranceOptionsBuilder(GcsFaultToleranceOptionsFluent<?> fluent,GcsFaultToleranceOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public GcsFaultToleranceOptions build() {
    GcsFaultToleranceOptions buildable = new GcsFaultToleranceOptions(fluent.buildActivePassiveHeadOptions(), fluent.getBackend(), fluent.getExternalStorageNamespace(), fluent.getRedisAddress(), fluent.buildRedisPassword(), fluent.buildRedisUsername(), fluent.buildStorage());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}