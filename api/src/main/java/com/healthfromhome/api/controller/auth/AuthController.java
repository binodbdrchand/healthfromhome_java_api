package com.healthfromhome.api.controller.auth;

import com.healthfromhome.api.controller.auth.dto.response.AuthResponse;
import com.healthfromhome.api.controller.auth.dto.request.LoginRequest;
import com.healthfromhome.api.controller.auth.dto.request.RegisterRequest;
import com.healthfromhome.api.entity.User;
import com.healthfromhome.api.security.CurrentUser;
import com.healthfromhome.api.security.UserSessionManager;
import com.healthfromhome.api.security.annotation.AdminOnly;
import com.healthfromhome.api.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping(value = "/api/auth")
public class AuthController {

    private final UserSessionManager userSessionManager;
    private final UserService userService;

    public AuthController(UserSessionManager userSessionManager, UserService userService) {

        this.userSessionManager = userSessionManager;
        this.userService = userService;

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        User user = userService.authenticate(
                request.email(),
                request.password()
        );

        if (user == null) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        }

        CurrentUser currentUser = this.registerCurrentUser(user);

        userSessionManager.createUserSession(httpRequest, currentUser);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new AuthResponse(currentUser.userId(), currentUser.role().name()));

    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        return ResponseEntity.status(HttpStatus.OK).build();

    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody RegisterRequest request,
            HttpServletRequest httpRequest) {

        User user =
                userService.register(
                        request.email(),
                        request.password(),
                        request.role()
                );

        CurrentUser currentUser = this.registerCurrentUser(user);

        userSessionManager.createUserSession(httpRequest, currentUser);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(currentUser.userId(), currentUser.role().name()));

    }

    private CurrentUser registerCurrentUser(User user) {

        Instant loginTime = Instant.now();

        CurrentUser currentUser =
                new CurrentUser(
                        user.getId(),
                        user.getRole(),
                        loginTime
                );

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        currentUser,
                        null,
                        authorities
                );

        SecurityContextHolder
                .getContext()
                .setAuthentication(authentication);

        return currentUser;

    }

}
