package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Appointment.*;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.AppointmentBusinessMapper;
import com.bturan.hospital.mapper.AppointmentMapper;
import com.bturan.hospital.repository.AppointmentRepository;
import com.bturan.hospital.service.interfaces.*;
import com.bturan.hospital.utils.appointment.AppointmentMailService;
import com.bturan.hospital.utils.appointment.AppointmentValidationUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentBusinessServiceImpl implements AppointmentBusinessService {

    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;
    private final AppointmentMailService appointmentMailService;
    private final PrescriptionBusinessService prescriptionBusinessService;
    private final AppointmentBusinessMapper appointmentBusinessMapper;
    private final AppointmentMapper appointmentMapper;

    @Override
    public AppointmentResponse book(AppointmentBookRequest request)
    {
        Patient patient = patientService.findByIdOrThrow(request.patientId());
        Doctor doctor = doctorService.findByIdOrThrow(request.doctorId());

        int duration = request.durationMinutes() != null ? request.durationMinutes() :AppointmentValidationUtil.DEFAULT_DURATION;
        LocalDateTime end = request.appointmentDate().plusMinutes(duration);

        AppointmentValidationUtil.validateAppointmentTime(request.appointmentDate());

        AppointmentValidationUtil.checkDoctorAvailability(
                appointmentRepository.findByDoctorIdAndDateRange(
                        doctor.getId(),
                        request.appointmentDate().minusMinutes(duration - 1),
                        end
                ),
                request.appointmentDate(),
                end,
                duration
        );

        AppointmentValidationUtil.checkPatientAvailability(
                appointmentRepository.findByPatientIdAndDateRange(
                        patient.getId(),
                        request.appointmentDate().minusMinutes(duration - 1),
                        end
                ),
                request.appointmentDate(),
                end,
                duration
        );

        Appointment appointment = appointmentBusinessMapper.toEntity(request, patient, doctor);
        Appointment saved = appointmentRepository.save(appointment);
        appointmentMailService.sendBookedMail(patient, doctor, saved);
        return appointmentBusinessMapper.toResponse(saved);
    }

    @Override
    public AppointmentResponse cancel(Long appointmentId, Long patientId, AppointmentCancelRequest request) {
        Appointment appointment = findByIdOrThrow(appointmentId);
        AppointmentValidationUtil.validateCancelRequest(appointment, patientId);

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointment.setCancelReason(request.cancelReason());
        Appointment saved = appointmentRepository.save(appointment);

        Patient patient = appointment.getPatient();
        appointmentMailService.sendCancelledMail(patient, appointment.getDoctor(), saved, request.cancelReason());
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
            request.prescriptions().forEach(p -> prescriptions.add(prescriptionBusinessService.write(doctorId, p)));
        }

        Patient patient = appointment.getPatient();
        appointmentMailService.sendCompletedMail(patient, appointment.getDoctor(), appointment, request.notes());

        return appointmentBusinessMapper.toCompleteResponse(appointment, prescriptions);
    }

    @Override
    public AvailableSlotResponse getAvailableSlots(Long doctorId, LocalDate date, Integer durationMinutes) {
        Doctor doctor = doctorService.findByIdOrThrow(doctorId);
        AppointmentValidationUtil.validateWeekendSlot(date.atStartOfDay());
        int duration = durationMinutes != null ? durationMinutes : AppointmentValidationUtil.DEFAULT_DURATION;
        LocalDateTime dayStart = date.atTime(AppointmentValidationUtil.WORK_START);
        LocalDateTime dayEnd   = date.atTime(AppointmentValidationUtil.WORK_END);

        List<String> slots = AppointmentValidationUtil.calculateAvailableSlots(
                appointmentRepository.findByDoctorIdAndDateRange(
                        doctorId,
                        dayStart,
                        dayEnd
                ),
                dayStart,
                dayEnd,
                duration);

        return appointmentBusinessMapper.toSlotResponse(doctor, date, duration, slots);
    }

    @Override
    public AppointmentResponse create(AppointmentCreateRequest request) {
        Patient patient = patientService.findByIdOrThrow(request.patientId());
        Doctor doctor = doctorService.findByIdOrThrow(request.doctorId());
        return appointmentBusinessMapper.toResponse(appointmentRepository.save(appointmentMapper.toEntity(request, patient, doctor)));
    }

    @Override
    public AppointmentResponse postpone(Long appointmentId, Long doctorId, AppointmentPostponeRequest request) {
        Appointment appointment = findByIdOrThrow(appointmentId);
        AppointmentValidationUtil.validatePostponeRequest(appointment, doctorId);

        int duration = appointment.getDurationMinutes() != null ? appointment.getDurationMinutes() : AppointmentValidationUtil.DEFAULT_DURATION;
        LocalDateTime newEnd = request.newDate().plusMinutes(duration);

        AppointmentValidationUtil.validateAppointmentTime(request.newDate());
        AppointmentValidationUtil.checkDoctorAvailability(
                appointmentRepository.findByDoctorIdAndDateRange(
                        doctorId,
                        request.newDate().minusMinutes(duration - 1),
                        newEnd
                ),
                request.newDate(), newEnd, duration
        );

        appointment.setStatus(AppointmentStatus.POSTPONED);
        appointment.setAppointmentDate(request.newDate());
        appointment.setPostponeReason(request.postponeReason());
        Appointment saved = appointmentRepository.save(appointment);

        Patient patient = appointment.getPatient();
        appointmentMailService.sendPostponedMail(patient, appointment.getDoctor(), saved, request.postponeReason());
        return appointmentBusinessMapper.toResponse(saved);
    }

    private Appointment findByIdOrThrow(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Randevu bulunamadı: " + id));
    }
}
