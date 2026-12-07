package com.codepath.backend.service;

import com.codepath.backend.dto.DashboardStatsResponse;

public interface DashboardService {

    DashboardStatsResponse getDashboardStats(String email);
}