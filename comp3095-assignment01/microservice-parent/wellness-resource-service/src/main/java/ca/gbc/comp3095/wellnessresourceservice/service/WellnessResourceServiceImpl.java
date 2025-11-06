package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceResponse;
import ca.gbc.comp3095.wellnessresourceservice.model.WellnessResourceModel;
import ca.gbc.comp3095.wellnessresourceservice.repository.WellnessResourceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class WellnessResourceServiceImpl implements WellnessResourceService {

    private final WellnessResourceRepository _wrRepository;

    @Override
    public void createResource(WellnessResourceRequest request) {
        WellnessResourceModel resource = WellnessResourceModel.builder()
                .title(request.title())
                .description(request.description())
                .category(request.category())
                .url(request.url())
                .build();

        _wrRepository.save(resource);
    }

    @Override
    public List<WellnessResourceResponse> getResources() {
        List<WellnessResourceModel> resources = _wrRepository.findAll();

        return resources
                .stream()
                .map(this::mapToResourceResponse)
                .toList();
    }

    @Override
    public WellnessResourceResponse getResourceById(Long id) {
        WellnessResourceModel resource = _wrRepository.findById(id).orElse(null);

        assert resource != null;

        return mapToResourceResponse(resource);
    }

    public WellnessResourceResponse updateResource(WellnessResourceRequest request, Long id) {
        WellnessResourceModel model = _wrRepository.findById(id).orElse(null);

        assert model != null;

        model.setTitle(request.title());
        model.setDescription(request.description());
        model.setCategory(request.category());
        model.setUrl(request.url());

        _wrRepository.save(model);

        return  mapToResourceResponse(model);
    }

    private WellnessResourceResponse mapToResourceResponse(WellnessResourceModel model) {
        return new WellnessResourceResponse(model.getId(),
                model.getTitle(),
                model.getDescription(),
                model.getCategory(),
                model.getUrl());
    }

}
