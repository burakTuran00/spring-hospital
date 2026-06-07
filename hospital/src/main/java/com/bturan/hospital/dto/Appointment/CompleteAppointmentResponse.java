package com.bturan.hospital.dto.Appointment;

import com.bturan.hospital.dto.Prescription.PrescriptionResponse;

import java.util.List;

public record CompleteAppointmentResponse(
        AppointmentResponse appointment,
        List<PrescriptionResponse> prescriptions
) {}
