package com.codepath.backend.service.impl;

import com.codepath.backend.dto.DashboardStatsResponse;
import com.codepath.backend.entity.ProgressStatus;
import com.codepath.backend.entity.User;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.ProgressRepository;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.repository.UserRepository;
import com.codepath.backend.service.DashboardService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final ProgressRepository progressRepository;
    private final ProblemRepository problemRepository;
    private final UserRepository userRepository;

    public DashboardServiceImpl(
            ProgressRepository progressRepository,
            ProblemRepository problemRepository,
            UserRepository userRepository) {

        this.progressRepository = progressRepository;
        this.problemRepository = problemRepository;
        this.userRepository = userRepository;
    }

    @Override
    public DashboardStatsResponse getDashboardStats(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Long userId = user.getId();

        long totalProblems = problemRepository.count();

        long solved = progressRepository.countByUserIdAndStatus(
                userId, ProgressStatus.SOLVED);

        long attempted = progressRepository.countByUserIdAndStatus(
                userId, ProgressStatus.ATTEMPTED);

        long needRevision = progressRepository.countByUserIdAndStatus(
                userId, ProgressStatus.NEED_REVISION);

        long notAttempted = totalProblems - solved - attempted - needRevision;

        return new DashboardStatsResponse(
                totalProblems,
                solved,
                attempted,
                needRevision,
                notAttempted
        );
    }
}