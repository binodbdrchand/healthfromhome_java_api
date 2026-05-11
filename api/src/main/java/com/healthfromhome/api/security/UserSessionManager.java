package com.healthfromhome.api.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

@Component
public class UserSessionManager {

    private static final int SESSION_IDLE_TIMEOUT = 600; // seconds

    public void createUserSession(HttpServletRequest request, CurrentUser currentUser) {

        // prevent session fixation
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {

            oldSession.invalidate();

        }

        HttpSession session = request.getSession(true);

        session.setAttribute("currentUser", currentUser);

        session.setMaxInactiveInterval(SESSION_IDLE_TIMEOUT);

    }

    public void invalidate(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session != null) {

            session.invalidate();

        }

    }

}
