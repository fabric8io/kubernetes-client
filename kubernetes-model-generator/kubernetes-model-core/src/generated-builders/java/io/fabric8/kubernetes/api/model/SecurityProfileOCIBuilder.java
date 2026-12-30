package io.fabric8.kubernetes.api.model;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class SecurityProfileOCIBuilder extends SecurityProfileOCIFluent<SecurityProfileOCIBuilder> implements VisitableBuilder<SecurityProfileOCI,SecurityProfileOCIBuilder>{

  SecurityProfileOCIFluent<?> fluent;

  public SecurityProfileOCIBuilder() {
    this(new SecurityProfileOCI());
  }
  
  public SecurityProfileOCIBuilder(SecurityProfileOCIFluent<?> fluent) {
    this(fluent, new SecurityProfileOCI());
  }
  
  public SecurityProfileOCIBuilder(SecurityProfileOCI instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public SecurityProfileOCIBuilder(SecurityProfileOCIFluent<?> fluent,SecurityProfileOCI instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public SecurityProfileOCI build() {
    SecurityProfileOCI buildable = new SecurityProfileOCI(fluent.buildBaseProfile(), fluent.getRef());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}