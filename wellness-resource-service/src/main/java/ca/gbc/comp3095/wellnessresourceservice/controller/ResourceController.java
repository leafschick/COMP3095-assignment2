package ca.gbc.comp3095.wellnessresourceservice.controller;

import ca.gbc.comp3095.wellnessresourceservice.dto.*;
import ca.gbc.comp3095.wellnessresourceservice.model.*;
import ca.gbc.comp3095.wellnessresourceservice.service.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wellness")
public class ResourceController {

    private final ResourceService svc;

    public ResourceController(ResourceService svc) {
        this.svc = svc;
    }

    @PostMapping
    public ResponseEntity<WellnessResourceResponse> create(@Valid @RequestBody ResourceRequest req) {
        return new ResponseEntity<>(svc.create(req), HttpStatus.CREATED);
    }

    @GetMapping
    public List<WellnessResourceResponse> list() {
        return svc.listAll();
    }

    @GetMapping("/{id}")
    public WellnessResourceResponse get(@PathVariable Long id) {
        return svc.get(id);
    }

    @PutMapping("/{id}")
    public WellnessResourceResponse update(@PathVariable Long id, @Valid @RequestBody ResourceRequest req) {
        return svc.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        svc.delete(id);
    }

    @GetMapping("/category/{category}")
    public List<WellnessResourceResponse> byCategory(@PathVariable String category) {
        return svc.byCategory(category);
    }

    @GetMapping("/search")
    public List<WellnessResourceResponse> search(@RequestParam String q) {
        return svc.search(q);
    }
}