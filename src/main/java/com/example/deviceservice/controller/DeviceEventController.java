package com.example.deviceservice.controller;

import com.example.deviceservice.dto.DeviceEventRequest;
import com.example.deviceservice.dto.DeviceEventResponse;
import com.example.deviceservice.dto.DeviceEventResponseDto;
import com.example.deviceservice.dto.PaginatedResponse;
import com.example.deviceservice.enums.EventType;
import com.example.deviceservice.model.DeviceEvent;
import com.example.deviceservice.model.DeviceStatus;
import com.example.deviceservice.service.DeviceEventPublisher;
import com.example.deviceservice.service.DeviceEventService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DeviceEventController {

	private final DeviceEventPublisher deviceEventPublisher;
	private final DeviceEventService deviceEventService;

	public DeviceEventController(DeviceEventPublisher deviceEventPublisher, DeviceEventService deviceEventService) {
		this.deviceEventPublisher = deviceEventPublisher;
		this.deviceEventService = deviceEventService;
	}
//
//    @PostMapping("/device-events")
//    public DeviceEventResponse createEvent(@Valid @RequestBody DeviceEventRequest request) {
//        DeviceEvent savedEvent = deviceEventService.createEvent(request);
//        return new DeviceEventResponse(savedEvent.getEventId(), "Event accepted and stored successfully");
//    }

	@PostMapping("/device-events")
	public DeviceEventResponse createEvent(@Valid @RequestBody DeviceEventRequest request) {
		deviceEventPublisher.publish(request);
		return new DeviceEventResponse(null, "Event accepted and published internally");
	}

//	@GetMapping("/device-events")
//	public List<DeviceEvent> getAllEvents() {
//		return deviceEventService.getAllEvents();
//	}

	@GetMapping("/device-events/{eventId}")
	public DeviceEventResponseDto getEventById(@PathVariable String eventId) {
		return deviceEventService.getEventDtoById(eventId);
	}

	@GetMapping("/devices/{deviceId}/status")
	public DeviceStatus getDeviceStatus(@PathVariable String deviceId) {
		return deviceEventService.getDeviceStatus(deviceId);
	}
	
	@GetMapping("/device-events")
	public List<DeviceEventResponseDto> getEvents(
	        @RequestParam(required = false) String deviceId,
	        @RequestParam(required = false) String storeId,
	        @RequestParam(required = false) EventType eventType) {

	    if (deviceId != null) {
	        return deviceEventService.getEventsByDeviceId(deviceId);
	    }

	    if (storeId != null) {
	        return deviceEventService.getEventsByStoreId(storeId);
	    }

	    if (eventType != null) {
	        return deviceEventService.getEventsByEventType(eventType);
	    }

	    return deviceEventService.getAllEventDtos();
	}
	
	@GetMapping("/device-events/page")
	public PaginatedResponse<DeviceEventResponseDto> getEventsPaginated(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        @RequestParam(defaultValue = "eventTime") String sortBy,
	        @RequestParam(defaultValue = "desc") String direction) {

	    Page<DeviceEventResponseDto> result =
	            deviceEventService.getEventsPaginated(page, size, sortBy, direction);

	    return new PaginatedResponse<>(
	            result.getContent(),
	            result.getNumber(),
	            result.getSize(),
	            result.getTotalElements(),
	            result.getTotalPages()
	    );
	}
	
	@GetMapping("/device-events/search")
    public PaginatedResponse<DeviceEventResponseDto> searchEvents(
            @RequestParam(required = false) String deviceId,
            @RequestParam(required = false) String storeId,
            @RequestParam(required = false) String eventType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "eventTime") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Page<DeviceEventResponseDto> result = deviceEventService.searchEvents(
                deviceId, storeId, eventType, page, size, sortBy, direction);

        return new PaginatedResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }
}