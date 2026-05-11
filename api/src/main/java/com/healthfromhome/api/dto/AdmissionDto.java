package com.healthfromhome.api.dto;

import java.time.LocalDateTime;

public record AdmissionDto(
        Long id,
        Long patientId,
        String patientName,
        Long roomId,
        String roomNumber,
        Long doctorId,
        String doctorName,
        LocalDateTime admissionDate,
        LocalDateTime dischargeDate,
        String status,
        String notes
) {}