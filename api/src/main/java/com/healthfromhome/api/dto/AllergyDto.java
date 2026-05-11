package com.healthfromhome.api.dto;

public record AllergyDto(
        Long id,
        String allergen,
        String severity,
        String notes
) {}