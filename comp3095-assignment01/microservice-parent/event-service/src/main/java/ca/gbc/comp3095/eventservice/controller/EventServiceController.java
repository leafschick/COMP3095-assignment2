package ca.gbc.comp3095.eventservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventServiceController {
    // Test if it works
    @GetMapping
    public ResponseEntity<String> getResponse() {
        return ResponseEntity.ok("OK");
    }

}
