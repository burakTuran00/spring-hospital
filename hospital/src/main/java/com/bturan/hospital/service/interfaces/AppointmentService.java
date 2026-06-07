package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Appointment.AppointmentCreateRequest;
import com.bturan.hospital.dto.Appointment.AppointmentResponse;
import com.bturan.hospital.dto.Appointment.AppointmentUpdateRequest;
import com.bturan.hospital.entity.enums.AppointmentStatus;

import java.util.List;

public interface AppointmentService {
    AppointmentResponse create(AppointmentCreateRequest request);
    AppointmentResponse update(Long id, AppointmentUpdateRequest request);
    AppointmentResponse getById(Long id);
    List<AppointmentResponse> getAll();
    List<AppointmentResponse> getByPatientId(Long patientId);
    List<AppointmentResponse> getByDoctorId(Long doctorId);
    List<AppointmentResponse> getByStatus(AppointmentStatus status);
    List<AppointmentResponse> getUpcoming();
    void delete(Long id);
}
