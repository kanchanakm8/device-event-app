package com.example.deviceservice.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

import com.example.deviceservice.enums.EventStatus;
import com.example.deviceservice.enums.EventType;
import com.example.deviceservice.enums.ProcessingStatus;

public class DeviceEventRequest {

    @NotBlank(message = "deviceId is required")
    private String deviceId;

    @NotBlank(message = "storeId is required")
    private String storeId;

    @NotNull(message = "eventType is required")
    private EventType eventType;

    private String itemId;

    @NotNull(message = "status is required")
    private EventStatus status;
    
	@NotNull(message = "eventTime is required")
    private LocalDateTime eventTime;

    public DeviceEventRequest() {
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }
}