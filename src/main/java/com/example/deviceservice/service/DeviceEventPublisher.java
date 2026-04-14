package com.example.deviceservice.service;
import com.example.deviceservice.dto.DeviceEventRequest;
import com.example.deviceservice.event.DeviceEventMessage;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class DeviceEventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    public DeviceEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void publish(DeviceEventRequest request) {
        applicationEventPublisher.publishEvent(new DeviceEventMessage(request));
    }
}