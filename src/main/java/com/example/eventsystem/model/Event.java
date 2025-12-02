package com.example.eventsystem.model;

import java.time.Instant;
import java.util.Map;

public class Event
{
    private String eventId;
    private EventType eventType;
    private Map<String, Object> payload;
    private String callbackUrl;
    private EventStatus status;
    private String errorMessage;
    private Instant createdAt;
    private Instant processedAt;

    public Event(String eventId,
                 EventType eventType,
                 Map<String, Object> payload,
                 String callbackUrl) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.payload = payload;
        this.callbackUrl = callbackUrl;
        this.status = EventStatus.ACCEPTED;
        this.createdAt = Instant.now();
    }

    public String getEventId() {
        return eventId;
    }

    public EventType getEventType() {
        return eventType;
    }

    public Map<String, Object> getPayload() {
        return payload;
    }

    public String getCallbackUrl() {
        return callbackUrl;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getProcessedAt() {
        return processedAt;
    }

    public void setProcessedAt(Instant processedAt) {
        this.processedAt = processedAt;
    }
}
