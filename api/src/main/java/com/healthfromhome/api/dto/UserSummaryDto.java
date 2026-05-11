package com.healthfromhome.api.dto;

public record UserSummaryDto(
        Long id,
        String username,
        String email,
        String firstName,
        String lastName,
        String phone,
        String role,
        Long departmentId,
        String departmentName
) {}