package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Auth.AuthResponse;
import com.bturan.hospital.dto.Auth.LoginRequest;
import com.bturan.hospital.dto.Auth.RefreshTokenRequest;
import com.bturan.hospital.dto.Auth.RegisterRequest;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    AuthResponse refresh(RefreshTokenRequest request);
    void register(RegisterRequest request);
}
