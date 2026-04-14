package com.example.deviceservice.repository;
import com.example.deviceservice.model.DeviceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceStatusRepository extends JpaRepository<DeviceStatus, String> {
}