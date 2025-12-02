package ca.gbc.comp3095.goaltrackingservice.dto;

import ca.gbc.comp3095.goaltrackingservice.model.Status;

import java.util.Date;

public record GoalTrackingResponse(
        String id,
        String title,
        String description,
        Date targetDate,
        Status status) { }
