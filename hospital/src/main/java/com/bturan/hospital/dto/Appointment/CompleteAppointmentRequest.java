package com.bturan.hospital.dto.Appointment;

import jakarta.validation.Valid;

import java.util.List;

public record CompleteAppointmentRequest(

        String notes,

        @Valid
        List<PrescriptionWriteRequest> prescriptions
) {}
