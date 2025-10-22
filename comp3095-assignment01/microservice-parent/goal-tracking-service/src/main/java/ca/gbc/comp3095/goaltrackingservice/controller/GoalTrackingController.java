package ca.gbc.comp3095.goaltrackingservice.controller;

import ca.gbc.comp3095.goaltrackingservice.dto.GoalTrackingResponse;
import ca.gbc.comp3095.goaltrackingservice.model.GoalTrackingModel;
import ca.gbc.comp3095.goaltrackingservice.repository.GoalTrackingRepository;
import ca.gbc.comp3095.goaltrackingservice.service.GoalTrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@RequiredArgsConstructor
public class GoalTrackingController {
    private final GoalTrackingService _gtService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<GoalTrackingResponse> getAllGoals() { return _gtService.getAllGoals(); }
}
