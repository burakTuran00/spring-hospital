package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Prescription.PrescriptionCreateRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.dto.Prescription.PrescriptionUpdateRequest;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import com.bturan.hospital.service.interfaces.PrescriptionService;
import com.bturan.hospital.utils.common.RoleConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/v1/prescriptions")
@RequiredArgsConstructor
@Tag(name = "Prescription", description = "Reçete CRUD")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @GetMapping
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<PrescriptionResponse>> getAll() {
        return ResponseEntity.ok(prescriptionService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<PrescriptionResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<PrescriptionResponse>> getByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.getByPatientId(patientId));
    }

    @GetMapping("/patient/{patientId}/active")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<PrescriptionResponse>> getActiveByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.getActiveByPatientId(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<PrescriptionResponse>> getByDoctorId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(prescriptionService.getByDoctorId(doctorId));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<PrescriptionResponse>> getByStatus(@PathVariable PrescriptionStatus status) {
        return ResponseEntity.ok(prescriptionService.getByStatus(status));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize(RoleConstants.DOCTOR_OR_ADMIN)
    public ResponseEntity<PrescriptionResponse> updateStatus(@PathVariable Long id,
                                                             @RequestParam PrescriptionStatus status) {
        return ResponseEntity.ok(prescriptionService.updateStatus(id, status));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PrescriptionResponse> create(@Valid @RequestBody PrescriptionCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prescriptionService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PrescriptionResponse> update(@PathVariable Long id,
                                                       @Valid @RequestBody PrescriptionUpdateRequest request) {
        return ResponseEntity.ok(prescriptionService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        prescriptionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}