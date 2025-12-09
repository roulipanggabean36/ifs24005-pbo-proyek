package org.pbo.pethealthrecord.app.controllers;

import org.pbo.pethealthrecord.app.configs.ApiResponse;
import org.pbo.pethealthrecord.app.dto.AuthResponse;
import org.pbo.pethealthrecord.app.dto.UserRequest;
import org.pbo.pethealthrecord.app.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody UserRequest request) {
        // PERBAIKAN: Service mengembalikan AuthResponse, bukan User
        AuthResponse response = authService.register(request);
        
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody UserRequest request) {
        // PERBAIKAN: Service mengembalikan AuthResponse, bukan AuthToken
        AuthResponse response = authService.login(request);

        return ResponseEntity
                .ok(ApiResponse.success(response));
    }
}