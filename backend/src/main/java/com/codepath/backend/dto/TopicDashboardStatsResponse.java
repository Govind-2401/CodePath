package com.codepath.backend.dto;

public class TopicDashboardStatsResponse {

    private Long topicId;
    private String topicName;
    private long totalProblems;
    private long solvedProblems;
    private long attemptedProblems;
    private long needRevisionProblems;
    private long notAttemptedProblems;

    public TopicDashboardStatsResponse(
            Long topicId,
            String topicName,
            long totalProblems,
            long solvedProblems,
            long attemptedProblems,
            long needRevisionProblems,
            long notAttemptedProblems) {

        this.topicId = topicId;
        this.topicName = topicName;
        this.totalProblems = totalProblems;
        this.solvedProblems = solvedProblems;
        this.attemptedProblems = attemptedProblems;
        this.needRevisionProblems = needRevisionProblems;
        this.notAttemptedProblems = notAttemptedProblems;
    }

    public Long getTopicId() {
        return topicId;
    }

    public String getTopicName() {
        return topicName;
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
}