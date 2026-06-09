package com.bturan.hospital.dto.Auth;


public record PatientRegisterRequest(
        String firstName,
        String lastName,
        String username,
        String email,
        String password,
        String tcNo,
        String phone,
        String birthDate,
        String gender,
        String bloodType
) {}
