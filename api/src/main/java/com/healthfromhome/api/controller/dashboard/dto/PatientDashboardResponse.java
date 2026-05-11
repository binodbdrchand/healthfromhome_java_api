package com.healthfromhome.api.controller.dashboard.dto;

public record PatientDashboardResponse(
        HealthSummaryResponse health
) implements DashboardResponse {}

