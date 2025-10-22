package ca.gbc.comp3095.goaltrackingservice.service;

import ca.gbc.comp3095.goaltrackingservice.dto.GoalTrackingResponse;
import ca.gbc.comp3095.goaltrackingservice.model.GoalTrackingModel;
import ca.gbc.comp3095.goaltrackingservice.repository.GoalTrackingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class GoalTrackingServiceImpl implements GoalTrackingService {
    private final GoalTrackingRepository _repository;
    private final MongoTemplate _mongoTemplate;

    public List<GoalTrackingResponse> getAllGoals() {
        log.debug("Retrieving all goals getAllGoals()");

        List<GoalTrackingModel> goals = _repository.findAll();

        return goals.stream()
                .map(this::mapToGoalTrackingResponse)
                .toList();
    }

    private GoalTrackingResponse mapToGoalTrackingResponse(GoalTrackingModel model) {
        return new  GoalTrackingResponse(model.getId(), model.getTitle(),
                model.getDescription(), model.getTargetDate(), model.getStatus());
    }
}
