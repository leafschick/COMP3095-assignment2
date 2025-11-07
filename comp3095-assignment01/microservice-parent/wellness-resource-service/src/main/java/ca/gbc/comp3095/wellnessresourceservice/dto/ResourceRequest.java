package ca.gbc.comp3095.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Data
public class ResourceRequest {
    @NotBlank private String title;
    @NotBlank private String description;
    @NotBlank private String category; // e.g., "counseling"
    @NotBlank @URL private String url;
}

