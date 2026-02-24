package com.pkafokam.infrastructure.web;

import com.pkafokam.application.dto.LoginRequest;
import com.pkafokam.infrastructure.security.AuthService;
import com.pkafokam.application.dto.RegisterUserRequest;
import com.pkafokam.application.dto.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterUserRequest request) {
        UserResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user and return JWT")
    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest req) {
        UserResponse response = authService.login(req.email(),req.password());
        return ResponseEntity.ok(response);
    }
}
