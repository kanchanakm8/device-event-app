package com.example.deviceservice.storage;
import org.springframework.stereotype.Component;

import com.example.deviceservice.model.DeviceEvent;

import java.util.*;

@Component
public class EventStorage {

    private final Map<String, DeviceEvent> store = new HashMap<>();

    public void save(DeviceEvent event) {
        store.put(event.getEventId(), event);
    }

    public DeviceEvent get(String eventId) {
        return store.get(eventId);
    }

    public List<DeviceEvent> getAll() {
        return new ArrayList<>(store.values());
    }
}