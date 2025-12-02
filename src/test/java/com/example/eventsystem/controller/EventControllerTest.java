package com.example.eventsystem.controller;

import com.example.eventsystem.dto.EventRequest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;
import com.example.eventsystem.service.EventService;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EventControllerTest
{
    @Test
    void testCreateEventValid() {
        EventService eventService = Mockito.mock(EventService.class);
        Mockito.when(eventService.submitEvent(Mockito.any())).thenReturn("e123");

        EventController controller = new EventController(eventService);

        EventRequest req = new EventRequest();
        req.setEventType("SMS");
        Map<String, Object> payload = new HashMap<>();
        payload.put("phoneNumber", "+911234567890");
        payload.put("message", "Your OTP is 123456");
        req.setPayload(payload);
        req.setCallbackUrl("http://localhost:9999/callback");

        ResponseEntity<?> response = controller.createEvent(req);
        assertEquals(202, response.getStatusCode().value());
    }

    @Test
    void testCreateEventInvalidType() {
        EventService eventService = Mockito.mock(EventService.class);
        Mockito.when(eventService.submitEvent(Mockito.any()))
                .thenThrow(new IllegalArgumentException("Invalid eventType."));

        EventController controller = new EventController(eventService);

        EventRequest req = new EventRequest();
        req.setEventType("WRONG");

        ResponseEntity<?> response = controller.createEvent(req);
        assertEquals(400, response.getStatusCode().value());
    }
}
