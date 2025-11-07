package ca.gbc.comp3095.goaltrackingservice.service;

import ca.gbc.comp3095.goaltrackingservice.model.GoalTrackingModel;
import ca.gbc.comp3095.goaltrackingservice.model.Status;
import ca.gbc.comp3095.goaltrackingservice.repository.GoalTrackingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GoalTrackingService {

    private final GoalTrackingRepository repository;

    public GoalTrackingService(GoalTrackingRepository repository) {
        this.repository = repository;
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

    // Mark a goal as completed
    public Optional<GoalTrackingModel> markGoalCompleted(String id) {
        Optional<GoalTrackingModel> optionalGoal = repository.findById(id);
        if (optionalGoal.isPresent()) {
            GoalTrackingModel goal = optionalGoal.get();
            goal.setStatus(Status.COMPLETED);
            repository.save(goal);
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
