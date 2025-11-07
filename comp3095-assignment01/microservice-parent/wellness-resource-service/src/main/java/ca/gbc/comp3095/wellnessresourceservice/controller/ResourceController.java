ca.gbc.comp3095.assignment.controller;

import ca.gbc.comp3095.assignment.dto.ResourceRequest;
import ca.gbc.comp3095.assignment.dto.ResourceResponse;
import ca.gbc.comp3095.assignment.service.ResourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceService svc;

    @PostMapping
    public ResponseEntity<ResourceResponse> create(@Valid @RequestBody ResourceRequest req) {
        return new ResponseEntity<>(svc.create(req), HttpStatus.CREATED);
    }

    @GetMapping
    public List<ResourceResponse> list() {
        return svc.listAll();
    }

    @GetMapping("/{id}")
    public ResourceResponse get(@PathVariable Long id) {
        return svc.get(id);
    }

    @PutMapping("/{id}")
    public ResourceResponse update(@PathVariable Long id, @Valid @RequestBody ResourceRequest req) {
        return svc.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        svc.delete(id);
    }

    @GetMapping("/category/{category}")
    public List<ResourceResponse> byCategory(@PathVariable String category) {
        return svc.byCategory(category);
    }

    @GetMapping("/search")
    public List<ResourceResponse> search(@RequestParam String q) {
        return svc.search(q);
    }
}