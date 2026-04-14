package com.example.deviceservice.model;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "device_status")
public class DeviceStatus {

	@Id
    private String deviceId;
    private String storeId;
    private String currentStatus;
    private LocalDateTime lastSeen;

    public DeviceStatus() {
    }

    public DeviceStatus(String deviceId, String storeId, String currentStatus, LocalDateTime lastSeen) {
        this.deviceId = deviceId;
        this.storeId = storeId;
        this.currentStatus = currentStatus;
        this.lastSeen = lastSeen;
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

    public String getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(String currentStatus) {
        this.currentStatus = currentStatus;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }

    public void setLastSeen(LocalDateTime lastSeen) {
        this.lastSeen = lastSeen;
    }
}