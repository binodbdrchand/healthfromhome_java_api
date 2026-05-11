package com.healthfromhome.api.security;

import com.healthfromhome.api.entity.User;

import java.time.Instant;

public record CurrentUser(
        Long userId,
        User.Role role,
        Instant loginTime
) {}
