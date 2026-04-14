package com.example.deviceservice.dto;
public class DeviceEventResponse {

    private String eventId;
    private String message;

    public DeviceEventResponse() {
    }

    public DeviceEventResponse(String eventId, String message) {
        this.eventId = eventId;
        this.message = message;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}