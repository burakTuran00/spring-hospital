package com.bturan.hospital.dto.Prescription;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PrescriptionDetailResponse(
        // Reçete bilgileri
        Long id,
        String dosageInstruction,
        LocalDate issueDate,
        LocalDate expiryDate,
        Integer durationDays,
        Integer quantity,
        String status,
        String notes,

        // Hasta bilgileri
        Long patientId,
        String patientFullName,
        String patientTcNo,
        String patientPhone,
        String patientEmail,
        String patientBloodType,

        // Doktor bilgileri
        Long doctorId,
        String doctorFullName,
        String doctorTitle,
        String doctorSpecialization,

        // Departman & Hastane
        Long departmentId,
        String departmentName,
        Long hospitalId,
        String hospitalName,

        // İlaç bilgileri
        Long medicineId,
        String medicineName,
        String activeIngredient,
        String dosage,
        String form,
        String manufacturer,

        // Audit
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
