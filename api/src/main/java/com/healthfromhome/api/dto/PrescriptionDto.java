package com.healthfromhome.api.dto;

public record PrescriptionDto(
        Long id,
        Long medicalRecordId,
        String medication,
        String dosage,
        Integer quantity,
        Integer refills,
        String duration
) {}