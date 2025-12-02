package com.example.eventsystem.service;

import com.example.eventsystem.dto.CallbackPayload;
import com.example.eventsystem.model.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class CallbackService
{
    private static final Logger log = LoggerFactory.getLogger(CallbackService.class);

    private final RestTemplate restTemplate = new RestTemplate();
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ISO_INSTANT.withZone(ZoneOffset.UTC);

    public void sendCallback(Event event) {
        if (event.getCallbackUrl() == null || event.getCallbackUrl().isEmpty()) {
            log.warn("No callback URL provided for event {}", event.getEventId());
            return;
        }

        CallbackPayload payload = new CallbackPayload(
                event.getEventId(),
                event.getStatus().name(),
                event.getEventType().name(),
                event.getErrorMessage(),
                event.getProcessedAt() != null ? formatter.format(event.getProcessedAt()) : null
        );

        try {
            HttpEntity<CallbackPayload> entity = new HttpEntity<>(payload);
            ResponseEntity<String> response =
                    restTemplate.exchange(event.getCallbackUrl(), HttpMethod.POST, entity, String.class);
            log.info("Callback sent for event {} with HTTP status {}",
                    event.getEventId(), response.getStatusCode());
        } catch (Exception ex) {
            log.error("Failed to send callback for event {}: {}", event.getEventId(), ex.getMessage());
        }
    }
}
