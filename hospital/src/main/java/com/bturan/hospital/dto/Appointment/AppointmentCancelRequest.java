package com.bturan.hospital.dto.Appointment;

import jakarta.validation.constraints.NotBlank;

public record AppointmentCancelRequest(

        @NotBlank(message = "İptal gerekçesi boş olamaz")
        String cancelReason
) {}
