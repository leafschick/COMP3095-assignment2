package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.model.WellnessResourceModel;
import ca.gbc.comp3095.wellnessresourceservice.repository.WellnessResourceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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

}
