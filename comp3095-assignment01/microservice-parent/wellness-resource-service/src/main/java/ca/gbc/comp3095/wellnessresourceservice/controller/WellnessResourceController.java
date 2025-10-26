package ca.gbc.comp3095.wellnessresourceservice.controller;

import ca.gbc.comp3095.wellnessresourceservice.dto.WellnessResourceRequest;
import ca.gbc.comp3095.wellnessresourceservice.model.WellnessResourceModel;
import ca.gbc.comp3095.wellnessresourceservice.service.WellnessResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static javax.security.auth.callback.ConfirmationCallback.OK;

@RestController
@RequestMapping("/api/wellness")
@RequiredArgsConstructor
public class WellnessResourceController {
    private final WellnessResourceService _wrService;

    // Test if it works
    @GetMapping
    public ResponseEntity<String> getResponse() {
        return ResponseEntity.ok("OK");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createWellnessResource(@RequestBody WellnessResourceRequest resource) {
        _wrService.createResource(resource);

        return "Resource created successfully";
    }

}
