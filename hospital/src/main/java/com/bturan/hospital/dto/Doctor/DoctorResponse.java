package com.bturan.hospital.dto.Doctor;

import com.bturan.hospital.entity.enums.EmploymentType;
import java.time.LocalDateTime;

public record DoctorResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String title,
        String specialization,
        String licenseNumber,
        Integer experienceYears,
        EmploymentType employmentType,
        Long departmentId,
        String departmentName,
        Long hospitalId,
        String hospitalName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
