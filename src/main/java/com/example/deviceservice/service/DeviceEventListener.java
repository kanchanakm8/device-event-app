package com.example.deviceservice.service;
import com.example.deviceservice.event.DeviceEventMessage;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class DeviceEventListener {

    private final DeviceEventService deviceEventService;

    public DeviceEventListener(DeviceEventService deviceEventService) {
        this.deviceEventService = deviceEventService;
    }

    @Async
    @EventListener
    public void handleDeviceEvent(DeviceEventMessage message) {
        deviceEventService.createEvent(message.getRequest());
        System.out.println("Event processed asynchronously for device: "
                + message.getRequest().getDeviceId());
    }
}