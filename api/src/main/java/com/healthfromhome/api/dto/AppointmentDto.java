package com.healthfromhome.api.dto;

import java.time.LocalDateTime;

public record AppointmentDto(
        Long id,
        Long patientId,
        String patientName,
        Long doctorId,
        String doctorName,
        Long departmentId,
        String departmentName,
        LocalDateTime dateTime,
        String status,
        String notes
) {}