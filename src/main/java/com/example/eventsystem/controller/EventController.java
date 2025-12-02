package com.example.eventsystem.controller;
import com.example.eventsystem.dto.EventRequest;
import com.example.eventsystem.dto.EventResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.eventsystem.service.EventService;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;
    private volatile boolean accepting = true;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<?> createEvent(@RequestBody EventRequest request) {
        if (!accepting) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("System is shutting down. Not accepting new events.");
        }

        try {
            String eventId = eventService.submitEvent(request);
            EventResponse response =
                    new EventResponse(eventId, "Event accepted for processing.");
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Unexpected error: " + ex.getMessage());
        }
    }

    @PostMapping("/shutdown-accepting")
    public ResponseEntity<String> stopAccepting() {
        this.accepting = false;
        return ResponseEntity.ok("System will not accept new events.");
    }

}
