package com.healthfromhome.api.controller.account;

import com.healthfromhome.api.controller.account.dto.response.MeResponse;
import com.healthfromhome.api.controller.account.dto.response.OnboardingStatusResponse;
import com.healthfromhome.api.security.CurrentUser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/me")
@PreAuthorize("isAuthenticated()")
public class MeController {

    @GetMapping("/")
    public ResponseEntity<MeResponse> me(Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        }

        CurrentUser currentUser = (CurrentUser) authentication.getPrincipal();

        assert currentUser != null;

        return ResponseEntity.status(HttpStatus.OK)
                .body(new MeResponse(currentUser.userId(), currentUser.role().name(), currentUser.loginTime()));

    }

    @GetMapping("/onboarding")
    public ResponseEntity<OnboardingStatusResponse> onboarding(Authentication authentication) {

        CurrentUser currentUser = (CurrentUser) authentication.getPrincipal();

        assert currentUser != null;

        // for now: stubbed values
        // check db/
        boolean profileComplete = true;
        boolean paymentComplete = false;

        return ResponseEntity.status(HttpStatus.OK)
                .body(
                        new OnboardingStatusResponse(
                                currentUser.userId(),
                                profileComplete,
                                paymentComplete
                        )
                );

    }

}
