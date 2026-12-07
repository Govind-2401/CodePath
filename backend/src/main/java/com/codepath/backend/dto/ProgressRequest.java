package com.codepath.backend.dto;

import com.codepath.backend.entity.ProgressStatus;
import jakarta.validation.constraints.NotNull;

public class ProgressRequest {

    @NotNull(message = "Problem ID is required")
    private Long problemId;

    @NotNull(message = "Progress status is required")
    private ProgressStatus status;

    public Long getProblemId() {
        return problemId;
    }

    public void setProblemId(Long problemId) {
        this.problemId = problemId;
    }

    public ProgressStatus getStatus() {
        return status;
    }

    public void setStatus(ProgressStatus status) {
        this.status = status;
    }
}