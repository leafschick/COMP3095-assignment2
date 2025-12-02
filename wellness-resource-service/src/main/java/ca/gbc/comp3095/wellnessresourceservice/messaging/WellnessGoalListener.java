package ca.gbc.comp3095.wellnessresourceservice.messaging;

import ca.gbc.comp3095.events.GoalCompletedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class WellnessGoalListener {

    @KafkaListener(
            topics = "goal-completed-events",
            groupId = "wellness-service-group"
    )
    public void handleGoalCompleted(GoalCompletedEvent event) {
        System.out.println("wellness-service tracking popularity for category: " + event.getCategory());



    }
}
