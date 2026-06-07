package com.bturan.hospital.service.impl;


import com.bturan.hospital.dto.Appointment.AppointmentCreateRequest;
import com.bturan.hospital.dto.Appointment.AppointmentResponse;
import com.bturan.hospital.dto.Appointment.AppointmentUpdateRequest;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.AppointmentMapper;
import com.bturan.hospital.repository.AppointmentRepository;
import com.bturan.hospital.repository.DoctorRepository;
import com.bturan.hospital.repository.PatientRepository;
import com.bturan.hospital.service.interfaces.AppointmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentMapper appointmentMapper;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PatientRepository patientRepository,
                                  DoctorRepository doctorRepository,
                                  AppointmentMapper appointmentMapper) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentMapper = appointmentMapper;
    }

    @Override
    public AppointmentResponse create(AppointmentCreateRequest request) {
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı: " + request.patientId()));
        Doctor doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + request.doctorId()));
        return appointmentMapper.toResponse(
                appointmentRepository.save(appointmentMapper.toEntity(request, patient, doctor)));
    }

    @Override
    public AppointmentResponse update(Long id, AppointmentUpdateRequest request) {
        Appointment appointment = findByIdOrThrow(id);
        appointmentMapper.updateEntity(appointment, request);
        return appointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    @Override
    public AppointmentResponse getById(Long id) {
        return appointmentMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public List<AppointmentResponse> getAll() {
        return appointmentMapper.toResponseList(appointmentRepository.findAll());
    }

    @Override
    public List<AppointmentResponse> getByPatientId(Long patientId) {
        return appointmentMapper.toResponseList(appointmentRepository.findByPatientId(patientId));
    }

    @Override
    public List<AppointmentResponse> getByDoctorId(Long doctorId) {
        return appointmentMapper.toResponseList(appointmentRepository.findByDoctorId(doctorId));
    }

    @Override
    public List<AppointmentResponse> getByStatus(AppointmentStatus status) {
        return appointmentMapper.toResponseList(appointmentRepository.findByStatus(status));
    }

    @Override
    public List<AppointmentResponse> getUpcoming() {
        return appointmentMapper.toResponseList(
                appointmentRepository.findUpcomingAppointments(LocalDateTime.now()));
    }

    @Override
    public void delete(Long id) {
        appointmentRepository.delete(findByIdOrThrow(id));
    }

    private Appointment findByIdOrThrow(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Randevu bulunamadı: " + id));
    }
}
