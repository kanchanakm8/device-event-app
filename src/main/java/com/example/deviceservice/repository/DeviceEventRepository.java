package com.example.deviceservice.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.deviceservice.enums.EventType;
import com.example.deviceservice.model.DeviceEvent;

public interface DeviceEventRepository extends JpaRepository<DeviceEvent, String> {
	List<DeviceEvent> findByDeviceId(String deviceId);

	List<DeviceEvent> findByStoreId(String storeId);

	List<DeviceEvent> findByEventType(EventType eventType);

	Page<DeviceEvent> findByDeviceId(String deviceId, Pageable pageable);

	Page<DeviceEvent> findByStoreId(String storeId, Pageable pageable);

	Page<DeviceEvent> findByEventType(EventType eventType, Pageable pageable);

}