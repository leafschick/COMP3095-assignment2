package ca.gbc.comp3095.eventservice.dto;

import ca.gbc.comp3095.eventservice.model.Student;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.sql.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EventRequest {
    @NotBlank private Long id;
    @NotBlank private String title;
    @NotBlank private String description;
    @NotBlank private Date date;
    @NotBlank private String location;
    @NotBlank private int capacity;
    @NotBlank private List<Student> registeredStudents;
}
