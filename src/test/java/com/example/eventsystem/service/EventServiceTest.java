package com.example.eventsystem.service;
import com.example.eventsystem.dto.EventRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.example.eventsystem.queue.EventQueueManager;

import java.util.HashMap;
import java.util.Map;

public class EventServiceTest
{
    @Test
    void testValidEmailEventSubmission() {
        EventQueueManager queueManager = new EventQueueManager();
        EventService eventService = new EventService(queueManager);

        EventRequest req = new EventRequest();
        req.setEventType("EMAIL");
        Map<String, Object> payload = new HashMap<>();
        payload.put("recipient", "user@example.com");
        payload.put("message", "Welcome");
        req.setPayload(payload);
        req.setCallbackUrl("http://localhost:9999/callback");

        String eventId = eventService.submitEvent(req);

        Assertions.assertNotNull(eventId);
        Assertions.assertFalse(queueManager.getEmailQueue().isEmpty());
        Assertions.assertTrue(queueManager.getSmsQueue().isEmpty());
        Assertions.assertTrue(queueManager.getPushQueue().isEmpty());
    }

    @Test
    void testInvalidEventType() {
        EventQueueManager queueManager = new EventQueueManager();
        EventService eventService = new EventService(queueManager);

        EventRequest req = new EventRequest();
        req.setEventType("INVALID_TYPE");

        IllegalArgumentException ex = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> eventService.submitEvent(req));

        Assertions.assertTrue(ex.getMessage().contains("Invalid eventType"));
    }

    @Test
    void testMissingPayload() {
        EventQueueManager queueManager = new EventQueueManager();
        EventService eventService = new EventService(queueManager);

        EventRequest req = new EventRequest();
        req.setEventType("EMAIL");
        req.setCallbackUrl("http://localhost:9999/callback");

        IllegalArgumentException ex = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> eventService.submitEvent(req));

        Assertions.assertTrue(ex.getMessage().contains("payload is required"));
    }
}
