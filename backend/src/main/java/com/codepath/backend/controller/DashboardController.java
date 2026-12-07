package com.codepath.backend.controller;

import com.codepath.backend.dto.DashboardStatsResponse;
import com.codepath.backend.service.DashboardService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsResponse> getDashboardStats(
            Authentication authentication) {

        DashboardStatsResponse response =
                dashboardService.getDashboardStats(authentication.getName());

        return ResponseEntity.ok(response);
    }
}