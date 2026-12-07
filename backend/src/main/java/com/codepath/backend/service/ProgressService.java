package com.codepath.backend.service;

import com.codepath.backend.dto.ProgressRequest;
import com.codepath.backend.dto.ProgressResponse;
import com.codepath.backend.entity.ProgressStatus;

import java.util.List;

public interface ProgressService {

    ProgressResponse saveProgress(String email, ProgressRequest request);

    List<ProgressResponse> getMyProgress(String email);

    ProgressResponse getMyProgressForProblem(String email, Long problemId);

    List<ProgressResponse> getMyProgressByStatus(
            String email, ProgressStatus status);

    void deleteMyProgress(String email, Long problemId);
}