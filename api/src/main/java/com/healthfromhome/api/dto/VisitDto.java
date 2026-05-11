package com.healthfromhome.api.dto;

import java.time.LocalDateTime;

public record VisitDto(
        Long id,
        Long patientId,
        String patientName,
        Long doctorId,
        String doctorName,
        LocalDateTime visitDate,
        String type,
        String status,
        String chiefComplaint
) {}