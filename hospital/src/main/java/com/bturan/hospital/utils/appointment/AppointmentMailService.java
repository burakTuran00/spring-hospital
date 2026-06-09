package com.bturan.hospital.utils.appointment;

import com.bturan.hospital.dto.Mail.MailDTO;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.service.interfaces.MailService;
import com.bturan.hospital.utils.common.MailTemplates;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AppointmentMailService {

    private final MailService mailService;

    public void sendBookedMail(Patient patient, Doctor doctor, Appointment appointment) {
        if (!hasEmail(patient)) return;
        mailService.send(MailDTO.builder()
                .to(patient.getEmail())
                .subject("Randevunuz Onaylandı")
                .template(MailTemplates.APPOINTMENT_BOOKED)
                .variables(Map.of(
                        "patientName", fullName(patient),
                        "doctorName", doctorFullName(doctor),
                        "departmentName", doctor.getDepartment().getName(),
                        "appointmentDate", appointment.getAppointmentDate().toString(),
                        "duration", appointment.getDurationMinutes() != null ? appointment.getDurationMinutes() : 30,
                        "type", appointment.getType().name()
                ))
                .build());
    }

    public void sendCancelledMail(Patient patient, Doctor doctor, Appointment appointment, String cancelReason) {
        if (!hasEmail(patient)) return;
        mailService.send(MailDTO.builder()
                .to(patient.getEmail())
                .subject("Randevunuz İptal Edildi")
                .template(MailTemplates.APPOINTMENT_CANCELLED)
                .variables(Map.of(
                        "patientName", fullName(patient),
                        "doctorName", doctorFullName(doctor),
                        "appointmentDate", appointment.getAppointmentDate().toString(),
                        "cancelReason", cancelReason
                ))
                .build());
    }

    public void sendCompletedMail(Patient patient, Doctor doctor, Appointment appointment, String notes) {
        if (!hasEmail(patient)) return;
        mailService.send(MailDTO.builder()
                .to(patient.getEmail())
                .subject("Muayeneniz Tamamlandı")
                .template(MailTemplates.APPOINTMENT_COMPLETED)
                .variables(Map.of(
                        "patientName", fullName(patient),
                        "doctorName", doctorFullName(doctor),
                        "appointmentDate", appointment.getAppointmentDate().toString(),
                        "notes", notes != null ? notes : ""
                ))
                .build());
    }

    public void sendPostponedMail(Patient patient, Doctor doctor, Appointment appointment, String postponeReason) {
        if (!hasEmail(patient)) return;
        mailService.send(MailDTO.builder()
                .to(patient.getEmail())
                .subject("Randevunuz Ertelendi")
                .template(MailTemplates.APPOINTMENT_POSTPONED)
                .variables(Map.of(
                        "patientName", fullName(patient),
                        "doctorName", doctorFullName(doctor),
                        "newDate", appointment.getAppointmentDate().toString(),
                        "postponeReason", postponeReason != null ? postponeReason : ""
                ))
                .build());
    }

    private boolean hasEmail(Patient patient) {
        return patient.getEmail() != null && !patient.getEmail().isBlank();
    }

    private String fullName(Patient patient) {
        return patient.getFirstName() + " " + patient.getLastName();
    }

    private String doctorFullName(Doctor doctor) {
        return doctor.getTitle() + " " + doctor.getFirstName() + " " + doctor.getLastName();
    }
}
