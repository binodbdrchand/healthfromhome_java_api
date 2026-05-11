package com.healthfromhome.api.controller.dashboard.dto;

import java.util.List;

public record GuardianDashboardResponse(
        List<PatientSummaryResponse> topPatients,
        int activePatients
) implements DashboardResponse {}
