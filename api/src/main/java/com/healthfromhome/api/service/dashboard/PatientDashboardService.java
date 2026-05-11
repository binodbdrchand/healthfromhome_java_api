package com.healthfromhome.api.service.dashboard;

import com.healthfromhome.api.controller.dashboard.dto.DashboardResponse;
import com.healthfromhome.api.controller.dashboard.dto.PatientDashboardResponse;
import org.springframework.stereotype.Service;

@Service
public class PatientDashboardService {

    public DashboardResponse build(Long patientUserId) {

        return new PatientDashboardResponse(null);

    }

}

