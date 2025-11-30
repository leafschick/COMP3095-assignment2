package ca.gbc.comp3095.eventservice.service;

import ca.gbc.comp3095.eventservice.dto.EventRequest;
import ca.gbc.comp3095.eventservice.dto.EventResponse;
import ca.gbc.comp3095.eventservice.model.Student;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface EventService {
    EventResponse createEvent(EventRequest eventRequest);

    List<EventResponse> findAllEvents();

    EventResponse findEventById(Long id);

    EventResponse updateEvent(Long id, EventRequest eventRequest);

    ResponseEntity<Void> deleteEvent(Long id);

    EventResponse registerStudent(Long eventId, Long studentId);

    List<Student> getStudentsForEvent(Long eventId);
}

