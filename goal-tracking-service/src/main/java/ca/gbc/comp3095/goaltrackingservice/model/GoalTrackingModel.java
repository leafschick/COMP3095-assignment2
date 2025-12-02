package ca.gbc.comp3095.goaltrackingservice.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;

@Document(collection = "goals")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GoalTrackingModel {

    @Id
    private String id;

    private String title;
    private String description;
    private Date targetDate;
    private Status status;
    private String category; // added field for filtering by category
}
