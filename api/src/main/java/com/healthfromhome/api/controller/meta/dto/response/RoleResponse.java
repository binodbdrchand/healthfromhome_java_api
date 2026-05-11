package com.healthfromhome.api.controller.meta.dto.response;

import java.util.List;

public record RoleResponse(
        List<String> allRoles,
        String currentRole
) {}

