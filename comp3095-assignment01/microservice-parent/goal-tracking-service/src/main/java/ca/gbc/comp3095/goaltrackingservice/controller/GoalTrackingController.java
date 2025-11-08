package ca.gbc.comp3095.goaltrackingservice.controller;

import ca.gbc.comp3095.goaltrackingservice.model.GoalTrackingModel;
import ca.gbc.comp3095.goaltrackingservice.model.Status;
import ca.gbc.comp3095.goaltrackingservice.service.GoalTrackingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/goals")
public class GoalTrackingController {

    private final GoalTrackingService goalService;

    public GoalTrackingController(GoalTrackingService goalService) {
        this.goalService = goalService;
    }

    // Create or Update Goal
    @PostMapping
    public ResponseEntity<GoalTrackingModel> createGoal(@RequestBody GoalTrackingModel goal) {
        return ResponseEntity.ok(goalService.saveGoal(goal));
    }

    //  Get All Goals
    @GetMapping
    public ResponseEntity<List<GoalTrackingModel>> getAllGoals() {
        return ResponseEntity.ok(goalService.getAllGoals());
    }

    //  Get Goals by Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<GoalTrackingModel>> getGoalsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(goalService.getGoalsByCategory(category));
    }

    // Get Goals by Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<GoalTrackingModel>> getGoalsByStatus(@PathVariable Status status) {
        return ResponseEntity.ok(goalService.getGoalsByStatus(status));
    }

    // Mark Goal as Completed
    @PatchMapping("/{id}/complete")
    public ResponseEntity<GoalTrackingModel> markGoalCompleted(@PathVariable String id) {
        Optional<GoalTrackingModel> updated = goalService.markGoalCompleted(id);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete Goal
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable String id) {
        boolean deleted = goalService.deleteGoal(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
