package com.example.deviceservice.model;

import java.time.LocalDateTime;

import com.example.deviceservice.enums.EventStatus;
import com.example.deviceservice.enums.EventType;
import com.example.deviceservice.enums.ProcessingStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "device_event")
public class DeviceEvent {
	
	@Id
    private String eventId;
    private String deviceId;
    private String storeId;
    private String itemId;
    @Enumerated(EnumType.STRING)
    private EventType eventType;

    @Enumerated(EnumType.STRING)
    private EventStatus status;

    @Enumerated(EnumType.STRING)
    private ProcessingStatus processingStatus;
    private LocalDateTime eventTime;
    private LocalDateTime processedTime;

    public DeviceEvent() {
    }

    public DeviceEvent(String eventId, String deviceId, String storeId,
                       EventType eventType, String itemId, EventStatus status,
                       LocalDateTime eventTime, LocalDateTime processedTime) {
        this.eventId = eventId;
        this.deviceId = deviceId;
        this.storeId = storeId;
        this.eventType = eventType;
        this.itemId = itemId;
        this.status = status;
        this.eventTime = eventTime;
        this.processedTime = processedTime;
    }

    public ProcessingStatus getProcessingStatus() {
		return processingStatus;
	}

    public void setProcessingStatus(ProcessingStatus processingStatus) {
        this.processingStatus = processingStatus;
    }

	public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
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

    public LocalDateTime getProcessedTime() {
        return processedTime;
    }

    public void setProcessedTime(LocalDateTime processedTime) {
        this.processedTime = processedTime;
    }
}