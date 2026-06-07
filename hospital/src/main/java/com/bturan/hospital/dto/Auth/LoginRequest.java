package com.bturan.hospital.dto.Auth;

public record LoginRequest(
        String username,
        String password
) {}

