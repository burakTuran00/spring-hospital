package com.bturan.hospital.dto.Prescription;


import com.bturan.hospital.entity.enums.PrescriptionStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record PrescriptionUpdateRequest(

        @Future(message = "Son kullanma tarihi gelecekte olmalıdır")
        LocalDate expiryDate,

        String dosageInstruction,

        @Positive(message = "Gün sayısı pozitif olmalıdır")
        Short durationDays,

        @Positive(message = "Adet pozitif olmalıdır")
        Short quantity,

        PrescriptionStatus status,
        String notes
) {}
