package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class NodeFieldRefBuilder extends NodeFieldRefFluent<NodeFieldRefBuilder> implements VisitableBuilder<NodeFieldRef,NodeFieldRefBuilder>{

  NodeFieldRefFluent<?> fluent;

  public NodeFieldRefBuilder() {
    this(new NodeFieldRef());
  }
  
  public NodeFieldRefBuilder(NodeFieldRefFluent<?> fluent) {
    this(fluent, new NodeFieldRef());
  }
  
  public NodeFieldRefBuilder(NodeFieldRef instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public NodeFieldRefBuilder(NodeFieldRefFluent<?> fluent,NodeFieldRef instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public NodeFieldRef build() {
    NodeFieldRef buildable = new NodeFieldRef(fluent.getFieldPath());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}