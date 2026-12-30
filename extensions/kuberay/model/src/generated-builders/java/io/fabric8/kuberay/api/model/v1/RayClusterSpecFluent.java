package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Object;
import java.lang.RuntimeException;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class RayClusterSpecFluent<A extends io.fabric8.kuberay.api.model.v1.RayClusterSpecFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private AuthOptionsBuilder authOptions;
  private AutoscalerOptionsBuilder autoscalerOptions;
  private Boolean enableInTreeAutoscaling;
  private GcsFaultToleranceOptionsBuilder gcsFaultToleranceOptions;
  private HeadGroupSpecBuilder headGroupSpec;
  private Map<String,String> headServiceAnnotations;
  private HistoryServerOptionsBuilder historyServerOptions;
  private Boolean idleSuspend;
  private IdleTerminationOptionsBuilder idleTerminationOptions;
  private String managedBy;
  private NetworkPolicyConfigBuilder networkPolicy;
  private String rayVersion;
  private Boolean suspend;
  private TLSOptionsBuilder tlsOptions;
  private RayClusterUpgradeStrategyBuilder upgradeStrategy;
  private ArrayList<WorkerGroupSpecBuilder> workerGroupSpecs = new ArrayList<WorkerGroupSpecBuilder>();

  public RayClusterSpecFluent() {
  }
  
  public RayClusterSpecFluent(RayClusterSpec instance) {
    this.copyInstance(instance);
  }

  public A addAllToWorkerGroupSpecs(Collection<WorkerGroupSpec> items) {
    if (this.workerGroupSpecs == null) {
      this.workerGroupSpecs = new ArrayList();
    }
    for (WorkerGroupSpec item : items) {
        WorkerGroupSpecBuilder builder = new WorkerGroupSpecBuilder(item);
        _visitables.get("workerGroupSpecs").add(builder);
        this.workerGroupSpecs.add(builder);
    }
    return (A) this;
  }
  
  public WorkerGroupSpecsNested<A> addNewWorkerGroupSpec() {
    return new WorkerGroupSpecsNested(-1, null);
  }
  
  public WorkerGroupSpecsNested<A> addNewWorkerGroupSpecLike(WorkerGroupSpec item) {
    return new WorkerGroupSpecsNested(-1, item);
  }
  
  public A addToAdditionalProperties(Map<String,Object> map) {
    if (this.additionalProperties == null && map != null) {
      this.additionalProperties = new LinkedHashMap();
    }
    if (map != null) {
      this.additionalProperties.putAll(map);
    }
    return (A) this;
  }
  
  public A addToAdditionalProperties(String key,Object value) {
    if (this.additionalProperties == null && key != null && value != null) {
      this.additionalProperties = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.additionalProperties.put(key, value);
    }
    return (A) this;
  }
  
  public A addToHeadServiceAnnotations(Map<String,String> map) {
    if (this.headServiceAnnotations == null && map != null) {
      this.headServiceAnnotations = new LinkedHashMap();
    }
    if (map != null) {
      this.headServiceAnnotations.putAll(map);
    }
    return (A) this;
  }
  
  public A addToHeadServiceAnnotations(String key,String value) {
    if (this.headServiceAnnotations == null && key != null && value != null) {
      this.headServiceAnnotations = new LinkedHashMap();
    }
    if (key != null && value != null) {
      this.headServiceAnnotations.put(key, value);
    }
    return (A) this;
  }
  
  public A addToWorkerGroupSpecs(WorkerGroupSpec... items) {
    if (this.workerGroupSpecs == null) {
      this.workerGroupSpecs = new ArrayList();
    }
    for (WorkerGroupSpec item : items) {
        WorkerGroupSpecBuilder builder = new WorkerGroupSpecBuilder(item);
        _visitables.get("workerGroupSpecs").add(builder);
        this.workerGroupSpecs.add(builder);
    }
    return (A) this;
  }
  
  public A addToWorkerGroupSpecs(int index,WorkerGroupSpec item) {
    if (this.workerGroupSpecs == null) {
      this.workerGroupSpecs = new ArrayList();
    }
    WorkerGroupSpecBuilder builder = new WorkerGroupSpecBuilder(item);
    if (index < 0 || index >= workerGroupSpecs.size()) {
        _visitables.get("workerGroupSpecs").add(builder);
        workerGroupSpecs.add(builder);
    } else {
        _visitables.get("workerGroupSpecs").add(builder);
        workerGroupSpecs.add(index, builder);
    }
    return (A) this;
  }
  
  public AuthOptions buildAuthOptions() {
    return this.authOptions != null ? this.authOptions.build() : null;
  }
  
  public AutoscalerOptions buildAutoscalerOptions() {
    return this.autoscalerOptions != null ? this.autoscalerOptions.build() : null;
  }
  
  public WorkerGroupSpec buildFirstWorkerGroupSpec() {
    return this.workerGroupSpecs.get(0).build();
  }
  
  public GcsFaultToleranceOptions buildGcsFaultToleranceOptions() {
    return this.gcsFaultToleranceOptions != null ? this.gcsFaultToleranceOptions.build() : null;
  }
  
  public HeadGroupSpec buildHeadGroupSpec() {
    return this.headGroupSpec != null ? this.headGroupSpec.build() : null;
  }
  
  public HistoryServerOptions buildHistoryServerOptions() {
    return this.historyServerOptions != null ? this.historyServerOptions.build() : null;
  }
  
  public IdleTerminationOptions buildIdleTerminationOptions() {
    return this.idleTerminationOptions != null ? this.idleTerminationOptions.build() : null;
  }
  
  public WorkerGroupSpec buildLastWorkerGroupSpec() {
    return this.workerGroupSpecs.get(workerGroupSpecs.size() - 1).build();
  }
  
  public WorkerGroupSpec buildMatchingWorkerGroupSpec(Predicate<WorkerGroupSpecBuilder> predicate) {
      for (WorkerGroupSpecBuilder item : workerGroupSpecs) {
        if (predicate.test(item)) {
          return item.build();
        }
      }
      return null;
  }
  
  public NetworkPolicyConfig buildNetworkPolicy() {
    return this.networkPolicy != null ? this.networkPolicy.build() : null;
  }
  
  public TLSOptions buildTlsOptions() {
    return this.tlsOptions != null ? this.tlsOptions.build() : null;
  }
  
  public RayClusterUpgradeStrategy buildUpgradeStrategy() {
    return this.upgradeStrategy != null ? this.upgradeStrategy.build() : null;
  }
  
  public WorkerGroupSpec buildWorkerGroupSpec(int index) {
    return this.workerGroupSpecs.get(index).build();
  }
  
  public List<WorkerGroupSpec> buildWorkerGroupSpecs() {
    return this.workerGroupSpecs != null ? build(workerGroupSpecs) : null;
  }
  
  protected void copyInstance(RayClusterSpec instance) {
    instance = instance != null ? instance : new RayClusterSpec();
    if (instance != null) {
        this.withAuthOptions(instance.getAuthOptions());
        this.withAutoscalerOptions(instance.getAutoscalerOptions());
        this.withEnableInTreeAutoscaling(instance.getEnableInTreeAutoscaling());
        this.withGcsFaultToleranceOptions(instance.getGcsFaultToleranceOptions());
        this.withHeadGroupSpec(instance.getHeadGroupSpec());
        this.withHeadServiceAnnotations(instance.getHeadServiceAnnotations());
        this.withHistoryServerOptions(instance.getHistoryServerOptions());
        this.withIdleSuspend(instance.getIdleSuspend());
        this.withIdleTerminationOptions(instance.getIdleTerminationOptions());
        this.withManagedBy(instance.getManagedBy());
        this.withNetworkPolicy(instance.getNetworkPolicy());
        this.withRayVersion(instance.getRayVersion());
        this.withSuspend(instance.getSuspend());
        this.withTlsOptions(instance.getTlsOptions());
        this.withUpgradeStrategy(instance.getUpgradeStrategy());
        this.withWorkerGroupSpecs(instance.getWorkerGroupSpecs());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public AuthOptionsNested<A> editAuthOptions() {
    return this.withNewAuthOptionsLike(Optional.ofNullable(this.buildAuthOptions()).orElse(null));
  }
  
  public AutoscalerOptionsNested<A> editAutoscalerOptions() {
    return this.withNewAutoscalerOptionsLike(Optional.ofNullable(this.buildAutoscalerOptions()).orElse(null));
  }
  
  public WorkerGroupSpecsNested<A> editFirstWorkerGroupSpec() {
    if (workerGroupSpecs.size() == 0) {
      throw new RuntimeException(String.format("Can't edit first %s. The list is empty.", "workerGroupSpecs"));
    }
    return this.setNewWorkerGroupSpecLike(0, this.buildWorkerGroupSpec(0));
  }
  
  public GcsFaultToleranceOptionsNested<A> editGcsFaultToleranceOptions() {
    return this.withNewGcsFaultToleranceOptionsLike(Optional.ofNullable(this.buildGcsFaultToleranceOptions()).orElse(null));
  }
  
  public HeadGroupSpecNested<A> editHeadGroupSpec() {
    return this.withNewHeadGroupSpecLike(Optional.ofNullable(this.buildHeadGroupSpec()).orElse(null));
  }
  
  public HistoryServerOptionsNested<A> editHistoryServerOptions() {
    return this.withNewHistoryServerOptionsLike(Optional.ofNullable(this.buildHistoryServerOptions()).orElse(null));
  }
  
  public IdleTerminationOptionsNested<A> editIdleTerminationOptions() {
    return this.withNewIdleTerminationOptionsLike(Optional.ofNullable(this.buildIdleTerminationOptions()).orElse(null));
  }
  
  public WorkerGroupSpecsNested<A> editLastWorkerGroupSpec() {
    int index = workerGroupSpecs.size() - 1;
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit last %s. The list is empty.", "workerGroupSpecs"));
    }
    return this.setNewWorkerGroupSpecLike(index, this.buildWorkerGroupSpec(index));
  }
  
  public WorkerGroupSpecsNested<A> editMatchingWorkerGroupSpec(Predicate<WorkerGroupSpecBuilder> predicate) {
    int index = -1;
    for (int i = 0;i < workerGroupSpecs.size();i++) {
      if (predicate.test(workerGroupSpecs.get(i))) {
          index = i;
          break;
      }
    }
    if (index < 0) {
      throw new RuntimeException(String.format("Can't edit matching %s. No match found.", "workerGroupSpecs"));
    }
    return this.setNewWorkerGroupSpecLike(index, this.buildWorkerGroupSpec(index));
  }
  
  public NetworkPolicyNested<A> editNetworkPolicy() {
    return this.withNewNetworkPolicyLike(Optional.ofNullable(this.buildNetworkPolicy()).orElse(null));
  }
  
  public AuthOptionsNested<A> editOrNewAuthOptions() {
    return this.withNewAuthOptionsLike(Optional.ofNullable(this.buildAuthOptions()).orElse(new AuthOptionsBuilder().build()));
  }
  
  public AuthOptionsNested<A> editOrNewAuthOptionsLike(AuthOptions item) {
    return this.withNewAuthOptionsLike(Optional.ofNullable(this.buildAuthOptions()).orElse(item));
  }
  
  public AutoscalerOptionsNested<A> editOrNewAutoscalerOptions() {
    return this.withNewAutoscalerOptionsLike(Optional.ofNullable(this.buildAutoscalerOptions()).orElse(new AutoscalerOptionsBuilder().build()));
  }
  
  public AutoscalerOptionsNested<A> editOrNewAutoscalerOptionsLike(AutoscalerOptions item) {
    return this.withNewAutoscalerOptionsLike(Optional.ofNullable(this.buildAutoscalerOptions()).orElse(item));
  }
  
  public GcsFaultToleranceOptionsNested<A> editOrNewGcsFaultToleranceOptions() {
    return this.withNewGcsFaultToleranceOptionsLike(Optional.ofNullable(this.buildGcsFaultToleranceOptions()).orElse(new GcsFaultToleranceOptionsBuilder().build()));
  }
  
  public GcsFaultToleranceOptionsNested<A> editOrNewGcsFaultToleranceOptionsLike(GcsFaultToleranceOptions item) {
    return this.withNewGcsFaultToleranceOptionsLike(Optional.ofNullable(this.buildGcsFaultToleranceOptions()).orElse(item));
  }
  
  public HeadGroupSpecNested<A> editOrNewHeadGroupSpec() {
    return this.withNewHeadGroupSpecLike(Optional.ofNullable(this.buildHeadGroupSpec()).orElse(new HeadGroupSpecBuilder().build()));
  }
  
  public HeadGroupSpecNested<A> editOrNewHeadGroupSpecLike(HeadGroupSpec item) {
    return this.withNewHeadGroupSpecLike(Optional.ofNullable(this.buildHeadGroupSpec()).orElse(item));
  }
  
  public HistoryServerOptionsNested<A> editOrNewHistoryServerOptions() {
    return this.withNewHistoryServerOptionsLike(Optional.ofNullable(this.buildHistoryServerOptions()).orElse(new HistoryServerOptionsBuilder().build()));
  }
  
  public HistoryServerOptionsNested<A> editOrNewHistoryServerOptionsLike(HistoryServerOptions item) {
    return this.withNewHistoryServerOptionsLike(Optional.ofNullable(this.buildHistoryServerOptions()).orElse(item));
  }
  
  public IdleTerminationOptionsNested<A> editOrNewIdleTerminationOptions() {
    return this.withNewIdleTerminationOptionsLike(Optional.ofNullable(this.buildIdleTerminationOptions()).orElse(new IdleTerminationOptionsBuilder().build()));
  }
  
  public IdleTerminationOptionsNested<A> editOrNewIdleTerminationOptionsLike(IdleTerminationOptions item) {
    return this.withNewIdleTerminationOptionsLike(Optional.ofNullable(this.buildIdleTerminationOptions()).orElse(item));
  }
  
  public NetworkPolicyNested<A> editOrNewNetworkPolicy() {
    return this.withNewNetworkPolicyLike(Optional.ofNullable(this.buildNetworkPolicy()).orElse(new NetworkPolicyConfigBuilder().build()));
  }
  
  public NetworkPolicyNested<A> editOrNewNetworkPolicyLike(NetworkPolicyConfig item) {
    return this.withNewNetworkPolicyLike(Optional.ofNullable(this.buildNetworkPolicy()).orElse(item));
  }
  
  public TlsOptionsNested<A> editOrNewTlsOptions() {
    return this.withNewTlsOptionsLike(Optional.ofNullable(this.buildTlsOptions()).orElse(new TLSOptionsBuilder().build()));
  }
  
  public TlsOptionsNested<A> editOrNewTlsOptionsLike(TLSOptions item) {
    return this.withNewTlsOptionsLike(Optional.ofNullable(this.buildTlsOptions()).orElse(item));
  }
  
  public UpgradeStrategyNested<A> editOrNewUpgradeStrategy() {
    return this.withNewUpgradeStrategyLike(Optional.ofNullable(this.buildUpgradeStrategy()).orElse(new RayClusterUpgradeStrategyBuilder().build()));
  }
  
  public UpgradeStrategyNested<A> editOrNewUpgradeStrategyLike(RayClusterUpgradeStrategy item) {
    return this.withNewUpgradeStrategyLike(Optional.ofNullable(this.buildUpgradeStrategy()).orElse(item));
  }
  
  public TlsOptionsNested<A> editTlsOptions() {
    return this.withNewTlsOptionsLike(Optional.ofNullable(this.buildTlsOptions()).orElse(null));
  }
  
  public UpgradeStrategyNested<A> editUpgradeStrategy() {
    return this.withNewUpgradeStrategyLike(Optional.ofNullable(this.buildUpgradeStrategy()).orElse(null));
  }
  
  public WorkerGroupSpecsNested<A> editWorkerGroupSpec(int index) {
    if (workerGroupSpecs.size() <= index) {
      throw new RuntimeException(String.format("Can't edit %s. Index exceeds size.", "workerGroupSpecs"));
    }
    return this.setNewWorkerGroupSpecLike(index, this.buildWorkerGroupSpec(index));
  }
  
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || this.getClass() != o.getClass()) {
      return false;
    }
    if (!(super.equals(o))) {
      return false;
    }
    RayClusterSpecFluent that = (RayClusterSpecFluent) o;
    if (!(Objects.equals(authOptions, that.authOptions))) {
      return false;
    }
    if (!(Objects.equals(autoscalerOptions, that.autoscalerOptions))) {
      return false;
    }
    if (!(Objects.equals(enableInTreeAutoscaling, that.enableInTreeAutoscaling))) {
      return false;
    }
    if (!(Objects.equals(gcsFaultToleranceOptions, that.gcsFaultToleranceOptions))) {
      return false;
    }
    if (!(Objects.equals(headGroupSpec, that.headGroupSpec))) {
      return false;
    }
    if (!(Objects.equals(headServiceAnnotations, that.headServiceAnnotations))) {
      return false;
    }
    if (!(Objects.equals(historyServerOptions, that.historyServerOptions))) {
      return false;
    }
    if (!(Objects.equals(idleSuspend, that.idleSuspend))) {
      return false;
    }
    if (!(Objects.equals(idleTerminationOptions, that.idleTerminationOptions))) {
      return false;
    }
    if (!(Objects.equals(managedBy, that.managedBy))) {
      return false;
    }
    if (!(Objects.equals(networkPolicy, that.networkPolicy))) {
      return false;
    }
    if (!(Objects.equals(rayVersion, that.rayVersion))) {
      return false;
    }
    if (!(Objects.equals(suspend, that.suspend))) {
      return false;
    }
    if (!(Objects.equals(tlsOptions, that.tlsOptions))) {
      return false;
    }
    if (!(Objects.equals(upgradeStrategy, that.upgradeStrategy))) {
      return false;
    }
    if (!(Objects.equals(workerGroupSpecs, that.workerGroupSpecs))) {
      return false;
    }
    if (!(Objects.equals(additionalProperties, that.additionalProperties))) {
      return false;
    }
    return true;
  }
  
  public Map<String,Object> getAdditionalProperties() {
    return this.additionalProperties;
  }
  
  public Boolean getEnableInTreeAutoscaling() {
    return this.enableInTreeAutoscaling;
  }
  
  public Map<String,String> getHeadServiceAnnotations() {
    return this.headServiceAnnotations;
  }
  
  public Boolean getIdleSuspend() {
    return this.idleSuspend;
  }
  
  public String getManagedBy() {
    return this.managedBy;
  }
  
  public String getRayVersion() {
    return this.rayVersion;
  }
  
  public Boolean getSuspend() {
    return this.suspend;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasAuthOptions() {
    return this.authOptions != null;
  }
  
  public boolean hasAutoscalerOptions() {
    return this.autoscalerOptions != null;
  }
  
  public boolean hasEnableInTreeAutoscaling() {
    return this.enableInTreeAutoscaling != null;
  }
  
  public boolean hasGcsFaultToleranceOptions() {
    return this.gcsFaultToleranceOptions != null;
  }
  
  public boolean hasHeadGroupSpec() {
    return this.headGroupSpec != null;
  }
  
  public boolean hasHeadServiceAnnotations() {
    return this.headServiceAnnotations != null;
  }
  
  public boolean hasHistoryServerOptions() {
    return this.historyServerOptions != null;
  }
  
  public boolean hasIdleSuspend() {
    return this.idleSuspend != null;
  }
  
  public boolean hasIdleTerminationOptions() {
    return this.idleTerminationOptions != null;
  }
  
  public boolean hasManagedBy() {
    return this.managedBy != null;
  }
  
  public boolean hasMatchingWorkerGroupSpec(Predicate<WorkerGroupSpecBuilder> predicate) {
      for (WorkerGroupSpecBuilder item : workerGroupSpecs) {
        if (predicate.test(item)) {
          return true;
        }
      }
      return false;
  }
  
  public boolean hasNetworkPolicy() {
    return this.networkPolicy != null;
  }
  
  public boolean hasRayVersion() {
    return this.rayVersion != null;
  }
  
  public boolean hasSuspend() {
    return this.suspend != null;
  }
  
  public boolean hasTlsOptions() {
    return this.tlsOptions != null;
  }
  
  public boolean hasUpgradeStrategy() {
    return this.upgradeStrategy != null;
  }
  
  public boolean hasWorkerGroupSpecs() {
    return this.workerGroupSpecs != null && !(this.workerGroupSpecs.isEmpty());
  }
  
  public int hashCode() {
    return Objects.hash(authOptions, autoscalerOptions, enableInTreeAutoscaling, gcsFaultToleranceOptions, headGroupSpec, headServiceAnnotations, historyServerOptions, idleSuspend, idleTerminationOptions, managedBy, networkPolicy, rayVersion, suspend, tlsOptions, upgradeStrategy, workerGroupSpecs, additionalProperties);
  }
  
  public A removeAllFromWorkerGroupSpecs(Collection<WorkerGroupSpec> items) {
    if (this.workerGroupSpecs == null) {
      return (A) this;
    }
    for (WorkerGroupSpec item : items) {
        WorkerGroupSpecBuilder builder = new WorkerGroupSpecBuilder(item);
        _visitables.get("workerGroupSpecs").remove(builder);
        this.workerGroupSpecs.remove(builder);
    }
    return (A) this;
  }
  
  public A removeFromAdditionalProperties(String key) {
    if (this.additionalProperties == null) {
      return (A) this;
    }
    if (key != null && this.additionalProperties != null) {
      this.additionalProperties.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromAdditionalProperties(Map<String,Object> map) {
    if (this.additionalProperties == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.additionalProperties != null) {
          this.additionalProperties.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromHeadServiceAnnotations(String key) {
    if (this.headServiceAnnotations == null) {
      return (A) this;
    }
    if (key != null && this.headServiceAnnotations != null) {
      this.headServiceAnnotations.remove(key);
    }
    return (A) this;
  }
  
  public A removeFromHeadServiceAnnotations(Map<String,String> map) {
    if (this.headServiceAnnotations == null) {
      return (A) this;
    }
    if (map != null) {
      for (Object key : map.keySet()) {
        if (this.headServiceAnnotations != null) {
          this.headServiceAnnotations.remove(key);
        }
      }
    }
    return (A) this;
  }
  
  public A removeFromWorkerGroupSpecs(WorkerGroupSpec... items) {
    if (this.workerGroupSpecs == null) {
      return (A) this;
    }
    for (WorkerGroupSpec item : items) {
        WorkerGroupSpecBuilder builder = new WorkerGroupSpecBuilder(item);
        _visitables.get("workerGroupSpecs").remove(builder);
        this.workerGroupSpecs.remove(builder);
    }
    return (A) this;
  }
  
  public A removeMatchingFromWorkerGroupSpecs(Predicate<WorkerGroupSpecBuilder> predicate) {
    if (workerGroupSpecs == null) {
      return (A) this;
    }
    Iterator<WorkerGroupSpecBuilder> each = workerGroupSpecs.iterator();
    List visitables = _visitables.get("workerGroupSpecs");
    while (each.hasNext()) {
        WorkerGroupSpecBuilder builder = each.next();
        if (predicate.test(builder)) {
            visitables.remove(builder);
            each.remove();
        }
    }
    return (A) this;
  }
  
  public WorkerGroupSpecsNested<A> setNewWorkerGroupSpecLike(int index,WorkerGroupSpec item) {
    return new WorkerGroupSpecsNested(index, item);
  }
  
  public A setToWorkerGroupSpecs(int index,WorkerGroupSpec item) {
    if (this.workerGroupSpecs == null) {
      this.workerGroupSpecs = new ArrayList();
    }
    WorkerGroupSpecBuilder builder = new WorkerGroupSpecBuilder(item);
    if (index < 0 || index >= workerGroupSpecs.size()) {
        _visitables.get("workerGroupSpecs").add(builder);
        workerGroupSpecs.add(builder);
    } else {
        _visitables.get("workerGroupSpecs").add(builder);
        workerGroupSpecs.set(index, builder);
    }
    return (A) this;
  }
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(authOptions == null)) {
        sb.append("authOptions:");
        sb.append(authOptions);
        sb.append(",");
    }
    if (!(autoscalerOptions == null)) {
        sb.append("autoscalerOptions:");
        sb.append(autoscalerOptions);
        sb.append(",");
    }
    if (!(enableInTreeAutoscaling == null)) {
        sb.append("enableInTreeAutoscaling:");
        sb.append(enableInTreeAutoscaling);
        sb.append(",");
    }
    if (!(gcsFaultToleranceOptions == null)) {
        sb.append("gcsFaultToleranceOptions:");
        sb.append(gcsFaultToleranceOptions);
        sb.append(",");
    }
    if (!(headGroupSpec == null)) {
        sb.append("headGroupSpec:");
        sb.append(headGroupSpec);
        sb.append(",");
    }
    if (!(headServiceAnnotations == null) && !(headServiceAnnotations.isEmpty())) {
        sb.append("headServiceAnnotations:");
        sb.append(headServiceAnnotations);
        sb.append(",");
    }
    if (!(historyServerOptions == null)) {
        sb.append("historyServerOptions:");
        sb.append(historyServerOptions);
        sb.append(",");
    }
    if (!(idleSuspend == null)) {
        sb.append("idleSuspend:");
        sb.append(idleSuspend);
        sb.append(",");
    }
    if (!(idleTerminationOptions == null)) {
        sb.append("idleTerminationOptions:");
        sb.append(idleTerminationOptions);
        sb.append(",");
    }
    if (!(managedBy == null)) {
        sb.append("managedBy:");
        sb.append(managedBy);
        sb.append(",");
    }
    if (!(networkPolicy == null)) {
        sb.append("networkPolicy:");
        sb.append(networkPolicy);
        sb.append(",");
    }
    if (!(rayVersion == null)) {
        sb.append("rayVersion:");
        sb.append(rayVersion);
        sb.append(",");
    }
    if (!(suspend == null)) {
        sb.append("suspend:");
        sb.append(suspend);
        sb.append(",");
    }
    if (!(tlsOptions == null)) {
        sb.append("tlsOptions:");
        sb.append(tlsOptions);
        sb.append(",");
    }
    if (!(upgradeStrategy == null)) {
        sb.append("upgradeStrategy:");
        sb.append(upgradeStrategy);
        sb.append(",");
    }
    if (!(workerGroupSpecs == null) && !(workerGroupSpecs.isEmpty())) {
        sb.append("workerGroupSpecs:");
        sb.append(workerGroupSpecs);
        sb.append(",");
    }
    if (!(additionalProperties == null) && !(additionalProperties.isEmpty())) {
        sb.append("additionalProperties:");
        sb.append(additionalProperties);
    }
    sb.append("}");
    return sb.toString();
  }
  
  public <K,V>A withAdditionalProperties(Map<String,Object> additionalProperties) {
    if (additionalProperties == null) {
      this.additionalProperties = null;
    } else {
      this.additionalProperties = new LinkedHashMap(additionalProperties);
    }
    return (A) this;
  }
  
  public A withAuthOptions(AuthOptions authOptions) {
    this._visitables.remove("authOptions");
    if (authOptions != null) {
        this.authOptions = new AuthOptionsBuilder(authOptions);
        this._visitables.get("authOptions").add(this.authOptions);
    } else {
        this.authOptions = null;
        this._visitables.get("authOptions").remove(this.authOptions);
    }
    return (A) this;
  }
  
  public A withAutoscalerOptions(AutoscalerOptions autoscalerOptions) {
    this._visitables.remove("autoscalerOptions");
    if (autoscalerOptions != null) {
        this.autoscalerOptions = new AutoscalerOptionsBuilder(autoscalerOptions);
        this._visitables.get("autoscalerOptions").add(this.autoscalerOptions);
    } else {
        this.autoscalerOptions = null;
        this._visitables.get("autoscalerOptions").remove(this.autoscalerOptions);
    }
    return (A) this;
  }
  
  public A withEnableInTreeAutoscaling() {
    return withEnableInTreeAutoscaling(true);
  }
  
  public A withEnableInTreeAutoscaling(Boolean enableInTreeAutoscaling) {
    this.enableInTreeAutoscaling = enableInTreeAutoscaling;
    return (A) this;
  }
  
  public A withGcsFaultToleranceOptions(GcsFaultToleranceOptions gcsFaultToleranceOptions) {
    this._visitables.remove("gcsFaultToleranceOptions");
    if (gcsFaultToleranceOptions != null) {
        this.gcsFaultToleranceOptions = new GcsFaultToleranceOptionsBuilder(gcsFaultToleranceOptions);
        this._visitables.get("gcsFaultToleranceOptions").add(this.gcsFaultToleranceOptions);
    } else {
        this.gcsFaultToleranceOptions = null;
        this._visitables.get("gcsFaultToleranceOptions").remove(this.gcsFaultToleranceOptions);
    }
    return (A) this;
  }
  
  public A withHeadGroupSpec(HeadGroupSpec headGroupSpec) {
    this._visitables.remove("headGroupSpec");
    if (headGroupSpec != null) {
        this.headGroupSpec = new HeadGroupSpecBuilder(headGroupSpec);
        this._visitables.get("headGroupSpec").add(this.headGroupSpec);
    } else {
        this.headGroupSpec = null;
        this._visitables.get("headGroupSpec").remove(this.headGroupSpec);
    }
    return (A) this;
  }
  
  public <K,V>A withHeadServiceAnnotations(Map<String,String> headServiceAnnotations) {
    if (headServiceAnnotations == null) {
      this.headServiceAnnotations = null;
    } else {
      this.headServiceAnnotations = new LinkedHashMap(headServiceAnnotations);
    }
    return (A) this;
  }
  
  public A withHistoryServerOptions(HistoryServerOptions historyServerOptions) {
    this._visitables.remove("historyServerOptions");
    if (historyServerOptions != null) {
        this.historyServerOptions = new HistoryServerOptionsBuilder(historyServerOptions);
        this._visitables.get("historyServerOptions").add(this.historyServerOptions);
    } else {
        this.historyServerOptions = null;
        this._visitables.get("historyServerOptions").remove(this.historyServerOptions);
    }
    return (A) this;
  }
  
  public A withIdleSuspend() {
    return withIdleSuspend(true);
  }
  
  public A withIdleSuspend(Boolean idleSuspend) {
    this.idleSuspend = idleSuspend;
    return (A) this;
  }
  
  public A withIdleTerminationOptions(IdleTerminationOptions idleTerminationOptions) {
    this._visitables.remove("idleTerminationOptions");
    if (idleTerminationOptions != null) {
        this.idleTerminationOptions = new IdleTerminationOptionsBuilder(idleTerminationOptions);
        this._visitables.get("idleTerminationOptions").add(this.idleTerminationOptions);
    } else {
        this.idleTerminationOptions = null;
        this._visitables.get("idleTerminationOptions").remove(this.idleTerminationOptions);
    }
    return (A) this;
  }
  
  public A withManagedBy(String managedBy) {
    this.managedBy = managedBy;
    return (A) this;
  }
  
  public A withNetworkPolicy(NetworkPolicyConfig networkPolicy) {
    this._visitables.remove("networkPolicy");
    if (networkPolicy != null) {
        this.networkPolicy = new NetworkPolicyConfigBuilder(networkPolicy);
        this._visitables.get("networkPolicy").add(this.networkPolicy);
    } else {
        this.networkPolicy = null;
        this._visitables.get("networkPolicy").remove(this.networkPolicy);
    }
    return (A) this;
  }
  
  public AuthOptionsNested<A> withNewAuthOptions() {
    return new AuthOptionsNested(null);
  }
  
  public A withNewAuthOptions(Boolean enableK8sTokenAuth,String mode,String secretName) {
    return (A) this.withAuthOptions(new AuthOptions(enableK8sTokenAuth, mode, secretName));
  }
  
  public AuthOptionsNested<A> withNewAuthOptionsLike(AuthOptions item) {
    return new AuthOptionsNested(item);
  }
  
  public AutoscalerOptionsNested<A> withNewAutoscalerOptions() {
    return new AutoscalerOptionsNested(null);
  }
  
  public AutoscalerOptionsNested<A> withNewAutoscalerOptionsLike(AutoscalerOptions item) {
    return new AutoscalerOptionsNested(item);
  }
  
  public GcsFaultToleranceOptionsNested<A> withNewGcsFaultToleranceOptions() {
    return new GcsFaultToleranceOptionsNested(null);
  }
  
  public GcsFaultToleranceOptionsNested<A> withNewGcsFaultToleranceOptionsLike(GcsFaultToleranceOptions item) {
    return new GcsFaultToleranceOptionsNested(item);
  }
  
  public HeadGroupSpecNested<A> withNewHeadGroupSpec() {
    return new HeadGroupSpecNested(null);
  }
  
  public HeadGroupSpecNested<A> withNewHeadGroupSpecLike(HeadGroupSpec item) {
    return new HeadGroupSpecNested(item);
  }
  
  public HistoryServerOptionsNested<A> withNewHistoryServerOptions() {
    return new HistoryServerOptionsNested(null);
  }
  
  public HistoryServerOptionsNested<A> withNewHistoryServerOptionsLike(HistoryServerOptions item) {
    return new HistoryServerOptionsNested(item);
  }
  
  public IdleTerminationOptionsNested<A> withNewIdleTerminationOptions() {
    return new IdleTerminationOptionsNested(null);
  }
  
  public A withNewIdleTerminationOptions(String policy,Integer timeoutSeconds) {
    return (A) this.withIdleTerminationOptions(new IdleTerminationOptions(policy, timeoutSeconds));
  }
  
  public IdleTerminationOptionsNested<A> withNewIdleTerminationOptionsLike(IdleTerminationOptions item) {
    return new IdleTerminationOptionsNested(item);
  }
  
  public NetworkPolicyNested<A> withNewNetworkPolicy() {
    return new NetworkPolicyNested(null);
  }
  
  public NetworkPolicyNested<A> withNewNetworkPolicyLike(NetworkPolicyConfig item) {
    return new NetworkPolicyNested(item);
  }
  
  public TlsOptionsNested<A> withNewTlsOptions() {
    return new TlsOptionsNested(null);
  }
  
  public A withNewTlsOptions(Boolean enabled) {
    return (A) this.withTlsOptions(new TLSOptions(enabled));
  }
  
  public TlsOptionsNested<A> withNewTlsOptionsLike(TLSOptions item) {
    return new TlsOptionsNested(item);
  }
  
  public UpgradeStrategyNested<A> withNewUpgradeStrategy() {
    return new UpgradeStrategyNested(null);
  }
  
  public A withNewUpgradeStrategy(String type) {
    return (A) this.withUpgradeStrategy(new RayClusterUpgradeStrategy(type));
  }
  
  public UpgradeStrategyNested<A> withNewUpgradeStrategyLike(RayClusterUpgradeStrategy item) {
    return new UpgradeStrategyNested(item);
  }
  
  public A withRayVersion(String rayVersion) {
    this.rayVersion = rayVersion;
    return (A) this;
  }
  
  public A withSuspend() {
    return withSuspend(true);
  }
  
  public A withSuspend(Boolean suspend) {
    this.suspend = suspend;
    return (A) this;
  }
  
  public A withTlsOptions(TLSOptions tlsOptions) {
    this._visitables.remove("tlsOptions");
    if (tlsOptions != null) {
        this.tlsOptions = new TLSOptionsBuilder(tlsOptions);
        this._visitables.get("tlsOptions").add(this.tlsOptions);
    } else {
        this.tlsOptions = null;
        this._visitables.get("tlsOptions").remove(this.tlsOptions);
    }
    return (A) this;
  }
  
  public A withUpgradeStrategy(RayClusterUpgradeStrategy upgradeStrategy) {
    this._visitables.remove("upgradeStrategy");
    if (upgradeStrategy != null) {
        this.upgradeStrategy = new RayClusterUpgradeStrategyBuilder(upgradeStrategy);
        this._visitables.get("upgradeStrategy").add(this.upgradeStrategy);
    } else {
        this.upgradeStrategy = null;
        this._visitables.get("upgradeStrategy").remove(this.upgradeStrategy);
    }
    return (A) this;
  }
  
  public A withWorkerGroupSpecs(List<WorkerGroupSpec> workerGroupSpecs) {
    if (this.workerGroupSpecs != null) {
      this._visitables.get("workerGroupSpecs").clear();
    }
    if (workerGroupSpecs != null) {
        this.workerGroupSpecs = new ArrayList();
        for (WorkerGroupSpec item : workerGroupSpecs) {
          this.addToWorkerGroupSpecs(item);
        }
    } else {
      this.workerGroupSpecs = null;
    }
    return (A) this;
  }
  
  public A withWorkerGroupSpecs(WorkerGroupSpec... workerGroupSpecs) {
    if (this.workerGroupSpecs != null) {
        this.workerGroupSpecs.clear();
        _visitables.remove("workerGroupSpecs");
    }
    if (workerGroupSpecs != null) {
      for (WorkerGroupSpec item : workerGroupSpecs) {
        this.addToWorkerGroupSpecs(item);
      }
    }
    return (A) this;
  }
  public class AuthOptionsNested<N> extends AuthOptionsFluent<AuthOptionsNested<N>> implements Nested<N>{
  
    AuthOptionsBuilder builder;
  
    AuthOptionsNested(AuthOptions item) {
      this.builder = new AuthOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withAuthOptions(builder.build());
    }
    
    public N endAuthOptions() {
      return and();
    }
    
  }
  public class AutoscalerOptionsNested<N> extends AutoscalerOptionsFluent<AutoscalerOptionsNested<N>> implements Nested<N>{
  
    AutoscalerOptionsBuilder builder;
  
    AutoscalerOptionsNested(AutoscalerOptions item) {
      this.builder = new AutoscalerOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withAutoscalerOptions(builder.build());
    }
    
    public N endAutoscalerOptions() {
      return and();
    }
    
  }
  public class GcsFaultToleranceOptionsNested<N> extends GcsFaultToleranceOptionsFluent<GcsFaultToleranceOptionsNested<N>> implements Nested<N>{
  
    GcsFaultToleranceOptionsBuilder builder;
  
    GcsFaultToleranceOptionsNested(GcsFaultToleranceOptions item) {
      this.builder = new GcsFaultToleranceOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withGcsFaultToleranceOptions(builder.build());
    }
    
    public N endGcsFaultToleranceOptions() {
      return and();
    }
    
  }
  public class HeadGroupSpecNested<N> extends HeadGroupSpecFluent<HeadGroupSpecNested<N>> implements Nested<N>{
  
    HeadGroupSpecBuilder builder;
  
    HeadGroupSpecNested(HeadGroupSpec item) {
      this.builder = new HeadGroupSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withHeadGroupSpec(builder.build());
    }
    
    public N endHeadGroupSpec() {
      return and();
    }
    
  }
  public class HistoryServerOptionsNested<N> extends HistoryServerOptionsFluent<HistoryServerOptionsNested<N>> implements Nested<N>{
  
    HistoryServerOptionsBuilder builder;
  
    HistoryServerOptionsNested(HistoryServerOptions item) {
      this.builder = new HistoryServerOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withHistoryServerOptions(builder.build());
    }
    
    public N endHistoryServerOptions() {
      return and();
    }
    
  }
  public class IdleTerminationOptionsNested<N> extends IdleTerminationOptionsFluent<IdleTerminationOptionsNested<N>> implements Nested<N>{
  
    IdleTerminationOptionsBuilder builder;
  
    IdleTerminationOptionsNested(IdleTerminationOptions item) {
      this.builder = new IdleTerminationOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withIdleTerminationOptions(builder.build());
    }
    
    public N endIdleTerminationOptions() {
      return and();
    }
    
  }
  public class NetworkPolicyNested<N> extends NetworkPolicyConfigFluent<NetworkPolicyNested<N>> implements Nested<N>{
  
    NetworkPolicyConfigBuilder builder;
  
    NetworkPolicyNested(NetworkPolicyConfig item) {
      this.builder = new NetworkPolicyConfigBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withNetworkPolicy(builder.build());
    }
    
    public N endNetworkPolicy() {
      return and();
    }
    
  }
  public class TlsOptionsNested<N> extends TLSOptionsFluent<TlsOptionsNested<N>> implements Nested<N>{
  
    TLSOptionsBuilder builder;
  
    TlsOptionsNested(TLSOptions item) {
      this.builder = new TLSOptionsBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withTlsOptions(builder.build());
    }
    
    public N endTlsOptions() {
      return and();
    }
    
  }
  public class UpgradeStrategyNested<N> extends RayClusterUpgradeStrategyFluent<UpgradeStrategyNested<N>> implements Nested<N>{
  
    RayClusterUpgradeStrategyBuilder builder;
  
    UpgradeStrategyNested(RayClusterUpgradeStrategy item) {
      this.builder = new RayClusterUpgradeStrategyBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.withUpgradeStrategy(builder.build());
    }
    
    public N endUpgradeStrategy() {
      return and();
    }
    
  }
  public class WorkerGroupSpecsNested<N> extends WorkerGroupSpecFluent<WorkerGroupSpecsNested<N>> implements Nested<N>{
  
    WorkerGroupSpecBuilder builder;
    int index;
  
    WorkerGroupSpecsNested(int index,WorkerGroupSpec item) {
      this.index = index;
      this.builder = new WorkerGroupSpecBuilder(this, item);
    }
  
    public N and() {
      return (N) RayClusterSpecFluent.this.setToWorkerGroupSpecs(index, builder.build());
    }
    
    public N endWorkerGroupSpec() {
      return and();
    }
    
  }
}