package com.healthfromhome.api.service.dashboard;

import com.healthfromhome.api.controller.dashboard.dto.DashboardResponse;
import com.healthfromhome.api.controller.dashboard.dto.DoctorDashboardResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorDashboardService {

    public DashboardResponse build(Long doctorUserId) {

        return new DoctorDashboardResponse(List.of(), List.of());

    }
}


