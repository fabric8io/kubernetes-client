package io.fabric8.kubernetes.api.model;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class CgroupOptionsBuilder extends CgroupOptionsFluent<CgroupOptionsBuilder> implements VisitableBuilder<CgroupOptions,CgroupOptionsBuilder>{

  CgroupOptionsFluent<?> fluent;

  public CgroupOptionsBuilder() {
    this(new CgroupOptions());
  }
  
  public CgroupOptionsBuilder(CgroupOptionsFluent<?> fluent) {
    this(fluent, new CgroupOptions());
  }
  
  public CgroupOptionsBuilder(CgroupOptions instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public CgroupOptionsBuilder(CgroupOptionsFluent<?> fluent,CgroupOptions instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public CgroupOptions build() {
    CgroupOptions buildable = new CgroupOptions(fluent.getMountMode());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}