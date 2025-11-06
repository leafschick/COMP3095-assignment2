package ca.gbc.comp3095.wellnessresourceservice.controller;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceResponse;
import ca.gbc.comp3095.wellnessresourceservice.service.WellnessResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wellness")
@RequiredArgsConstructor
public class WellnessResourceController {

    private final WellnessResourceService _wrService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<WellnessResourceResponse> getResources() {
        return _wrService.getResources();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public WellnessResourceResponse getResourceById(@PathVariable Long id) {
        return _wrService.getResourceById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createWellnessResource(@RequestBody WellnessResourceRequest resource) {
        _wrService.createResource(resource);

        return "Resource created successfully";
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public WellnessResourceResponse updateResource(@PathVariable Long id, @RequestBody WellnessResourceRequest resource) {
        return _wrService.updateResource(resource, id);
    }


}
