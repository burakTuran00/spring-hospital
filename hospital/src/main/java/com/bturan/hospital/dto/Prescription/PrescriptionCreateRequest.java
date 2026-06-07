package com.bturan.hospital.dto.Prescription;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record PrescriptionCreateRequest(

        @NotNull(message = "Hasta ID boş olamaz")
        Long patientId,

        @NotNull(message = "Doktor ID boş olamaz")
        Long doctorId,

        @NotNull(message = "İlaç ID boş olamaz")
        Long medicineId,

        @NotNull(message = "Reçete tarihi boş olamaz")
        LocalDate issueDate,

        @Future(message = "Son kullanma tarihi gelecekte olmalıdır")
        LocalDate expiryDate,

        String dosageInstruction,

        @Positive(message = "Gün sayısı pozitif olmalıdır")
        Short durationDays,

        @Positive(message = "Adet pozitif olmalıdır")
        Short quantity,

        String notes
) {}
