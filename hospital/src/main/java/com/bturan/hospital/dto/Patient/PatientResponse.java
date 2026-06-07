package com.bturan.hospital.dto.Patient;

import com.bturan.hospital.entity.enums.Gender;
import com.bturan.hospital.entity.enums.InsuranceType;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record PatientResponse(
        Long id,
        String firstName,
        String lastName,
        String tcNo,
        LocalDate birthDate,
        String phone,
        String email,
        String address,
        String city,
        Gender gender,
        String bloodType,
        String allergies,
        String chronicDiseases,
        String emergencyContact,
        String emergencyContactPhone,
        InsuranceType insuranceType,
        String insuranceNumber,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
