package ca.gbc.comp3095.eventservice.messaging;

import ca.gbc.comp3095.events.GoalCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class GoalCompletedListener {

    @KafkaListener(
            topics = "goal-completed-events",
            groupId = "event-service-group"
    )
    public void handleGoalCompleted(GoalCompletedEvent event) {
        System.out.println("event-service received GoalCompletedEvent: " + event);

        // TODO: recommend events based on event.getCategory(), event.getStudentId(), etc.
        // e.g. query DB by category and save recommendations
    }
}
