package ca.gbc.comp3095.eventservice.controller;

import ca.gbc.comp3095.eventservice.dto.EventRequest;
import ca.gbc.comp3095.eventservice.dto.EventResponse;
import ca.gbc.comp3095.eventservice.model.Student;
import ca.gbc.comp3095.eventservice.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventServiceController {

    private final EventService eventService;

    public EventServiceController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<EventResponse> findAllEvents() {
        return eventService.findAllEvents();
    }

    @GetMapping("/{id}")
    public EventResponse findEventById(@PathVariable Long id) {
        return eventService.findEventById(id);
    }

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(@RequestBody EventRequest req) {
        return new ResponseEntity<>(eventService.createEvent(req), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventResponse> updateEvent(@PathVariable Long id, @RequestBody EventRequest req) {
        return new ResponseEntity<>(eventService.updateEvent(id, req), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        return eventService.deleteEvent(id);
    }


    @PostMapping("/{eventId}/register")
    public ResponseEntity<EventResponse> registerStudentForEvent(
            @PathVariable Long eventId,
            @RequestParam Long studentId
    ) {
        EventResponse updated = eventService.registerStudent(eventId, studentId);
        return ResponseEntity.ok(updated);
    }


    @GetMapping("/{eventId}/students")
    public ResponseEntity<List<Student>> getStudentsForEvent(@PathVariable Long eventId) {
        List<Student> students = eventService.getStudentsForEvent(eventId);
        return ResponseEntity.ok(students);
    }
}
