package com.example.deviceservice.service;

import com.example.deviceservice.dto.DeviceEventRequest;
import com.example.deviceservice.dto.DeviceEventResponseDto;
import com.example.deviceservice.enums.EventType;
import com.example.deviceservice.enums.ProcessingStatus;
import com.example.deviceservice.exception.DeviceNotFoundException;
import com.example.deviceservice.exception.EventNotFoundException;
import com.example.deviceservice.model.DeviceEvent;
import com.example.deviceservice.model.DeviceStatus;
import com.example.deviceservice.repository.DeviceEventRepository;
import com.example.deviceservice.repository.DeviceStatusRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeviceEventService {

	private final DeviceEventRepository deviceEventRepository;
	private final DeviceStatusRepository deviceStatusRepository;
	private final DeviceEventMetricsService metricsService;

	public DeviceEventService(DeviceEventRepository deviceEventRepository,
			DeviceStatusRepository deviceStatusRepository, DeviceEventMetricsService metricsService) {
		this.deviceEventRepository = deviceEventRepository;
		this.deviceStatusRepository = deviceStatusRepository;
		this.metricsService = metricsService;
	}

	public DeviceEvent createEvent(DeviceEventRequest request) {

		metricsService.incrementTotal(); // ✅ event received

		String eventId = UUID.randomUUID().toString();

		DeviceEvent event = new DeviceEvent(eventId, request.getDeviceId(), request.getStoreId(),
				request.getEventType(), request.getItemId(), request.getStatus(), request.getEventTime(),
				LocalDateTime.now());

		event.setProcessingStatus(ProcessingStatus.RECEIVED);

		DeviceEvent saved = deviceEventRepository.save(event);

		try {
			saved.setProcessingStatus(ProcessingStatus.PROCESSING);
			deviceEventRepository.save(saved);

			Thread.sleep(500);

			saved.setProcessingStatus(ProcessingStatus.PROCESSED);
			deviceEventRepository.save(saved);

			metricsService.incrementProcessed(); // ✅ success

		} catch (Exception e) {
			saved.setProcessingStatus(ProcessingStatus.FAILED);
			deviceEventRepository.save(saved);

			metricsService.incrementFailed(); // ❌ failure
		}

		return saved;
	}

	public List<DeviceEvent> getAllEvents() {
		return deviceEventRepository.findAll();
	}

	public DeviceStatus getDeviceStatus(String deviceId) {
		return deviceStatusRepository.findById(deviceId)
				.orElseThrow(() -> new DeviceNotFoundException("Device not found"));
	}

	public List<DeviceEventResponseDto> getEventsByDeviceId(String deviceId) {
		return deviceEventRepository.findByDeviceId(deviceId).stream().map(this::mapToDto).toList();
	}

	public List<DeviceEventResponseDto> getEventsByStoreId(String storeId) {
		return deviceEventRepository.findByStoreId(storeId).stream().map(this::mapToDto).toList();
	}

	public List<DeviceEventResponseDto> getEventsByEventType(EventType eventType) {
		return deviceEventRepository.findByEventType(eventType).stream().map(this::mapToDto).toList();
	}

	public Page<DeviceEventResponseDto> getEventsPaginated(int page, int size, String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);
		Page<DeviceEvent> result = deviceEventRepository.findAll(pageable);

		return result.map(this::mapToDto);
	}

	public Page<DeviceEvent> searchEventEntities(String deviceId, String storeId, String eventType, int page, int size,
			String sortBy, String direction) {
		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		if (deviceId != null && !deviceId.isBlank()) {
			return deviceEventRepository.findByDeviceId(deviceId, pageable);
		}

		if (storeId != null && !storeId.isBlank()) {
			return deviceEventRepository.findByStoreId(storeId, pageable);
		}

		if (eventType != null && !eventType.isBlank()) {
			EventType type = EventType.valueOf(eventType.toUpperCase());
			return deviceEventRepository.findByEventType(type, pageable);
		}

		return deviceEventRepository.findAll(pageable);
	}

	private DeviceEventResponseDto mapToDto(DeviceEvent event) {
		return new DeviceEventResponseDto(event.getEventId(), event.getDeviceId(), event.getStoreId(),
				event.getEventType(), event.getItemId(), event.getStatus(), event.getProcessingStatus(),
				event.getEventTime(), event.getProcessedTime());
	}

	public List<DeviceEventResponseDto> mapToDtoList(List<DeviceEvent> events) {
		return events.stream().map(this::mapToDto).collect(Collectors.toList());
	}

	public List<DeviceEventResponseDto> getAllEventDtos() {
		return deviceEventRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}

	public DeviceEventResponseDto getEventDtoById(String eventId) {
		DeviceEvent event = deviceEventRepository.findById(eventId)
				.orElseThrow(() -> new EventNotFoundException("Event not found with id: " + eventId));

		return mapToDto(event);
	}

	public Page<DeviceEventResponseDto> searchEvents(String deviceId, String storeId, String eventType, int page,
			int size, String sortBy, String direction) {
		Page<DeviceEvent> result = searchEventEntities(deviceId, storeId, eventType, page, size, sortBy, direction);

		return result.map(this::mapToDto);
	}

	public Page<DeviceEventResponseDto> searchEventDtos(String deviceId, String storeId, String eventType, int page,
			int size, String sortBy, String direction) {

		Page<DeviceEvent> result = searchEventEntities(deviceId, storeId, eventType, page, size, sortBy, direction);

		return result.map(this::mapToDto);
	}

}