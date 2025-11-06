package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceResponse;

import java.util.List;

public interface WellnessResourceService {

    void createResource(WellnessResourceRequest resource);

    List<WellnessResourceResponse> getResources();

    WellnessResourceResponse getResourceById(Long id);

    WellnessResourceResponse updateResource(WellnessResourceRequest resource, Long id);
}
