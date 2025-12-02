package com.example.eventsystem.dto;

public class CallbackPayload
{
    private String eventId;
    private String status;
    private String eventType;
    private String errorMessage;
    private String processedAt;

    public CallbackPayload() {}

    public CallbackPayload(String eventId, String status, String eventType,
                           String errorMessage, String processedAt) {
        this.eventId = eventId;
        this.status = status;
        this.eventType = eventType;
        this.errorMessage = errorMessage;
        this.processedAt = processedAt;
    }

    public String getEventId() {
        return eventId;
    }

    public String getStatus() {
        return status;
    }

    public String getEventType() {
        return eventType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getProcessedAt() {
        return processedAt;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public void setProcessedAt(String processedAt) {
        this.processedAt = processedAt;
    }
}
