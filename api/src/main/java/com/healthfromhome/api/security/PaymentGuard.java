package com.healthfromhome.api.security;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("paymentGuard")
public class PaymentGuard {

    public boolean isComplete(Authentication authentication) {

        Long userId = (Long) authentication.getPrincipal();
        // check DB, payment status, etc.
        return true;

    }

}
