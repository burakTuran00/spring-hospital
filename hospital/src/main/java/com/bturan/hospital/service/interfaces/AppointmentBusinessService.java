package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Appointment.*;

import java.time.LocalDate;

public interface AppointmentBusinessService {
    AppointmentResponse book(AppointmentBookRequest request);
    AppointmentResponse cancel(Long appointmentId, Long patientId, AppointmentCancelRequest request);
    CompleteAppointmentResponse complete(Long appointmentId, Long doctorId, CompleteAppointmentRequest request);
    AvailableSlotResponse getAvailableSlots(Long doctorId, LocalDate date, Integer durationMinutes);
    AppointmentResponse create(AppointmentCreateRequest request);
    AppointmentResponse postpone(Long id, Long doctorId, AppointmentPostponeRequest request);
}
