package com.example.deviceservice.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class DeviceEventMetricsService {

    private final AtomicInteger totalEvents = new AtomicInteger(0);
    private final AtomicInteger processedEvents = new AtomicInteger(0);
    private final AtomicInteger failedEvents = new AtomicInteger(0);

    public void incrementTotal() {
        totalEvents.incrementAndGet();
    }

    public void incrementProcessed() {
        processedEvents.incrementAndGet();
    }

    public void incrementFailed() {
        failedEvents.incrementAndGet();
    }

    public int getTotalEvents() {
        return totalEvents.get();
    }

    public int getProcessedEvents() {
        return processedEvents.get();
    }

    public int getFailedEvents() {
        return failedEvents.get();
    }
}