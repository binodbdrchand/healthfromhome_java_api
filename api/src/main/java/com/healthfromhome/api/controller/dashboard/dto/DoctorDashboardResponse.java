package com.healthfromhome.api.controller.dashboard.dto;

import java.util.List;

public record DoctorDashboardResponse(
        List<PatientSummaryResponse> topPatients,
        List<ReportSummaryResponse> reports
) implements DashboardResponse {}

