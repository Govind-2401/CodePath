package com.codepath.backend.dto;

import java.time.LocalDateTime;

public class HintResponse {

    private Long id;
    private String content;
    private Integer hintOrder;
    private Long problemId;
    private LocalDateTime createdAt;

    public HintResponse(
            Long id,
            String content,
            Integer hintOrder,
            Long problemId,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.content = content;
        this.hintOrder = hintOrder;
        this.problemId = problemId;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public Integer getHintOrder() {
        return hintOrder;
    }

    public Long getProblemId() {
        return problemId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}