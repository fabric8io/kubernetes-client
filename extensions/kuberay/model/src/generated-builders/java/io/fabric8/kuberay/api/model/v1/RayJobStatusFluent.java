package io.fabric8.kuberay.api.model.v1;

import io.fabric8.kubernetes.api.builder.BaseFluent;
import io.fabric8.kubernetes.api.builder.Nested;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Generated
 */
@SuppressWarnings("unchecked")
public class RayJobStatusFluent<A extends io.fabric8.kuberay.api.model.v1.RayJobStatusFluent<A>> extends BaseFluent<A>{

  private Map<String,Object> additionalProperties;
  private String dashboardURL;
  private String endTime;
  private Integer failed;
  private String jobDeploymentStatus;
  private String jobId;
  private String jobStatus;
  private String jobStatusCheckFailureStartTime;
  private String message;
  private Long observedGeneration;
  private String rayClusterName;
  private RayClusterStatusBuilder rayClusterStatus;
  private RayJobStatusInfoBuilder rayJobInfo;
  private String reason;
  private String startTime;
  private Integer succeeded;

  public RayJobStatusFluent() {
  }
  
  public RayJobStatusFluent(RayJobStatus instance) {
    this.copyInstance(instance);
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
  
  public RayClusterStatus buildRayClusterStatus() {
    return this.rayClusterStatus != null ? this.rayClusterStatus.build() : null;
  }
  
  public RayJobStatusInfo buildRayJobInfo() {
    return this.rayJobInfo != null ? this.rayJobInfo.build() : null;
  }
  
  protected void copyInstance(RayJobStatus instance) {
    instance = instance != null ? instance : new RayJobStatus();
    if (instance != null) {
        this.withDashboardURL(instance.getDashboardURL());
        this.withEndTime(instance.getEndTime());
        this.withFailed(instance.getFailed());
        this.withJobDeploymentStatus(instance.getJobDeploymentStatus());
        this.withJobId(instance.getJobId());
        this.withJobStatus(instance.getJobStatus());
        this.withJobStatusCheckFailureStartTime(instance.getJobStatusCheckFailureStartTime());
        this.withMessage(instance.getMessage());
        this.withObservedGeneration(instance.getObservedGeneration());
        this.withRayClusterName(instance.getRayClusterName());
        this.withRayClusterStatus(instance.getRayClusterStatus());
        this.withRayJobInfo(instance.getRayJobInfo());
        this.withReason(instance.getReason());
        this.withStartTime(instance.getStartTime());
        this.withSucceeded(instance.getSucceeded());
        this.withAdditionalProperties(instance.getAdditionalProperties());
    }
  }
  
  public RayClusterStatusNested<A> editOrNewRayClusterStatus() {
    return this.withNewRayClusterStatusLike(Optional.ofNullable(this.buildRayClusterStatus()).orElse(new RayClusterStatusBuilder().build()));
  }
  
  public RayClusterStatusNested<A> editOrNewRayClusterStatusLike(RayClusterStatus item) {
    return this.withNewRayClusterStatusLike(Optional.ofNullable(this.buildRayClusterStatus()).orElse(item));
  }
  
  public RayJobInfoNested<A> editOrNewRayJobInfo() {
    return this.withNewRayJobInfoLike(Optional.ofNullable(this.buildRayJobInfo()).orElse(new RayJobStatusInfoBuilder().build()));
  }
  
  public RayJobInfoNested<A> editOrNewRayJobInfoLike(RayJobStatusInfo item) {
    return this.withNewRayJobInfoLike(Optional.ofNullable(this.buildRayJobInfo()).orElse(item));
  }
  
  public RayClusterStatusNested<A> editRayClusterStatus() {
    return this.withNewRayClusterStatusLike(Optional.ofNullable(this.buildRayClusterStatus()).orElse(null));
  }
  
  public RayJobInfoNested<A> editRayJobInfo() {
    return this.withNewRayJobInfoLike(Optional.ofNullable(this.buildRayJobInfo()).orElse(null));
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
    RayJobStatusFluent that = (RayJobStatusFluent) o;
    if (!(Objects.equals(dashboardURL, that.dashboardURL))) {
      return false;
    }
    if (!(Objects.equals(endTime, that.endTime))) {
      return false;
    }
    if (!(Objects.equals(failed, that.failed))) {
      return false;
    }
    if (!(Objects.equals(jobDeploymentStatus, that.jobDeploymentStatus))) {
      return false;
    }
    if (!(Objects.equals(jobId, that.jobId))) {
      return false;
    }
    if (!(Objects.equals(jobStatus, that.jobStatus))) {
      return false;
    }
    if (!(Objects.equals(jobStatusCheckFailureStartTime, that.jobStatusCheckFailureStartTime))) {
      return false;
    }
    if (!(Objects.equals(message, that.message))) {
      return false;
    }
    if (!(Objects.equals(observedGeneration, that.observedGeneration))) {
      return false;
    }
    if (!(Objects.equals(rayClusterName, that.rayClusterName))) {
      return false;
    }
    if (!(Objects.equals(rayClusterStatus, that.rayClusterStatus))) {
      return false;
    }
    if (!(Objects.equals(rayJobInfo, that.rayJobInfo))) {
      return false;
    }
    if (!(Objects.equals(reason, that.reason))) {
      return false;
    }
    if (!(Objects.equals(startTime, that.startTime))) {
      return false;
    }
    if (!(Objects.equals(succeeded, that.succeeded))) {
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
  
  public String getDashboardURL() {
    return this.dashboardURL;
  }
  
  public String getEndTime() {
    return this.endTime;
  }
  
  public Integer getFailed() {
    return this.failed;
  }
  
  public String getJobDeploymentStatus() {
    return this.jobDeploymentStatus;
  }
  
  public String getJobId() {
    return this.jobId;
  }
  
  public String getJobStatus() {
    return this.jobStatus;
  }
  
  public String getJobStatusCheckFailureStartTime() {
    return this.jobStatusCheckFailureStartTime;
  }
  
  public String getMessage() {
    return this.message;
  }
  
  public Long getObservedGeneration() {
    return this.observedGeneration;
  }
  
  public String getRayClusterName() {
    return this.rayClusterName;
  }
  
  public String getReason() {
    return this.reason;
  }
  
  public String getStartTime() {
    return this.startTime;
  }
  
  public Integer getSucceeded() {
    return this.succeeded;
  }
  
  public boolean hasAdditionalProperties() {
    return this.additionalProperties != null;
  }
  
  public boolean hasDashboardURL() {
    return this.dashboardURL != null;
  }
  
  public boolean hasEndTime() {
    return this.endTime != null;
  }
  
  public boolean hasFailed() {
    return this.failed != null;
  }
  
  public boolean hasJobDeploymentStatus() {
    return this.jobDeploymentStatus != null;
  }
  
  public boolean hasJobId() {
    return this.jobId != null;
  }
  
  public boolean hasJobStatus() {
    return this.jobStatus != null;
  }
  
  public boolean hasJobStatusCheckFailureStartTime() {
    return this.jobStatusCheckFailureStartTime != null;
  }
  
  public boolean hasMessage() {
    return this.message != null;
  }
  
  public boolean hasObservedGeneration() {
    return this.observedGeneration != null;
  }
  
  public boolean hasRayClusterName() {
    return this.rayClusterName != null;
  }
  
  public boolean hasRayClusterStatus() {
    return this.rayClusterStatus != null;
  }
  
  public boolean hasRayJobInfo() {
    return this.rayJobInfo != null;
  }
  
  public boolean hasReason() {
    return this.reason != null;
  }
  
  public boolean hasStartTime() {
    return this.startTime != null;
  }
  
  public boolean hasSucceeded() {
    return this.succeeded != null;
  }
  
  public int hashCode() {
    return Objects.hash(dashboardURL, endTime, failed, jobDeploymentStatus, jobId, jobStatus, jobStatusCheckFailureStartTime, message, observedGeneration, rayClusterName, rayClusterStatus, rayJobInfo, reason, startTime, succeeded, additionalProperties);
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
  
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("{");
    if (!(dashboardURL == null)) {
        sb.append("dashboardURL:");
        sb.append(dashboardURL);
        sb.append(",");
    }
    if (!(endTime == null)) {
        sb.append("endTime:");
        sb.append(endTime);
        sb.append(",");
    }
    if (!(failed == null)) {
        sb.append("failed:");
        sb.append(failed);
        sb.append(",");
    }
    if (!(jobDeploymentStatus == null)) {
        sb.append("jobDeploymentStatus:");
        sb.append(jobDeploymentStatus);
        sb.append(",");
    }
    if (!(jobId == null)) {
        sb.append("jobId:");
        sb.append(jobId);
        sb.append(",");
    }
    if (!(jobStatus == null)) {
        sb.append("jobStatus:");
        sb.append(jobStatus);
        sb.append(",");
    }
    if (!(jobStatusCheckFailureStartTime == null)) {
        sb.append("jobStatusCheckFailureStartTime:");
        sb.append(jobStatusCheckFailureStartTime);
        sb.append(",");
    }
    if (!(message == null)) {
        sb.append("message:");
        sb.append(message);
        sb.append(",");
    }
    if (!(observedGeneration == null)) {
        sb.append("observedGeneration:");
        sb.append(observedGeneration);
        sb.append(",");
    }
    if (!(rayClusterName == null)) {
        sb.append("rayClusterName:");
        sb.append(rayClusterName);
        sb.append(",");
    }
    if (!(rayClusterStatus == null)) {
        sb.append("rayClusterStatus:");
        sb.append(rayClusterStatus);
        sb.append(",");
    }
    if (!(rayJobInfo == null)) {
        sb.append("rayJobInfo:");
        sb.append(rayJobInfo);
        sb.append(",");
    }
    if (!(reason == null)) {
        sb.append("reason:");
        sb.append(reason);
        sb.append(",");
    }
    if (!(startTime == null)) {
        sb.append("startTime:");
        sb.append(startTime);
        sb.append(",");
    }
    if (!(succeeded == null)) {
        sb.append("succeeded:");
        sb.append(succeeded);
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
  
  public A withDashboardURL(String dashboardURL) {
    this.dashboardURL = dashboardURL;
    return (A) this;
  }
  
  public A withEndTime(String endTime) {
    this.endTime = endTime;
    return (A) this;
  }
  
  public A withFailed(Integer failed) {
    this.failed = failed;
    return (A) this;
  }
  
  public A withJobDeploymentStatus(String jobDeploymentStatus) {
    this.jobDeploymentStatus = jobDeploymentStatus;
    return (A) this;
  }
  
  public A withJobId(String jobId) {
    this.jobId = jobId;
    return (A) this;
  }
  
  public A withJobStatus(String jobStatus) {
    this.jobStatus = jobStatus;
    return (A) this;
  }
  
  public A withJobStatusCheckFailureStartTime(String jobStatusCheckFailureStartTime) {
    this.jobStatusCheckFailureStartTime = jobStatusCheckFailureStartTime;
    return (A) this;
  }
  
  public A withMessage(String message) {
    this.message = message;
    return (A) this;
  }
  
  public RayClusterStatusNested<A> withNewRayClusterStatus() {
    return new RayClusterStatusNested(null);
  }
  
  public RayClusterStatusNested<A> withNewRayClusterStatusLike(RayClusterStatus item) {
    return new RayClusterStatusNested(item);
  }
  
  public RayJobInfoNested<A> withNewRayJobInfo() {
    return new RayJobInfoNested(null);
  }
  
  public A withNewRayJobInfo(String endTime,String startTime) {
    return (A) this.withRayJobInfo(new RayJobStatusInfo(endTime, startTime));
  }
  
  public RayJobInfoNested<A> withNewRayJobInfoLike(RayJobStatusInfo item) {
    return new RayJobInfoNested(item);
  }
  
  public A withObservedGeneration(Long observedGeneration) {
    this.observedGeneration = observedGeneration;
    return (A) this;
  }
  
  public A withRayClusterName(String rayClusterName) {
    this.rayClusterName = rayClusterName;
    return (A) this;
  }
  
  public A withRayClusterStatus(RayClusterStatus rayClusterStatus) {
    this._visitables.remove("rayClusterStatus");
    if (rayClusterStatus != null) {
        this.rayClusterStatus = new RayClusterStatusBuilder(rayClusterStatus);
        this._visitables.get("rayClusterStatus").add(this.rayClusterStatus);
    } else {
        this.rayClusterStatus = null;
        this._visitables.get("rayClusterStatus").remove(this.rayClusterStatus);
    }
    return (A) this;
  }
  
  public A withRayJobInfo(RayJobStatusInfo rayJobInfo) {
    this._visitables.remove("rayJobInfo");
    if (rayJobInfo != null) {
        this.rayJobInfo = new RayJobStatusInfoBuilder(rayJobInfo);
        this._visitables.get("rayJobInfo").add(this.rayJobInfo);
    } else {
        this.rayJobInfo = null;
        this._visitables.get("rayJobInfo").remove(this.rayJobInfo);
    }
    return (A) this;
  }
  
  public A withReason(String reason) {
    this.reason = reason;
    return (A) this;
  }
  
  public A withStartTime(String startTime) {
    this.startTime = startTime;
    return (A) this;
  }
  
  public A withSucceeded(Integer succeeded) {
    this.succeeded = succeeded;
    return (A) this;
  }
  public class RayClusterStatusNested<N> extends RayClusterStatusFluent<RayClusterStatusNested<N>> implements Nested<N>{
  
    RayClusterStatusBuilder builder;
  
    RayClusterStatusNested(RayClusterStatus item) {
      this.builder = new RayClusterStatusBuilder(this, item);
    }
  
    public N and() {
      return (N) RayJobStatusFluent.this.withRayClusterStatus(builder.build());
    }
    
    public N endRayClusterStatus() {
      return and();
    }
    
  }
  public class RayJobInfoNested<N> extends RayJobStatusInfoFluent<RayJobInfoNested<N>> implements Nested<N>{
  
    RayJobStatusInfoBuilder builder;
  
    RayJobInfoNested(RayJobStatusInfo item) {
      this.builder = new RayJobStatusInfoBuilder(this, item);
    }
  
    public N and() {
      return (N) RayJobStatusFluent.this.withRayJobInfo(builder.build());
    }
    
    public N endRayJobInfo() {
      return and();
    }
    
  }
}