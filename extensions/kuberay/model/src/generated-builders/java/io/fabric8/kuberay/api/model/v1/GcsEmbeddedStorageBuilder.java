package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class GcsEmbeddedStorageBuilder extends GcsEmbeddedStorageFluent<GcsEmbeddedStorageBuilder> implements VisitableBuilder<GcsEmbeddedStorage,GcsEmbeddedStorageBuilder>{

  GcsEmbeddedStorageFluent<?> fluent;

  public GcsEmbeddedStorageBuilder() {
    this(new GcsEmbeddedStorage());
  }
  
  public GcsEmbeddedStorageBuilder(GcsEmbeddedStorageFluent<?> fluent) {
    this(fluent, new GcsEmbeddedStorage());
  }
  
  public GcsEmbeddedStorageBuilder(GcsEmbeddedStorage instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public GcsEmbeddedStorageBuilder(GcsEmbeddedStorageFluent<?> fluent,GcsEmbeddedStorage instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public GcsEmbeddedStorage build() {
    GcsEmbeddedStorage buildable = new GcsEmbeddedStorage(fluent.getAccessModes(), fluent.getClaimName(), fluent.getDeletionPolicy(), fluent.getSize(), fluent.getStorageClassName(), fluent.getSubPath());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}