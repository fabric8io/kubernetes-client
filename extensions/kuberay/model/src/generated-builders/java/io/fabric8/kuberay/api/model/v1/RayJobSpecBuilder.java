package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.VisitableBuilder;
import java.lang.Object;
public class RayJobSpecBuilder extends RayJobSpecFluent<RayJobSpecBuilder> implements VisitableBuilder<RayJobSpec,RayJobSpecBuilder>{

  RayJobSpecFluent<?> fluent;

  public RayJobSpecBuilder() {
    this(new RayJobSpec());
  }
  
  public RayJobSpecBuilder(RayJobSpecFluent<?> fluent) {
    this(fluent, new RayJobSpec());
  }
  
  public RayJobSpecBuilder(RayJobSpec instance) {
    this.fluent = this;
    this.copyInstance(instance);
  }
  
  public RayJobSpecBuilder(RayJobSpecFluent<?> fluent,RayJobSpec instance) {
    this.fluent = fluent;
    fluent.copyInstance(instance);
  }

  public RayJobSpec build() {
    RayJobSpec buildable = new RayJobSpec(fluent.getActiveDeadlineSeconds(), fluent.getBackoffLimit(), fluent.getClusterSelector(), fluent.buildDeletionStrategy(), fluent.getEntrypoint(), fluent.getEntrypointNumCpus(), fluent.getEntrypointNumGpus(), fluent.getEntrypointResources(), fluent.getJobId(), fluent.getManagedBy(), fluent.getMetadata(), fluent.getPreRunningDeadlineSeconds(), fluent.buildRayClusterSpec(), fluent.getRuntimeEnvYAML(), fluent.getShutdownAfterJobFinishes(), fluent.getSubmissionMode(), fluent.buildSubmitterConfig(), fluent.buildSubmitterPodTemplate(), fluent.getSuspend(), fluent.getTtlSecondsAfterFinished());
    buildable.setAdditionalProperties(fluent.getAdditionalProperties());
    return buildable;
  }
  
}