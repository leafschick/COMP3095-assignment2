package ca.gbc.comp3095.eventservice.dto;

import ca.gbc.comp3095.eventservice.model.Student;

import java.sql.Date;
import java.util.List;

public record EventResponse(
     Long id,
     String title,
     String description,
     Date date,
     String location,
     int capacity,
     List<Student> registeredStudents) { }
