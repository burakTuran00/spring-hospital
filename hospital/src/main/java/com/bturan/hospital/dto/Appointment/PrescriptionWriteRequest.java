package com.bturan.hospital.dto.Appointment;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record PrescriptionWriteRequest(

        @NotNull(message = "Hasta ID boş olamaz")
        Long patientId,

        @NotNull(message = "İlaç ID boş olamaz")
        Long medicineId,

        @NotNull(message = "Reçete tarihi boş olamaz")
        LocalDate issueDate,

        LocalDate expiryDate,

        String dosageInstruction,

        @Positive(message = "Gün sayısı pozitif olmalıdır")
        Short durationDays,

        @Positive(message = "Adet pozitif olmalıdır")
        Short quantity,

        String notes
) {}
