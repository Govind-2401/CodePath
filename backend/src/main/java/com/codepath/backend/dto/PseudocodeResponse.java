package com.codepath.backend.dto;

import java.time.LocalDateTime;

public class PseudocodeResponse {

    private Long id;
    private String content;
    private Long problemId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PseudocodeResponse(
            Long id,
            String content,
            Long problemId,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.content = content;
        this.problemId = problemId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public Long getProblemId() {
        return problemId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}