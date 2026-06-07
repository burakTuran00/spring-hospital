package com.bturan.hospital.dto.Prescription;

import com.bturan.hospital.entity.enums.PrescriptionStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record PrescriptionResponse(
        Long id,
        Long patientId,
        String patientFullName,
        Long doctorId,
        String doctorFullName,
        Long medicineId,
        String medicineName,
        String activeIngredient,
        LocalDate issueDate,
        LocalDate expiryDate,
        String dosageInstruction,
        Short durationDays,
        Short quantity,
        PrescriptionStatus status,
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
