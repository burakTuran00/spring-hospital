package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Patient.PatientCreateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.dto.Patient.PatientUpdateRequest;
import com.bturan.hospital.entity.enums.InsuranceType;
import com.bturan.hospital.service.interfaces.PatientService;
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
@RequestMapping("/v1/patients")
@RequiredArgsConstructor
@Tag(name = "Patient", description = "Hasta yönetimi")
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<PatientResponse>> getAll() {
        return ResponseEntity.ok(patientService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PatientResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getById(id));
    }

    @GetMapping("/tc/{tcNo}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PatientResponse> getByTcNo(@PathVariable String tcNo) {
        return ResponseEntity.ok(patientService.getByTcNo(tcNo));
    }

    @GetMapping("/city/{city}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<PatientResponse>> getByCity(@PathVariable String city) {
        return ResponseEntity.ok(patientService.getByCity(city));
    }

    @GetMapping("/insurance/{type}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<PatientResponse>> getByInsuranceType(@PathVariable InsuranceType type) {
        return ResponseEntity.ok(patientService.getByInsuranceType(type));
    }

    @GetMapping("/search")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<PatientResponse>> searchByName(@RequestParam String keyword) {
        return ResponseEntity.ok(patientService.searchByName(keyword));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PatientResponse> create(@Valid @RequestBody PatientCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<PatientResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody PatientUpdateRequest request) {
        return ResponseEntity.ok(patientService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        patientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
