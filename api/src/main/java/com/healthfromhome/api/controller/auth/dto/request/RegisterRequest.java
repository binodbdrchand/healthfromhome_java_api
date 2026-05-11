package com.healthfromhome.api.controller.auth.dto.request;

import com.healthfromhome.api.entity.User;

public record RegisterRequest(
        String email,
        String password,
        User.Role role
) {}

