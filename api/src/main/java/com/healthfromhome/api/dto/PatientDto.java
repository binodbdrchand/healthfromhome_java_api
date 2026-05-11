package com.healthfromhome.api.dto;

import java.time.LocalDate;

public record PatientDto(
        Long id,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        Integer age,
        String gender,
        String bloodType,
        String address,
        String emergencyContact,
        Long guardianId,
        String guardianName,          // Optional: computed
        Long insuranceProviderId,
        String policyNumber
) {}