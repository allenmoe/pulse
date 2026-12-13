package io.github.allenmoe.pulse.monitor;

import java.time.Instant;

public record MonitorResponse(
        Long id,
        String name,
        MonitorType type,
        String url,
        String host,
        Integer port,
        Integer expectedStatus,
        String keyword,
        int intervalSeconds,
        int timeoutMs,
        int slowThresholdMs,
        int failureThreshold,
        int recoveryThreshold,
        boolean showOnStatusPage,
        MonitorState state,
        Instant nextCheckAt,
        Instant createdAt,
        Instant updatedAt) {

    public static MonitorResponse from(Monitor monitor) {
        return new MonitorResponse(
                monitor.getId(),
                monitor.getName(),
                monitor.getType(),
                monitor.getUrl(),
                monitor.getHost(),
                monitor.getPort(),
                monitor.getExpectedStatus(),
                monitor.getKeyword(),
                monitor.getIntervalSeconds(),
                monitor.getTimeoutMs(),
                monitor.getSlowThresholdMs(),
                monitor.getFailureThreshold(),
                monitor.getRecoveryThreshold(),
                monitor.isShowOnStatusPage(),
                monitor.getState(),
                monitor.getNextCheckAt(),
                monitor.getCreatedAt(),
                monitor.getUpdatedAt());
    }
}
