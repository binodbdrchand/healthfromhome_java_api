package com.healthfromhome.api.controller.dashboard.dto;

public sealed interface DashboardResponse
        permits GuardianDashboardResponse,
        DoctorDashboardResponse,
        PatientDashboardResponse {}

