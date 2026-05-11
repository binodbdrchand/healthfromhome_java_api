package com.healthfromhome.api.service;

import com.healthfromhome.api.controller.dashboard.dto.DashboardResponse;
import com.healthfromhome.api.entity.User;
import com.healthfromhome.api.service.dashboard.DoctorDashboardService;
import com.healthfromhome.api.service.dashboard.GuardianDashboardService;
import com.healthfromhome.api.service.dashboard.PatientDashboardService;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final GuardianDashboardService guardianDashboardService;
    private final DoctorDashboardService doctorDashboardService;
    private final PatientDashboardService patientDashboardService;

    public DashboardService(
            GuardianDashboardService guardianDashboardService,
            DoctorDashboardService doctorDashboardService,
            PatientDashboardService patientDashboardService) {

        this.guardianDashboardService = guardianDashboardService;
        this.doctorDashboardService = doctorDashboardService;
        this.patientDashboardService = patientDashboardService;
    }

    public DashboardResponse buildDashboard(User user) {

        return switch (user.getRole()) {

            case GUARDIAN ->
                    guardianDashboardService.build(user.getId());

            case DOCTOR ->
                    doctorDashboardService.build(user.getId());

            case PATIENT ->
                    patientDashboardService.build(user.getId());

            default -> null;

        };

    }

}

