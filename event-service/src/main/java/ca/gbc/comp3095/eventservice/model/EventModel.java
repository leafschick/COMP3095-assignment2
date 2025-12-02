package ca.gbc.comp3095.eventservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name="events")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventModel {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @JsonProperty("eventId")
    private Long id;

    private String title;
    private String description;
    private Date date;
    private String location;
    private int capacity;

    @ManyToMany
    @JoinTable(
            name = "event_student",
            joinColumns = @JoinColumn(name = "event_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private List<Student> students;
}
