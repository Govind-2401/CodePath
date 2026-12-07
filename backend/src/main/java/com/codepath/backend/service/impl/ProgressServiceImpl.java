package com.codepath.backend.service.impl;

import com.codepath.backend.dto.ProgressRequest;
import com.codepath.backend.dto.ProgressResponse;
import com.codepath.backend.entity.Progress;
import com.codepath.backend.entity.ProgressStatus;
import com.codepath.backend.entity.Problem;
import com.codepath.backend.entity.User;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.ProgressRepository;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.repository.UserRepository;
import com.codepath.backend.service.ProgressService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProgressServiceImpl implements ProgressService {

    private final ProgressRepository progressRepository;
    private final UserRepository userRepository;
    private final ProblemRepository problemRepository;

    public ProgressServiceImpl(
            ProgressRepository progressRepository,
            UserRepository userRepository,
            ProblemRepository problemRepository) {
        this.progressRepository = progressRepository;
        this.userRepository = userRepository;
        this.problemRepository = problemRepository;
    }

    @Override
    public ProgressResponse saveProgress(String email, ProgressRequest request) {

        User user = getUserByEmail(email);

        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Problem not found"));

        Progress progress = progressRepository
                .findByUserIdAndProblemId(user.getId(), problem.getId())
                .orElse(new Progress());

        progress.setUser(user);
        progress.setProblem(problem);
        progress.setStatus(request.getStatus());

        Progress savedProgress = progressRepository.save(progress);

        return mapToResponse(savedProgress);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgressResponse> getMyProgress(String email) {

        User user = getUserByEmail(email);

        return progressRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProgressResponse getMyProgressForProblem(
            String email, Long problemId) {

        User user = getUserByEmail(email);

        Progress progress = progressRepository
                .findByUserIdAndProblemId(user.getId(), problemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Progress not found"));

        return mapToResponse(progress);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProgressResponse> getMyProgressByStatus(
            String email, ProgressStatus status) {

        User user = getUserByEmail(email);

        return progressRepository.findByUserIdAndStatus(user.getId(), status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void deleteMyProgress(String email, Long problemId) {

        User user = getUserByEmail(email);

        Progress progress = progressRepository
                .findByUserIdAndProblemId(user.getId(), problemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Progress not found"));

        progressRepository.delete(progress);
    }

    private User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }

    private ProgressResponse mapToResponse(Progress progress) {

        return new ProgressResponse(
                progress.getId(),
                progress.getProblem().getId(),
                progress.getProblem().getTitle(),
                progress.getStatus(),
                progress.getCreatedAt(),
                progress.getUpdatedAt()
        );
    }
}