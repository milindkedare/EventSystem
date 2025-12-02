package com.example.eventsystem.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class CallbackReceiverController {

    private static final Logger log = LoggerFactory.getLogger(CallbackReceiverController.class);

    @PostMapping("/callback")
    public ResponseEntity<String> receiveCallback(@RequestBody Map<String, Object> body) {
        log.info(" Callback received from processor --> {}", body);
        return ResponseEntity.ok("Callback received successfully");
    }
}
