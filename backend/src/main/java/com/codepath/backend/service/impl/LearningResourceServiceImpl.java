package com.codepath.backend.service.impl;

import com.codepath.backend.dto.LearningResourceRequest;
import com.codepath.backend.dto.LearningResourceResponse;
import com.codepath.backend.entity.LearningResource;
import com.codepath.backend.entity.Problem;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.LearningResourceRepository;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.service.LearningResourceService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LearningResourceServiceImpl implements LearningResourceService {

    private final LearningResourceRepository resourceRepository;
    private final ProblemRepository problemRepository;

    public LearningResourceServiceImpl(
            LearningResourceRepository resourceRepository,
            ProblemRepository problemRepository) {
        this.resourceRepository = resourceRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    public LearningResourceResponse createResource(LearningResourceRequest request) {

        Problem problem = getProblem(request.getProblemId());

        LearningResource resource = new LearningResource();
        resource.setTitle(request.getTitle());
        resource.setUrl(request.getUrl());
        resource.setResourceType(request.getResourceType());
        resource.setProblem(problem);

        LearningResource savedResource = resourceRepository.save(resource);

        return mapToResponse(savedResource);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LearningResourceResponse> getAllResources() {

        return resourceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public LearningResourceResponse getResourceById(Long id) {

        LearningResource resource = getResource(id);

        return mapToResponse(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LearningResourceResponse> getResourcesByProblem(Long problemId) {

        getProblem(problemId);

        return resourceRepository.findByProblemId(problemId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public LearningResourceResponse updateResource(
            Long id,
            LearningResourceRequest request) {

        LearningResource resource = getResource(id);
        Problem problem = getProblem(request.getProblemId());

        resource.setTitle(request.getTitle());
        resource.setUrl(request.getUrl());
        resource.setResourceType(request.getResourceType());
        resource.setProblem(problem);

        LearningResource updatedResource = resourceRepository.save(resource);

        return mapToResponse(updatedResource);
    }

    @Override
    public void deleteResource(Long id) {

        LearningResource resource = getResource(id);

        resourceRepository.delete(resource);
    }

    private LearningResource getResource(Long id) {

        return resourceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Learning resource not found with id: " + id
                ));
    }

    private Problem getProblem(Long problemId) {

        return problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Problem not found with id: " + problemId
                ));
    }

    private LearningResourceResponse mapToResponse(LearningResource resource) {

        return new LearningResourceResponse(
                resource.getId(),
                resource.getTitle(),
                resource.getUrl(),
                resource.getResourceType(),
                resource.getProblem().getId(),
                resource.getCreatedAt()
        );
    }
}