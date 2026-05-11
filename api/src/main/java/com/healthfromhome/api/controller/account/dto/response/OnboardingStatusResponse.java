package com.healthfromhome.api.controller.account.dto.response;

public record OnboardingStatusResponse(
        Long userId,
        boolean profileComplete,
        boolean paymentComplete
) {}
