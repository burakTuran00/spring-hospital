package com.bturan.hospital.dto.Appointment;

import java.time.LocalDate;
import java.util.List;

public record AvailableSlotResponse(
        Long doctorId,
        String doctorFullName,
        LocalDate date,
        Integer durationMinutes,
        List<String> availableSlots
) {}
