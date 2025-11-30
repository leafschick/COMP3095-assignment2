package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.ResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceResponse;

import java.util.List;

public interface ResourceService {
    WellnessResourceResponse create(ResourceRequest req);

    List<WellnessResourceResponse> listAll();

    WellnessResourceResponse get(Long id);

    WellnessResourceResponse update(Long id, ResourceRequest req);

    void delete(Long id);

    List<WellnessResourceResponse> byCategory(String categoryName);

    List<WellnessResourceResponse> search(String q);
}
