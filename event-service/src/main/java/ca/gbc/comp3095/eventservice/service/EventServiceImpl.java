package ca.gbc.comp3095.eventservice.service;

import ca.gbc.comp3095.eventservice.dto.EventRequest;
import ca.gbc.comp3095.eventservice.dto.EventResponse;
import ca.gbc.comp3095.eventservice.model.EventModel;
import ca.gbc.comp3095.eventservice.model.Student;
import ca.gbc.comp3095.eventservice.repository.EventRepository;
import ca.gbc.comp3095.eventservice.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository _eventRepository;
    private final StudentRepository studentRepository;

    private static EventResponse toDto(EventModel e) {
        return new EventResponse(
                e.getId(),
                e.getTitle(),
                e.getDescription(),
                e.getDate(),
                e.getLocation(),
                e.getCapacity(),
                e.getStudents()
        );
    }

    @Override
    public EventResponse createEvent(EventRequest eventRequest) {
        var event = EventModel.builder()
                .title(eventRequest.getTitle())
                .description(eventRequest.getDescription())
                .date(eventRequest.getDate())
                .location(eventRequest.getLocation())
                .capacity(eventRequest.getCapacity())
                .students(eventRequest.getRegisteredStudents())
                .build();

        return toDto(_eventRepository.save(event));
    }

    @Override
    public List<EventResponse> findAllEvents() {
        return _eventRepository.findAll().stream().map(EventServiceImpl::toDto).toList();
    }

    @Override
    public EventResponse findEventById(Long id) {
        var r = _eventRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Resource not found"));

        return toDto(r);
    }

    @Override
    public EventResponse updateEvent(Long id, EventRequest eventRequest) {
        var existingEvent = _eventRepository.findById(id);
        if (existingEvent.isEmpty()) {
            throw new EntityNotFoundException("Event not found with id " + eventRequest.getId());
        }

        EventModel existingEventModel = existingEvent.get();
        existingEventModel.setTitle(eventRequest.getTitle());
        existingEventModel.setDescription(eventRequest.getDescription());
        existingEventModel.setDate(eventRequest.getDate());
        existingEventModel.setLocation(eventRequest.getLocation());
        existingEventModel.setCapacity(eventRequest.getCapacity());
        existingEventModel.setStudents(eventRequest.getRegisteredStudents());

        return toDto(_eventRepository.save(existingEventModel));
    }

    @Override
    public ResponseEntity<Void> deleteEvent(Long id) {
        var existingEvent = _eventRepository.findById(id);
        if (existingEvent.isEmpty()) {
            throw new EntityNotFoundException("Event not found with id " + id);
        }

        _eventRepository.delete(existingEvent.get());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @Override
    public EventResponse registerStudent(Long eventId, Long studentId) {
        EventModel event = _eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Event not found with id " + eventId));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id " + studentId));

        if (event.getStudents() == null) {
            event.setStudents(new ArrayList<>());
        }
        if (!event.getStudents().contains(student)) {
            event.getStudents().add(student);
        }

        EventModel saved = _eventRepository.save(event);
        return toDto(saved);
    }


    @Override
    public List<Student> getStudentsForEvent(Long eventId) {
        EventModel event = _eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Event not found with id " + eventId));

        if (event.getStudents() == null) {
            return List.of();
        }
        return event.getStudents();
    }
}
