package ca.gbc.comp3095.goaltrackingservice.service;

import ca.gbc.comp3095.goaltrackingservice.dto.GoalTrackingResponse;
import java.util.List;

public interface GoalTrackingService {
    List<GoalTrackingResponse> getAllGoals();
}
