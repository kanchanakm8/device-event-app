package com.example.deviceservice.consumer;
//import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.deviceservice.model.DeviceEvent;
import com.example.deviceservice.storage.EventStorage;

@Service
public class EventConsumer {

    private final EventStorage storage;

    public EventConsumer(EventStorage storage) {
        this.storage = storage;
    }

    //@KafkaListener(topics = "device-events", groupId = "device-group")
    public void consume(DeviceEvent event) {
        System.out.println("Consumed event: " + event);
        storage.save(event);
    }
}