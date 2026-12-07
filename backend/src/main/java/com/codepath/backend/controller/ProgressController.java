package com.codepath.backend.controller;

import com.codepath.backend.dto.ProgressRequest;
import com.codepath.backend.dto.ProgressResponse;
import com.codepath.backend.entity.ProgressStatus;
import com.codepath.backend.service.ProgressService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {

    private final ProgressService progressService;

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    @PostMapping
    public ResponseEntity<ProgressResponse> saveProgress(
            @Valid @RequestBody ProgressRequest request,
            Authentication authentication) {

        ProgressResponse response = progressService.saveProgress(
                authentication.getName(), request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProgressResponse>> getMyProgress(
            Authentication authentication) {

        return ResponseEntity.ok(
                progressService.getMyProgress(authentication.getName()));
    }

    @GetMapping("/problem/{problemId}")
    public ResponseEntity<ProgressResponse> getProgressForProblem(
            @PathVariable Long problemId,
            Authentication authentication) {

        return ResponseEntity.ok(
                progressService.getMyProgressForProblem(
                        authentication.getName(), problemId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ProgressResponse>> getProgressByStatus(
            @PathVariable ProgressStatus status,
            Authentication authentication) {

        return ResponseEntity.ok(
                progressService.getMyProgressByStatus(
                        authentication.getName(), status));
    }

    @DeleteMapping("/problem/{problemId}")
    public ResponseEntity<Void> deleteProgress(
            @PathVariable Long problemId,
            Authentication authentication) {

        progressService.deleteMyProgress(
                authentication.getName(), problemId);

        return ResponseEntity.noContent().build();
    }
}