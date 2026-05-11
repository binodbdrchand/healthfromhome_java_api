package com.healthfromhome.api.controller.meta;

import com.healthfromhome.api.controller.meta.dto.response.RoleResponse;
import com.healthfromhome.api.entity.User;
import com.healthfromhome.api.security.CurrentUser;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(path = "/api/meta")
public class MetaController {

    @GetMapping("/roles")
    public RoleResponse getRoles(Authentication authentication) {

        List<String> allRoles = Arrays.stream(User.Role.values())
                .map(Enum::name)
                .toList();

        // current user role
        String currentRole = null;
        if (authentication != null && authentication.getPrincipal() != null) {

            // assuming principal is userId and you have access to session or user service
            Object principal = authentication.getPrincipal();

            if (principal instanceof CurrentUser user) {

                currentRole = user.role().name();

            }

        }

        return new RoleResponse(allRoles, currentRole);

    }

}
