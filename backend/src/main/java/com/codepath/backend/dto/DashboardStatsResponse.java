package com.codepath.backend.dto;

import java.util.List;

public class DashboardStatsResponse {

    private long totalProblems;
    private long solvedProblems;
    private long attemptedProblems;
    private long needRevisionProblems;
    private long notAttemptedProblems;

    private List<TopicDashboardStatsResponse> topicStats;

    public DashboardStatsResponse(
            long totalProblems,
            long solvedProblems,
            long attemptedProblems,
            long needRevisionProblems,
            long notAttemptedProblems,
            List<TopicDashboardStatsResponse> topicStats) {

        this.totalProblems = totalProblems;
        this.solvedProblems = solvedProblems;
        this.attemptedProblems = attemptedProblems;
        this.needRevisionProblems = needRevisionProblems;
        this.notAttemptedProblems = notAttemptedProblems;
        this.topicStats = topicStats;
    }

    public long getTotalProblems() {
        return totalProblems;
    }

    public long getSolvedProblems() {
        return solvedProblems;
    }

    public long getAttemptedProblems() {
        return attemptedProblems;
    }

    public long getNeedRevisionProblems() {
        return needRevisionProblems;
    }

    public long getNotAttemptedProblems() {
        return notAttemptedProblems;
    }

    public List<TopicDashboardStatsResponse> getTopicStats() {
        return topicStats;
    }
}