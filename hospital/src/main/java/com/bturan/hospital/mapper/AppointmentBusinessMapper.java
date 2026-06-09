package com.bturan.hospital.mapper;

import com.bturan.hospital.dto.Appointment.AppointmentBookRequest;
import com.bturan.hospital.dto.Appointment.AppointmentResponse;
import com.bturan.hospital.dto.Appointment.AvailableSlotResponse;
import com.bturan.hospital.dto.Appointment.CompleteAppointmentResponse;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class AppointmentBusinessMapper implements BaseMapper<Appointment, AppointmentResponse>{

    public Appointment toEntity(AppointmentBookRequest request, Patient patient, Doctor doctor) {
        return Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .appointmentDate(request.appointmentDate())
                .durationMinutes(request.durationMinutes() != null ? request.durationMinutes() : 30)
                .type(request.type())
                .status(AppointmentStatus.SCHEDULED)
                .fee(request.fee())
                .notes(request.notes())
                .build();
    }

    @Override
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

    public CompleteAppointmentResponse toCompleteResponse(Appointment appointment,
                                                          List<PrescriptionResponse> prescriptions) {
        return new CompleteAppointmentResponse(toResponse(appointment), prescriptions);
    }

    public AvailableSlotResponse toSlotResponse(Doctor doctor,
                                                LocalDate date,
                                                Integer durationMinutes,
                                                List<String> slots) {
        return new AvailableSlotResponse(
                doctor.getId(),
                doctor.getTitle() + " " + doctor.getFirstName() + " " + doctor.getLastName(),
                date,
                durationMinutes,
                slots
        );
    }
}