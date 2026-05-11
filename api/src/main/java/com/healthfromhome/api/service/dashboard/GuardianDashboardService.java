package com.healthfromhome.api.service.dashboard;

import com.healthfromhome.api.controller.dashboard.dto.DashboardResponse;
import com.healthfromhome.api.controller.dashboard.dto.GuardianDashboardResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuardianDashboardService {

    public DashboardResponse build(Long guardianUserId) {

        return new GuardianDashboardResponse(List.of(), 0);

    }

}
