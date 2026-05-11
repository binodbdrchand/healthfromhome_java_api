package com.healthfromhome.api.dto;

import java.time.LocalDate;
import java.util.List;

public record MedicalRecordDto(
        Long id,
        Long visitId,
        LocalDate date,
        String diagnosis,
        String treatment,
        String notes,
        String testResults,
        String attachments,
        List<PrescriptionDto> prescriptions  // Nested
) {}