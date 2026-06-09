package com.bturan.hospital.controller;


import com.bturan.hospital.dto.Appointment.PrescriptionWriteRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.service.interfaces.PrescriptionBusinessService;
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
@Tag(name = "Prescription Business", description = "Reçete iş akışları")
public class PrescriptionBusinessController {

    private final PrescriptionBusinessService prescriptionBusinessService;

    @PostMapping("/write")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PrescriptionResponse> write(@RequestParam Long doctorId,
                                                      @Valid @RequestBody PrescriptionWriteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prescriptionBusinessService.write(doctorId, request));
    }

    @GetMapping("/active")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<PrescriptionResponse>> getActivePrescriptions(@RequestParam Long patientId) {
        return ResponseEntity.ok(prescriptionBusinessService.getActivePrescriptions(patientId));
    }
}
