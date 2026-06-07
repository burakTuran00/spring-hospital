package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Appointment.AppointmentCreateRequest;
import com.bturan.hospital.dto.Appointment.AppointmentResponse;
import com.bturan.hospital.dto.Appointment.AppointmentUpdateRequest;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.service.interfaces.AppointmentService;
import com.bturan.hospital.utils.RoleConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/v1/appointments")
@RequiredArgsConstructor
@Tag(name = "Appointment", description = "Randevu CRUD")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @GetMapping
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<AppointmentResponse>> getAll() {
        return ResponseEntity.ok(appointmentService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<AppointmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<AppointmentResponse>> getByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentService.getByPatientId(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<AppointmentResponse>> getByDoctorId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentService.getByDoctorId(doctorId));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<AppointmentResponse>> getByStatus(@PathVariable AppointmentStatus status) {
        return ResponseEntity.ok(appointmentService.getByStatus(status));
    }

    @GetMapping("/upcoming")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<AppointmentResponse>> getUpcoming() {
        return ResponseEntity.ok(appointmentService.getUpcoming());
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<AppointmentResponse> create(@Valid @RequestBody AppointmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<AppointmentResponse> update(@PathVariable Long id,
                                                      @Valid @RequestBody AppointmentUpdateRequest request) {
        return ResponseEntity.ok(appointmentService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        appointmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}