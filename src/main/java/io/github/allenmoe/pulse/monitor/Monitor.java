package io.github.allenmoe.pulse.monitor;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Time;
import java.time.Instant;
import java.time.LocalTime;

@Entity
@Table(name="monitor")
public class Monitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private MonitorType type;

    private String url;

    private String host;

    private Integer port;

    private Integer expectedStatus;

    private String keyword;

    private int intervalSeconds = 60;

    private int timeoutMs = 5000;

    private int slowThresholdMs = 2000;

    private int failureThreshold = 3;

    private int recoveryThreshold = 2;

    @Enumerated(EnumType.STRING)
    private MonitorState state = MonitorState.UNKNOWN;

    private int consecutiveFailures;

    private int consecutiveSuccesses;

    private boolean showOnStatusPage;

    private Instant nextCheckAt;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

    protected Monitor() {
    }

    public Monitor(String name, MonitorType type) {
        this.name = name;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MonitorType getType() {
        return type;
    }

    public void setType(MonitorType type) {
        this.type = type;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Integer getExpectedStatus() {
        return expectedStatus;
    }

    public void setExpectedStatus(Integer expectedStatus) {
        this.expectedStatus = expectedStatus;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public int getIntervalSeconds() {
        return intervalSeconds;
    }

    public void setIntervalSeconds(int intervalSeconds) {
        this.intervalSeconds = intervalSeconds;
    }

    public int getTimeoutMs() {
        return timeoutMs;
    }

    public void setTimeoutMs(int timeoutMs) {
        this.timeoutMs = timeoutMs;
    }

    public int getSlowThresholdMs() {
        return slowThresholdMs;
    }

    public void setSlowThresholdMs(int slowThresholdMs) {
        this.slowThresholdMs = slowThresholdMs;
    }

    public int getFailureThreshold() {
        return failureThreshold;
    }

    public void setFailureThreshold(int failureThreshold) {
        this.failureThreshold = failureThreshold;
    }

    public int getRecoveryThreshold() {
        return recoveryThreshold;
    }

    public void setRecoveryThreshold(int recoveryThreshold) {
        this.recoveryThreshold = recoveryThreshold;
    }

    public MonitorState getState() {
        return state;
    }

    public void setState(MonitorState state) {
        this.state = state;
    }

    public int getConsecutiveFailures() {
        return consecutiveFailures;
    }

    public int getConsecutiveSuccesses() {
        return consecutiveSuccesses;
    }

    public boolean isShowOnStatusPage() {
        return showOnStatusPage;
    }

    public void setShowOnStatusPage(boolean showOnStatusPage) {
        this.showOnStatusPage = showOnStatusPage;
    }

    public Instant getNextCheckAt() {
        return nextCheckAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
