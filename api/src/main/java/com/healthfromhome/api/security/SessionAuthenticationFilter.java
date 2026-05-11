package com.healthfromhome.api.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Component
public class SessionAuthenticationFilter extends OncePerRequestFilter {

    private static final Duration ABSOLUTE_TIMEOUT = Duration.ofHours(8);

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain) throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {

            // absolute timeout check
            Instant loginTime = (Instant) session.getAttribute("loginTime");

            if (loginTime != null && loginTime.isBefore(Instant.now().minus(ABSOLUTE_TIMEOUT))) {

                session.invalidate();
                SecurityContextHolder.clearContext();

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

                return;

            }

            // normal authentication bridge
            if (SecurityContextHolder.getContext().getAuthentication() == null) {

                CurrentUser currentUser =
                        (CurrentUser) session.getAttribute("currentUser");

                if (currentUser != null && currentUser.userId() != null && currentUser.role() != null) {

                    List<GrantedAuthority> authorities = List.of(
                            new SimpleGrantedAuthority(
                                    "ROLE_" + currentUser.role().name()
                            )
                    );

                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(
                                    currentUser.userId(),
                                    null,
                                    authorities
                            );

                    SecurityContextHolder
                            .getContext()
                            .setAuthentication(auth);

                }

            }

        }

        filterChain.doFilter(request, response);

    }

}
