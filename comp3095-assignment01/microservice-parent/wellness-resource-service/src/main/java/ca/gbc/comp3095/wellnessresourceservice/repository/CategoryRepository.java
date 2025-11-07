package ca.gbc.comp3095.assignment.service;

import ca.gbc.comp3095.assignment.dto.*;

import java.util.List;

public interface ResourceService {
    ResourceResponse create(ResourceRequest req);
    List<ResourceResponse> listAll();
    ResourceResponse get(Long id);
    ResourceResponse update(Long id, ResourceRequest req);
    void delete(Long id);
    List<ResourceResponse> byCategory(String categoryName);
    List<ResourceResponse> search(String q);
}


