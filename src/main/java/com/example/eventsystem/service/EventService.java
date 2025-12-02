package com.example.eventsystem.service;
import com.example.eventsystem.dto.EventRequest;
import com.example.eventsystem.model.Event;
import com.example.eventsystem.model.EventType;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.example.eventsystem.queue.EventQueueManager;

import java.util.Map;
import java.util.UUID;

@Service
public class EventService
{
    private final EventQueueManager queueManager;

    public EventService(EventQueueManager queueManager) {
        this.queueManager = queueManager;
    }

    public String submitEvent(EventRequest request) {
        validateRequest(request);

        EventType type = EventType.valueOf(request.getEventType().toUpperCase());
        String eventId = "e-" + UUID.randomUUID();

        Event event = new Event(
                eventId,
                type,
                request.getPayload(),
                request.getCallbackUrl()
        );

        queueManager.submit(event);
        return eventId;
    }

    private void validateRequest(EventRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required");
        }
        if (!StringUtils.hasText(request.getEventType())) {
            throw new IllegalArgumentException("eventType is required");
        }
        try {
            EventType.valueOf(request.getEventType().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid eventType. Allowed: EMAIL, SMS, PUSH");
        }

        Map<String, Object> payload = request.getPayload();
        if (payload == null || payload.isEmpty()) {
            throw new IllegalArgumentException("payload is required");
        }

        if (!StringUtils.hasText(request.getCallbackUrl())) {
            throw new IllegalArgumentException("callbackUrl is required");
        }

        // Basic payload validation by type (optional but good for assignment)
        String type = request.getEventType().toUpperCase();
        if ("EMAIL".equals(type)) {
            if (!payload.containsKey("recipient") || !payload.containsKey("message")) {
                throw new IllegalArgumentException("EMAIL payload must contain recipient and message");
            }
        } else if ("SMS".equals(type)) {
            if (!payload.containsKey("phoneNumber") || !payload.containsKey("message")) {
                throw new IllegalArgumentException("SMS payload must contain phoneNumber and message");
            }
        } else if ("PUSH".equals(type)) {
            if (!payload.containsKey("deviceId") || !payload.containsKey("message")) {
                throw new IllegalArgumentException("PUSH payload must contain deviceId and message");
            }
        }
    }
}
