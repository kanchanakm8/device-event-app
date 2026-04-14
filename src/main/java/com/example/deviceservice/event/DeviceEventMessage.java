package com.example.deviceservice.event;
import com.example.deviceservice.dto.DeviceEventRequest;

public class DeviceEventMessage {

    private final DeviceEventRequest request;

    public DeviceEventMessage(DeviceEventRequest request) {
        this.request = request;
    }

    public DeviceEventRequest getRequest() {
        return request;
    }
}