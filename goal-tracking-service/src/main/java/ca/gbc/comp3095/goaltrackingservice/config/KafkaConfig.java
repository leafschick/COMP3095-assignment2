package ca.gbc.comp3095.goaltrackingservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    public static final String GOAL_COMPLETED_TOPIC = "goal-completed-events";

    @Bean
    public NewTopic goalCompletedTopic() {
        // 1 partition, replication factor 1 is enough for assignment
        return new NewTopic(GOAL_COMPLETED_TOPIC, 1, (short) 1);
    }
}
