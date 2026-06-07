package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Auth.AuthResponse;
import com.bturan.hospital.dto.Auth.LoginRequest;
import com.bturan.hospital.dto.Auth.RefreshTokenRequest;
import com.bturan.hospital.dto.Auth.RegisterRequest;
import com.bturan.hospital.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refresh(request));
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok(Map.of("message", "Kullanıcı oluşturuldu."));
    }
}
