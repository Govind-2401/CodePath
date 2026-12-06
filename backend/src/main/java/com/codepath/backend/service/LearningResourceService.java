package com.codepath.backend.service;

import com.codepath.backend.dto.LearningResourceRequest;
import com.codepath.backend.dto.LearningResourceResponse;

import java.util.List;

public interface LearningResourceService {

    LearningResourceResponse createResource(LearningResourceRequest request);

    List<LearningResourceResponse> getAllResources();

    LearningResourceResponse getResourceById(Long id);

    List<LearningResourceResponse> getResourcesByProblem(Long problemId);

    LearningResourceResponse updateResource(Long id, LearningResourceRequest request);

    void deleteResource(Long id);
}