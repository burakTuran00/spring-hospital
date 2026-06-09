package com.bturan.hospital.dto.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        // Ortak - zorunlu
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank String username,
        @Email String email,
        @NotBlank String password,
        @NotBlank String role,
        String phone,

        // Hasta alanları
        String tcNo,
        String birthDate,
        String gender,
        String bloodType,
        String address,
        String city,
        String allergies,
        String chronicDiseases,
        String emergencyContact,
        String emergencyContactPhone,
        String insuranceType,
        String insuranceNumber,

        // Doktor alanları
        String title,
        String specialization,
        String licenseNumber,
        Integer experienceYears,
        String employmentType,
        Long departmentId
) {}
