package io.fabric8.kubernetes.api.model;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class SecurityProfileOCIBaseBuilder extends SecurityProfileOCIBaseFluent<SecurityProfileOCIBaseBuilder> implements VisitableBuilder<SecurityProfileOCIBase,SecurityProfileOCIBaseBuilder>{

  SecurityProfileOCIBaseFluent<?> fluent;

  public SecurityProfileOCIBaseBuilder() {
    this(new SecurityProfileOCIBase());
  }
  
  public SecurityProfileOCIBaseBuilder(SecurityProfileOCIBaseFluent<?> fluent) {
    this(fluent, new SecurityProfileOCIBase());
  }
  
  public SecurityProfileOCIBaseBuilder(SecurityProfileOCIBase instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public SecurityProfileOCIBaseBuilder(SecurityProfileOCIBaseFluent<?> fluent,SecurityProfileOCIBase instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public SecurityProfileOCIBase build() {
    SecurityProfileOCIBase buildable = new SecurityProfileOCIBase(fluent.getLocalhostProfile(), fluent.getType());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}