package com.example.eventsystem.dto;

public class EventResponse
{
    private String eventId;
    private String message;

    public EventResponse(String eventId, String message) {
        this.eventId = eventId;
        this.message = message;
    }

    public String getEventId() {
        return eventId;
    }

    public String getMessage() {
        return message;
    }
}
