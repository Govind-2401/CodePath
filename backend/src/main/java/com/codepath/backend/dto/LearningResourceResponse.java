package com.codepath.backend.dto;

import com.codepath.backend.entity.ResourceType;
import java.time.LocalDateTime;

public class LearningResourceResponse {

    private Long id;
    private String title;
    private String url;
    private ResourceType resourceType;
    private Long problemId;
    private LocalDateTime createdAt;

    public LearningResourceResponse(
            Long id,
            String title,
            String url,
            ResourceType resourceType,
            Long problemId,
            LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.url = url;
        this.resourceType = resourceType;
        this.problemId = problemId;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public ResourceType getResourceType() {
        return resourceType;
    }

    public Long getProblemId() {
        return problemId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}