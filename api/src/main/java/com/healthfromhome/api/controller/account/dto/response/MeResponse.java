package com.healthfromhome.api.controller.account.dto.response;

import java.time.Instant;

public record MeResponse(
        Long userId,
        String role,
        Instant loginTime
) {}
