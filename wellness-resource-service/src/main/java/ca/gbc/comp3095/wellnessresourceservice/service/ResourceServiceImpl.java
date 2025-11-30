package ca.gbc.comp3095.wellnessresourceservice.service;

import ca.gbc.comp3095.wellnessresourceservice.dto.*;
import ca.gbc.comp3095.wellnessresourceservice.model.*;
import ca.gbc.comp3095.wellnessresourceservice.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
@RequiredArgsConstructor
public class ResourceServiceImpl implements ResourceService {

    private final ResourceRepository resources;
    private final CategoryRepository categories;

    private static WellnessResourceResponse toDto(WellnessResourceModel r) {
        return new WellnessResourceResponse(
                r.getId(),
                r.getTitle(),
                r.getDescription(),
                r.getCategory().getName(),
                r.getUrl()
        );
    }

    private Category ensureCategory(String name) {
        String trimmed = name == null ? "" : name.trim();
        return categories.findByNameIgnoreCase(trimmed)
                .orElseGet(() -> categories.save(Category.builder().name(trimmed).build()));
    }

    @Override
    @CacheEvict(value = {"resources:list","resources:byCategory","resources:search"}, allEntries = true)
    public WellnessResourceResponse create(ResourceRequest req) {
        var cat = ensureCategory(req.getCategory());
        var entity = WellnessResourceModel.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .category(cat)
                .url(req.getUrl())
                .build();
        return toDto(resources.save(entity));
    }

    @Override
//    @Cacheable(value = "resources:list")
    public List<WellnessResourceResponse> listAll() {
        return resources.findAll().stream().map(ResourceServiceImpl::toDto).toList();
    }

    @Override
//    @Cacheable(value = "resources:item", key = "#id")
    public WellnessResourceResponse get(Long id) {
        var r = resources.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Resource not found"));
        return toDto(r);
    }

    @Override
//    @CachePut(value = "resources:item", key = "#id")
//    @CacheEvict(value = {"resources:list","resources:byCategory","resources:search"}, allEntries = true)
    public WellnessResourceResponse update(Long id, ResourceRequest req) {
        var r = resources.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Resource not found"));
        r.setTitle(req.getTitle());
        r.setDescription(req.getDescription());
        r.setCategory(new Category(req.getCategory()));
        r.setUrl(req.getUrl());
        return toDto(resources.save(r));
    }

    @Override
//    @CacheEvict(value = {"resources:list","resources:byCategory","resources:search","resources:item"}, allEntries = true)
    public void delete(Long id) {
        resources.deleteById(id);
    }

    @Override
//    @Cacheable(value = "resources:byCategory", key = "#categoryName.toLowerCase()")
    public List<WellnessResourceResponse> byCategory(String categoryName) {
        return resources.findByCategory_NameIgnoreCase(categoryName)
                .stream().map(ResourceServiceImpl::toDto).toList();
    }

    @Override
//    @Cacheable(value = "resources:search", key = "#q.toLowerCase()")
    public List<WellnessResourceResponse> search(String q) {
        return resources.search(q).stream().map(ResourceServiceImpl::toDto).toList();
    }
}
