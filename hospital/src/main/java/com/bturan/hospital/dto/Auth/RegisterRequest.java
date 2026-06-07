package com.bturan.hospital.dto.Auth;

public record RegisterRequest(
        String firstName,
        String lastName,
        String username,
        String email,
        String password,
        String role
) {}
