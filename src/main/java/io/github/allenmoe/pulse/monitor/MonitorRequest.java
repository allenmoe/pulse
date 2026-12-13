package io.github.allenmoe.pulse.monitor;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

import java.util.Objects;

public record MonitorRequest(
        @NotBlank
        @Size(max = 100)
        String name,
        @NotNull
        MonitorType type,
        @Size(max = 2048)
        @URL(regexp = "^https?://.*", message = "url must be a valid http or https address")
        String url,
        @Size(max = 255)
        String host,
        @Min(value = 1)
        @Max(value = 65535)
        Integer port,
        @Min(value = 100)
        @Max(value = 599)
        Integer expectedStatus,
        @Size(max = 255)
        String keyword,
        @Min(value = 10)
        @Max(value = 86400)
        Integer intervalSeconds,
        @Min(value = 100)
        @Max(value = 60000)
        Integer timeoutMs,
        @Min(value = 100)
        @Max(value = 10000)
        Integer slowThresholdMs,
        @Min(value = 1)
        @Max(value = 10)
        Integer failureThreshold,
        @Min(value = 1)
        @Max(value = 10)
        Integer recoveryThreshold,
        Boolean showOnStatusPage
) {
    @AssertTrue(message = "url is required for HTTP and KEYWORD monitors")
    public boolean isUrlPresentWhenRequired() {
        if (type == null) {
            return true;
        } else if (type == MonitorType.HTTP || type == MonitorType.KEYWORD) {
            return url != null && !url.isBlank();
        }
        return true;
    }

    @AssertTrue(message = "keyword is required for KEYWORD monitors")
    public boolean isKeywordPresentWhenRequired() {
        if (type == null) {
            return true;
        } else if (type == MonitorType.KEYWORD) {
            return keyword != null && !keyword.isBlank();
        }
        return true;
    }

    @AssertTrue(message = "host is required for TCP monitors")
    public boolean isHostPresentWhenRequired() {
        if (type == null) {
            return true;
        } else if (type == MonitorType.TCP) {
            return host != null && !host.isBlank();
        }
        return true;
    }

    @AssertTrue(message = "port is required for TCP monitors")
    public boolean isPortPresentWhenRequired() {
        if (type == null) {
            return true;
        } else if (type == MonitorType.TCP) {
            return port != null;
        }
        return true;
    }

    @AssertTrue(message = "slowThresholdMs must be less than timeoutMs")
    public boolean isSlowThresholdValid() {
        int slow = Objects.requireNonNullElse(slowThresholdMs, Monitor.DEFAULT_SLOW_THRESHOLD_MS);
        int timeout = Objects.requireNonNullElse(timeoutMs, Monitor.DEFAULT_TIMEOUT_MS);
        return slow < timeout;
    }
}
