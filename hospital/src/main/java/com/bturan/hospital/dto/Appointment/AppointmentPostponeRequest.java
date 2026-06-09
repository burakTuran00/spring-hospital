package com.bturan.hospital.dto.Appointment;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AppointmentPostponeRequest(
        @NotNull(message = "Yeni tarih boş olamaz")
        LocalDateTime newDate,
        String postponeReason
) {}
