//package com.example.deviceservice.producer;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//import com.example.deviceservice.model.DeviceEvent;
//
//@Service
//public class EventProducer {
//
//    private final KafkaTemplate<String, DeviceEvent> kafkaTemplate;
//
//    public EventProducer(KafkaTemplate<String, DeviceEvent> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    public void sendEvent(DeviceEvent event) {
//        kafkaTemplate.send("device-events", event.getDeviceId(), event);
//    }
//}