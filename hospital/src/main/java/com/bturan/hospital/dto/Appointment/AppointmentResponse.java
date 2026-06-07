package com.bturan.hospital.dto.Appointment;

import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.entity.enums.AppointmentType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        Long patientId,
        String patientFullName,
        Long doctorId,
        String doctorFullName,
        String doctorTitle,
        LocalDateTime appointmentDate,
        Integer durationMinutes,
        AppointmentType type,
        AppointmentStatus status,
        String notes,
        String cancelReason,
        BigDecimal fee,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
