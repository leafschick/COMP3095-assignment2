package ca.gbc.comp3095.goaltrackingservice.repository;

import ca.gbc.comp3095.goaltrackingservice.model.GoalTrackingModel;
import ca.gbc.comp3095.goaltrackingservice.model.Status;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoalTrackingRepository extends MongoRepository<GoalTrackingModel, String> {

    // Find all goals by a specific category (e.g., "Fitness", "Wellness")
    List<GoalTrackingModel> findByCategoryIgnoreCase(String category);

    // Find all goals by their status (ACTIVE, INACTIVE, COMPLETED)
    List<GoalTrackingModel> findByStatus(Status status);
}
