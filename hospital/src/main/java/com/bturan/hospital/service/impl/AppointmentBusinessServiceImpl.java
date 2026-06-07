package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Appointment.*;
import com.bturan.hospital.dto.Mail.MailDTO;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.AppointmentBusinessMapper;
import com.bturan.hospital.repository.AppointmentRepository;
import com.bturan.hospital.repository.DoctorRepository;
import com.bturan.hospital.repository.PatientRepository;
import com.bturan.hospital.service.interfaces.AppointmentBusinessService;
import com.bturan.hospital.service.interfaces.MailService;
import com.bturan.hospital.service.interfaces.PrescriptionBusinessService;
import com.bturan.hospital.utils.AppointmentValidationUtil;
import com.bturan.hospital.utils.MailTemplates;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AppointmentBusinessServiceImpl implements AppointmentBusinessService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PrescriptionBusinessService prescriptionBusinessService;
    private final AppointmentBusinessMapper appointmentBusinessMapper;
    private final MailService mailService;

    private static final LocalTime WORK_START = LocalTime.of(8, 0);
    private static final LocalTime WORK_END = LocalTime.of(17, 0);
    private static final int DEFAULT_DURATION = 30;

    public AppointmentBusinessServiceImpl(AppointmentRepository appointmentRepository,
                                          PatientRepository patientRepository,
                                          DoctorRepository doctorRepository,
                                          PrescriptionBusinessService prescriptionBusinessService,
                                          AppointmentBusinessMapper appointmentBusinessMapper,
                                          MailService mailService) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.prescriptionBusinessService = prescriptionBusinessService;
        this.appointmentBusinessMapper = appointmentBusinessMapper;
        this.mailService = mailService;
    }

    @Override
    public AppointmentResponse book(AppointmentBookRequest request) {
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı: " + request.patientId()));
        Doctor doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + request.doctorId()));

        int duration = request.durationMinutes() != null ? request.durationMinutes() : DEFAULT_DURATION;
        LocalDateTime end = request.appointmentDate().plusMinutes(duration);

        AppointmentValidationUtil.validateAppointmentTime(request.appointmentDate());

        AppointmentValidationUtil.checkDoctorAvailability(
                appointmentRepository.findByDoctorIdAndDateRange(
                        doctor.getId(), request.appointmentDate().minusMinutes(duration - 1), end),
                request.appointmentDate(), end, duration);

        AppointmentValidationUtil.checkPatientAvailability(
                appointmentRepository.findByPatientIdAndDateRange(
                        patient.getId(), request.appointmentDate().minusMinutes(duration - 1), end),
                request.appointmentDate(), end, duration);

        Appointment appointment = appointmentBusinessMapper.toEntity(request, patient, doctor);
        Appointment saved = appointmentRepository.save(appointment);

        // Mail gönder
        if (patient.getEmail() != null) {
            mailService.send(MailDTO.builder()
                    .to(patient.getEmail())
                    .subject("Randevunuz Onaylandı")
                    .template(MailTemplates.APPOINTMENT_BOOKED)
                    .variables(Map.of(
                            "patientName",    patient.getFirstName() + " " + patient.getLastName(),
                            "doctorName",     doctor.getTitle() + " " + doctor.getFirstName() + " " + doctor.getLastName(),
                            "departmentName", doctor.getDepartment().getName(),
                            "appointmentDate", saved.getAppointmentDate().toString(),
                            "duration",       saved.getDurationMinutes() != null ? saved.getDurationMinutes() : 30,
                            "type",           saved.getType().name(),
                            "fee",            saved.getFee() != null ? saved.getFee() : 0
                    ))
                    .build());
        }

        return appointmentBusinessMapper.toResponse(saved);
    }

    @Override
    public AppointmentResponse cancel(Long appointmentId, Long patientId, AppointmentCancelRequest request) {
        Appointment appointment = findByIdOrThrow(appointmentId);
        AppointmentValidationUtil.validateCancelRequest(appointment, patientId);

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointment.setCancelReason(request.cancelReason());
        Appointment saved = appointmentRepository.save(appointment);

        // Mail gönder
        Patient patient = appointment.getPatient();
        if (patient.getEmail() != null) {
            mailService.send(MailDTO.builder()
                    .to(patient.getEmail())
                    .subject("Randevunuz İptal Edildi")
                    .template(MailTemplates.APPOINTMENT_CANCELLED)
                    .variables(Map.of(
                            "patientName",     patient.getFirstName() + " " + patient.getLastName(),
                            "doctorName",      appointment.getDoctor().getTitle() + " " + appointment.getDoctor().getFirstName() + " " + appointment.getDoctor().getLastName(),
                            "appointmentDate", appointment.getAppointmentDate().toString(),
                            "cancelReason",    request.cancelReason()
                    ))
                    .build());
        }

        return appointmentBusinessMapper.toResponse(saved);
    }

    @Override
    public CompleteAppointmentResponse complete(Long appointmentId, Long doctorId, CompleteAppointmentRequest request) {
        Appointment appointment = findByIdOrThrow(appointmentId);
        AppointmentValidationUtil.validateCompleteRequest(appointment, doctorId);

        appointment.setStatus(AppointmentStatus.COMPLETED);
        if (request.notes() != null) {
            appointment.setNotes(request.notes());
        }
        appointmentRepository.save(appointment);

        List<PrescriptionResponse> prescriptions = new ArrayList<>();
        if (request.prescriptions() != null && !request.prescriptions().isEmpty()) {
            request.prescriptions().forEach(p ->
                    prescriptions.add(prescriptionBusinessService.write(doctorId, p)));
        }

        // Mail gönder
        Patient patient = appointment.getPatient();
        if (patient.getEmail() != null) {
            mailService.send(MailDTO.builder()
                    .to(patient.getEmail())
                    .subject("Muayeneniz Tamamlandı")
                    .template(MailTemplates.APPOINTMENT_COMPLETED)
                    .variables(Map.of(
                            "patientName",     patient.getFirstName() + " " + patient.getLastName(),
                            "doctorName",      appointment.getDoctor().getTitle() + " " + appointment.getDoctor().getFirstName() + " " + appointment.getDoctor().getLastName(),
                            "appointmentDate", appointment.getAppointmentDate().toString(),
                            "notes",           request.notes() != null ? request.notes() : ""
                    ))
                    .build());
        }

        return appointmentBusinessMapper.toCompleteResponse(appointment, prescriptions);
    }

    @Override
    public AvailableSlotResponse getAvailableSlots(Long doctorId, LocalDate date, Integer durationMinutes) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + doctorId));

        AppointmentValidationUtil.validateWeekendSlot(date.atStartOfDay());

        int duration = durationMinutes != null ? durationMinutes : DEFAULT_DURATION;
        LocalDateTime dayStart = date.atTime(WORK_START);
        LocalDateTime dayEnd   = date.atTime(WORK_END);

        List<String> slots = AppointmentValidationUtil.calculateAvailableSlots(
                appointmentRepository.findByDoctorIdAndDateRange(doctorId, dayStart, dayEnd),
                dayStart, dayEnd, duration);

        return appointmentBusinessMapper.toSlotResponse(doctor, date, duration, slots);
    }

    private Appointment findByIdOrThrow(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Randevu bulunamadı: " + id));
    }
}
