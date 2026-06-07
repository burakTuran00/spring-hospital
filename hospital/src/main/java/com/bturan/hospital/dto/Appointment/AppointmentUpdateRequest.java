package com.bturan.hospital.dto.Appointment;

import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.entity.enums.AppointmentType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AppointmentUpdateRequest(

        @NotNull(message = "Randevu tarihi boş olamaz")
        LocalDateTime appointmentDate,

        @Positive(message = "Süre pozitif olmalıdır")
        Integer durationMinutes,

        AppointmentType type,
        AppointmentStatus status,
        String notes,
        String cancelReason,

        @Positive(message = "Ücret pozitif olmalıdır")
        BigDecimal fee
) {}
