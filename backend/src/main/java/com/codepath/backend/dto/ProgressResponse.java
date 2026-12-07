package com.codepath.backend.dto;

import com.codepath.backend.entity.ProgressStatus;
import java.time.LocalDateTime;

public class ProgressResponse {

    private Long id;
    private Long problemId;
    private String problemTitle;
    private ProgressStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProgressResponse() {
    }

    public ProgressResponse(Long id, Long problemId, String problemTitle,
                            ProgressStatus status, LocalDateTime createdAt,
                            LocalDateTime updatedAt) {
        this.id = id;
        this.problemId = problemId;
        this.problemTitle = problemTitle;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getProblemId() {
        return problemId;
    }

    public String getProblemTitle() {
        return problemTitle;
    }

    public ProgressStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}