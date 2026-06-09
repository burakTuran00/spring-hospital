package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Appointment.AppointmentResponse;
import com.bturan.hospital.dto.Appointment.AppointmentUpdateRequest;
import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.AppointmentMapper;
import com.bturan.hospital.repository.AppointmentRepository;
import com.bturan.hospital.service.interfaces.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;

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
        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(appointmentMapper::toResponse)
                .collect(Collectors.toList());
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
