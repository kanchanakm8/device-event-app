package com.example.deviceservice.controller;

import com.example.deviceservice.service.DeviceEventMetricsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MetricsController {

    private final DeviceEventMetricsService metricsService;

    public MetricsController(DeviceEventMetricsService metricsService) {
        this.metricsService = metricsService;
    }

    @GetMapping("/metrics/custom")
    public Map<String, Integer> getMetrics() {
        return Map.of(
                "totalEvents", metricsService.getTotalEvents(),
                "processedEvents", metricsService.getProcessedEvents(),
                "failedEvents", metricsService.getFailedEvents()
        );
    }
}