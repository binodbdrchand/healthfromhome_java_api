package com.healthfromhome.api.dto;

import java.time.LocalDate;

public record LabTestDto(
        Long id,
        Long patientId,
        String patientName,
        String testType,
        String result,
        LocalDate testDate,
        String status
) {}