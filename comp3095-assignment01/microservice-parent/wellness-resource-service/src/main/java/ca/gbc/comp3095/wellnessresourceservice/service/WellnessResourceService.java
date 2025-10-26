package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.model.WellnessResourceModel;
import org.springframework.web.bind.annotation.RequestBody;

public interface WellnessResourceService {

    void createResource(WellnessResourceRequest resource);
}
