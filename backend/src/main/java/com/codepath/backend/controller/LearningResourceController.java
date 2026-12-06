package com.codepath.backend.controller;

import com.codepath.backend.dto.LearningResourceRequest;
import com.codepath.backend.dto.LearningResourceResponse;
import com.codepath.backend.service.LearningResourceService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class LearningResourceController {

    private final LearningResourceService resourceService;

    public LearningResourceController(LearningResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LearningResourceResponse createResource(
            @Valid @RequestBody LearningResourceRequest request) {

        return resourceService.createResource(request);
    }

    @GetMapping
    public List<LearningResourceResponse> getAllResources() {
        return resourceService.getAllResources();
    }

    @GetMapping("/{id}")
    public LearningResourceResponse getResourceById(@PathVariable Long id) {
        return resourceService.getResourceById(id);
    }

    @GetMapping("/problem/{problemId}")
    public List<LearningResourceResponse> getResourcesByProblem(
            @PathVariable Long problemId) {

        return resourceService.getResourcesByProblem(problemId);
    }

    @PutMapping("/{id}")
    public LearningResourceResponse updateResource(
            @PathVariable Long id,
            @Valid @RequestBody LearningResourceRequest request) {

        return resourceService.updateResource(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteResource(@PathVariable Long id) {
        resourceService.deleteResource(id);
    }
}