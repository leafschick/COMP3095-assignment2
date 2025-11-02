package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;

public interface WellnessResourceService {

    void createResource(WellnessResourceRequest resource);
}
