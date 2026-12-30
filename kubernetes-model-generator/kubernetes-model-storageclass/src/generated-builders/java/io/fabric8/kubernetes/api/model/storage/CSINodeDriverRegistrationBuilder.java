package io.fabric8.kubernetes.api.model.storage;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class CSINodeDriverRegistrationBuilder extends CSINodeDriverRegistrationFluent<CSINodeDriverRegistrationBuilder> implements VisitableBuilder<CSINodeDriverRegistration,CSINodeDriverRegistrationBuilder>{

  CSINodeDriverRegistrationFluent<?> fluent;

  public CSINodeDriverRegistrationBuilder() {
    this(new CSINodeDriverRegistration());
  }
  
  public CSINodeDriverRegistrationBuilder(CSINodeDriverRegistrationFluent<?> fluent) {
    this(fluent, new CSINodeDriverRegistration());
  }
  
  public CSINodeDriverRegistrationBuilder(CSINodeDriverRegistration instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public CSINodeDriverRegistrationBuilder(CSINodeDriverRegistrationFluent<?> fluent,CSINodeDriverRegistration instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public CSINodeDriverRegistration build() {
    CSINodeDriverRegistration buildable = new CSINodeDriverRegistration(fluent.getName(), fluent.getNodeID());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}