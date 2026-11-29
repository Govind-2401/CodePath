package com.codepath.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PseudocodeRequest {

    @NotBlank(message = "Pseudocode content is required")
    private String content;

    @NotNull(message = "Problem ID is required")
    private Long problemId;

    public PseudocodeRequest() {
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getProblemId() {
        return problemId;
    }

    public void setProblemId(Long problemId) {
        this.problemId = problemId;
    }
}