package ca.gbc.comp3095.eventservice.dto;

import java.util.Date;
import java.util.List;

public record EventRequest(
        String title,
        String description,
        Date date,
        String location,
        int capacity,
        List<String> registeredStudents ) { }
