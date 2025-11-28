package ca.gbc.comp3095.goaltrackingservice.messaging;

import ca.gbc.comp3095.events.GoalCompletedEvent;
import ca.gbc.comp3095.goaltrackingservice.config.KafkaConfig;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class GoalCompletedPublisher {

    private final KafkaTemplate<String, GoalCompletedEvent> kafkaTemplate;

    public GoalCompletedPublisher(KafkaTemplate<String, GoalCompletedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(GoalCompletedEvent event) {
        kafkaTemplate.send(KafkaConfig.GOAL_COMPLETED_TOPIC, event.getGoalId(), event);
    }
}
