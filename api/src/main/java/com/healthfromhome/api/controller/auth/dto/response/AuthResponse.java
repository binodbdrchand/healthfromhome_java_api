package com.healthfromhome.api.controller.auth.dto.response;

public record AuthResponse(
        long userId,
        String role
) {}
