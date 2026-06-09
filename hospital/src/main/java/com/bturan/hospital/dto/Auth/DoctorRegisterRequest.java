package com.bturan.hospital.dto.Auth;

public record DoctorRegisterRequest(
        String firstName,
        String lastName,
        String username,
        String email,
        String password,
        String phone,
        Long departmentId
) {}
