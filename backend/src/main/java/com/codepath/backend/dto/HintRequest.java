package com.codepath.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class HintRequest {

    @NotBlank(message = "Hint content is required")
    private String content;

    @NotNull(message = "Hint order is required")
    @Positive(message = "Hint order must be greater than zero")
    private Integer hintOrder;

    @NotNull(message = "Problem ID is required")
    private Long problemId;

    public HintRequest() {
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getHintOrder() {
        return hintOrder;
    }

    public void setHintOrder(Integer hintOrder) {
        this.hintOrder = hintOrder;
    }

    public Long getProblemId() {
        return problemId;
    }

    public void setProblemId(Long problemId) {
        this.problemId = problemId;
    }
}