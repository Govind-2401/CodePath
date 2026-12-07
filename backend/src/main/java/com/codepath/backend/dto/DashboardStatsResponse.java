package com.codepath.backend.dto;

public class DashboardStatsResponse {

    private long totalProblems;
    private long solvedProblems;
    private long attemptedProblems;
    private long needRevisionProblems;
    private long notAttemptedProblems;

    public DashboardStatsResponse() {
    }

    public DashboardStatsResponse(
            long totalProblems,
            long solvedProblems,
            long attemptedProblems,
            long needRevisionProblems,
            long notAttemptedProblems) {

        this.totalProblems = totalProblems;
        this.solvedProblems = solvedProblems;
        this.attemptedProblems = attemptedProblems;
        this.needRevisionProblems = needRevisionProblems;
        this.notAttemptedProblems = notAttemptedProblems;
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