package com.bturan.hospital.mapper;


import com.bturan.hospital.dto.Appointment.AppointmentCreateRequest;
import com.bturan.hospital.dto.Appointment.AppointmentResponse;
import com.bturan.hospital.dto.Appointment.AppointmentUpdateRequest;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AppointmentMapper {

    public Appointment toEntity(AppointmentCreateRequest request, Patient patient, Doctor doctor) {
        return Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentDate(request.appointmentDate())
                .durationMinutes(request.durationMinutes())
                .type(request.type())
                .status(AppointmentStatus.SCHEDULED)
                .notes(request.notes())
                .fee(request.fee())
                .build();
    }

    public void updateEntity(Appointment appointment, AppointmentUpdateRequest request) {
        appointment.setAppointmentDate(request.appointmentDate());
        appointment.setDurationMinutes(request.durationMinutes());
        appointment.setType(request.type());
        appointment.setStatus(request.status());
        appointment.setNotes(request.notes());
        appointment.setCancelReason(request.cancelReason());
        appointment.setFee(request.fee());
    }

    public AppointmentResponse toResponse(Appointment a) {
        return new AppointmentResponse(
                a.getId(),
                a.getPatient().getId(),
                a.getPatient().getFirstName() + " " + a.getPatient().getLastName(),
                a.getDoctor().getId(),
                a.getDoctor().getFirstName() + " " + a.getDoctor().getLastName(),
                a.getDoctor().getTitle(),
                a.getAppointmentDate(), a.getDurationMinutes(),
                a.getType(), a.getStatus(), a.getNotes(),
                a.getCancelReason(), a.getFee(),
                a.getCreatedAt(), a.getUpdatedAt()
        );
    }

    public List<AppointmentResponse> toResponseList(List<Appointment> appointments) {
        return appointments.stream().map(this::toResponse).toList();
    }
}
