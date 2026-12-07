package com.codepath.backend.service.impl;

import com.codepath.backend.dto.DashboardStatsResponse;
import com.codepath.backend.dto.TopicDashboardStatsResponse;
import com.codepath.backend.entity.*;
import com.codepath.backend.exception.ResourceNotFoundException;
import com.codepath.backend.repository.ProgressRepository;
import com.codepath.backend.repository.ProblemRepository;
import com.codepath.backend.repository.TopicRepository;
import com.codepath.backend.repository.UserRepository;
import com.codepath.backend.service.DashboardService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final ProgressRepository progressRepository;
    private final ProblemRepository problemRepository;
    private final UserRepository userRepository;
    private final TopicRepository topicRepository;

    public DashboardServiceImpl(
            ProgressRepository progressRepository,
            ProblemRepository problemRepository,
            UserRepository userRepository,
            TopicRepository topicRepository) {

        this.progressRepository = progressRepository;
        this.problemRepository = problemRepository;
        this.userRepository = userRepository;
        this.topicRepository = topicRepository;
    }

    @Override
    public DashboardStatsResponse getDashboardStats(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Long userId = user.getId();

        long totalProblems = problemRepository.count();

        List<Progress> userProgress =
                progressRepository.findByUserId(userId);

        Map<Long, ProgressStatus> progressMap = new HashMap<>();

        for (Progress progress : userProgress) {
            progressMap.put(
                    progress.getProblem().getId(),
                    progress.getStatus()
            );
        }

        long solved = progressRepository.countByUserIdAndStatus(
                userId, ProgressStatus.SOLVED);

        long attempted = progressRepository.countByUserIdAndStatus(
                userId, ProgressStatus.ATTEMPTED);

        long needRevision = progressRepository.countByUserIdAndStatus(
                userId, ProgressStatus.NEED_REVISION);

        long notAttempted =
                totalProblems - solved - attempted - needRevision;

        List<Problem> problems = problemRepository.findAll();

        List<TopicDashboardStatsResponse> topicStats =
                new ArrayList<>();

        List<Topic> topics = topicRepository.findAll();

        for (Topic topic : topics) {

            long topicTotal = 0;
            long topicSolved = 0;
            long topicAttempted = 0;
            long topicNeedRevision = 0;

            for (Problem problem : problems) {

                boolean belongsToTopic = problem.getTopics()
                        .stream()
                        .anyMatch(t -> t.getId().equals(topic.getId()));

                if (!belongsToTopic) {
                    continue;
                }

                topicTotal++;

                ProgressStatus status =
                        progressMap.get(problem.getId());

                if (status == null) {
                    continue;
                }

                switch (status) {
                    case SOLVED -> topicSolved++;
                    case ATTEMPTED -> topicAttempted++;
                    case NEED_REVISION -> topicNeedRevision++;
                }
            }

            long topicNotAttempted =
                    topicTotal - topicSolved
                            - topicAttempted - topicNeedRevision;

            topicStats.add(new TopicDashboardStatsResponse(
                    topic.getId(),
                    topic.getName(),
                    topicTotal,
                    topicSolved,
                    topicAttempted,
                    topicNeedRevision,
                    topicNotAttempted
            ));
        }

        return new DashboardStatsResponse(
                totalProblems,
                solved,
                attempted,
                needRevision,
                notAttempted,
                topicStats
        );
    }
}