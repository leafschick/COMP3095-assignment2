package ca.gbc.comp3095.wellnessresourceservice.model;

import ca.gbc.comp3095.wellnessresourceservice.dto.Category;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(
        name = "wellness_resource",
        indexes = {
                @Index(name = "ix_resources_title", columnList = "title"),
                @Index(name = "ix_resources_description", columnList = "description")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WellnessResourceModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("resourceId") // expose rubric field name in JSON
    private Long id;

    @NotBlank
    private String title;

    @NotBlank
    @Column(length = 2000)
    private String description;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(
            name = "category_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_resource_category")
    )
    private Category category;

    @NotBlank
    private String url;
}
