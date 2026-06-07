package com.bturan.hospital.dto.Appointment;

import com.bturan.hospital.entity.enums.AppointmentType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AppointmentBookRequest(

        @NotNull(message = "Hasta ID boş olamaz")
        Long patientId,

        @NotNull(message = "Doktor ID boş olamaz")
        Long doctorId,

        @NotNull(message = "Randevu tarihi boş olamaz")
        @Future(message = "Randevu tarihi gelecekte olmalıdır")
        LocalDateTime appointmentDate,

        @NotNull(message = "Randevu tipi boş olamaz")
        AppointmentType type,

        @Positive(message = "Süre pozitif olmalıdır")
        Integer durationMinutes,

        @Positive(message = "Ücret pozitif olmalıdır")
        BigDecimal fee,

        String notes
) {}