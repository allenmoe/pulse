package io.github.allenmoe.pulse.monitor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class MonitorService {

    private final MonitorRepository monitorRepository;

    public MonitorService(MonitorRepository monitorRepository) {
        this.monitorRepository = monitorRepository;
    }

    @Transactional
    public MonitorResponse create(MonitorRequest monitorRequest) {
        Monitor monitor = new Monitor(monitorRequest.name(), monitorRequest.type());
        applyRequest(monitor, monitorRequest);
        Monitor saved = monitorRepository.save(monitor);
        return MonitorResponse.from(saved);
    }

    @Transactional
    public MonitorResponse update(Long id, MonitorRequest request) {
        Monitor monitor = monitorRepository.findById(id)
                .orElseThrow(() -> new MonitorNotFoundException(id));
        applyRequest(monitor, request);
        return MonitorResponse.from(monitor);
    }

    @Transactional(readOnly = true)
    public MonitorResponse findById(Long id) {
        Monitor monitor = monitorRepository.findById(id).orElseThrow(() -> new MonitorNotFoundException(id));
        return MonitorResponse.from(monitor);
    }

    @Transactional(readOnly = true)
    public List<MonitorResponse> findAll() {
        List<Monitor> monitors = monitorRepository.findAll();
        return monitors.stream()
                .map(MonitorResponse::from)
                .toList();
    }

    @Transactional
    public void delete(Long id) {
        if (!monitorRepository.existsById(id)) {
            throw new MonitorNotFoundException(id);
        }
        monitorRepository.deleteById(id);
    }

    private void applyRequest(Monitor monitor, MonitorRequest request) {
        monitor.setName(request.name());
        monitor.setType(request.type());
        monitor.setUrl(request.url());
        monitor.setHost(request.host());
        monitor.setPort(request.port());
        monitor.setExpectedStatus(request.expectedStatus());
        monitor.setKeyword(request.keyword());
        monitor.setIntervalSeconds(Objects.requireNonNullElse(request.intervalSeconds(), Monitor.DEFAULT_INTERVAL_SECONDS));
        monitor.setTimeoutMs(Objects.requireNonNullElse(request.timeoutMs(), Monitor.DEFAULT_TIMEOUT_MS));
        monitor.setSlowThresholdMs(Objects.requireNonNullElse(request.slowThresholdMs(), Monitor.DEFAULT_SLOW_THRESHOLD_MS));
        monitor.setFailureThreshold(Objects.requireNonNullElse(request.failureThreshold(), Monitor.DEFAULT_FAILURE_THRESHOLD));
        monitor.setRecoveryThreshold(Objects.requireNonNullElse(request.recoveryThreshold(), Monitor.DEFAULT_RECOVERY_THRESHOLD));
        monitor.setShowOnStatusPage(Objects.requireNonNullElse(request.showOnStatusPage(), false));
    }
}
