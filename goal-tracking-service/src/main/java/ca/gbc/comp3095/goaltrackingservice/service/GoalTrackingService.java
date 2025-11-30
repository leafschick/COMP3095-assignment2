package ca.gbc.comp3095.goaltrackingservice.service;

import ca.gbc.comp3095.events.GoalCompletedEvent;
import ca.gbc.comp3095.goaltrackingservice.messaging.GoalCompletedPublisher;
import ca.gbc.comp3095.goaltrackingservice.model.GoalTrackingModel;
import ca.gbc.comp3095.goaltrackingservice.model.Status;
import ca.gbc.comp3095.goaltrackingservice.repository.GoalTrackingRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class GoalTrackingService {

    private final GoalTrackingRepository repository;
    private final GoalCompletedPublisher goalCompletedPublisher;

    public GoalTrackingService(GoalTrackingRepository repository,
                               GoalCompletedPublisher goalCompletedPublisher) {
        this.repository = repository;
        this.goalCompletedPublisher = goalCompletedPublisher;
    }

    // Create or update a goal
    public GoalTrackingModel saveGoal(GoalTrackingModel goal) {
        return repository.save(goal);
    }

    // Get all goals
    public List<GoalTrackingModel> getAllGoals() {
        return repository.findAll();
    }

    // Get goals by category
    public List<GoalTrackingModel> getGoalsByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    // Get goals by status
    public List<GoalTrackingModel> getGoalsByStatus(Status status) {
        return repository.findByStatus(status);
    }

    // Mark a goal as completed AND publish GoalCompletedEvent to Kafka
    public Optional<GoalTrackingModel> markGoalCompleted(String id) {
        Optional<GoalTrackingModel> optionalGoal = repository.findById(id);

        if (optionalGoal.isPresent()) {
            GoalTrackingModel goal = optionalGoal.get();

            // 1) Update status
            goal.setStatus(Status.COMPLETED);
            GoalTrackingModel saved = repository.save(goal);

            // 2) Build the event payload for Kafka
            GoalCompletedEvent event = GoalCompletedEvent.newBuilder()
                    .setGoalId(saved.getId())
                    // You don't have studentId in your model yet, so use a placeholder for now
                    .setStudentId("unknown-student")
                    .setTitle(saved.getTitle())
                    .setCategory(saved.getCategory())   // category is String in your repo methods
                    .setCompletedAt(Instant.now().toString())
                    .build();

            // 3) Publish to Kafka topic "goal-completed-events"
            goalCompletedPublisher.publish(event);
        }

        return optionalGoal;
    }

    // Delete a goal
    public boolean deleteGoal(String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
