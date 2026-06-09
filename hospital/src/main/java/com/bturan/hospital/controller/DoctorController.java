package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Doctor.DoctorCreateRequest;
import com.bturan.hospital.dto.Doctor.DoctorResponse;
import com.bturan.hospital.dto.Doctor.DoctorUpdateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.entity.enums.EmploymentType;
import com.bturan.hospital.service.interfaces.DoctorService;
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
@RequestMapping("/v1/doctors")
@RequiredArgsConstructor
@Tag(name = "Doctor", description = "Doktor yönetimi")
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<DoctorResponse>> getAll() {
        return ResponseEntity.ok(doctorService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<DoctorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getById(id));
    }

    @GetMapping("/department/{departmentId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<DoctorResponse>> getByDepartmentId(@PathVariable Long departmentId) {
        return ResponseEntity.ok(doctorService.getByDepartmentId(departmentId));
    }

    @GetMapping("/hospital/{hospitalId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<DoctorResponse>> getByHospitalId(@PathVariable Long hospitalId) {
        return ResponseEntity.ok(doctorService.getByHospitalId(hospitalId));
    }

    @GetMapping("/employment-type/{type}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<DoctorResponse>> getByEmploymentType(@PathVariable EmploymentType type) {
        return ResponseEntity.ok(doctorService.getByEmploymentType(type));
    }

    @GetMapping("/specialization")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<DoctorResponse>> getBySpecialization(@RequestParam String specialization) {
        return ResponseEntity.ok(doctorService.getBySpecialization(specialization));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<DoctorResponse> create(@Valid @RequestBody DoctorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<DoctorResponse> update(@PathVariable Long id,
                                                 @Valid @RequestBody DoctorUpdateRequest request) {
        return ResponseEntity.ok(doctorService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/department/{departmentId}/hospital/{hospitalId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<DoctorResponse>> getByDepartmentAndHospital(@PathVariable Long departmentId,
                                                                           @PathVariable Long hospitalId) {
        return ResponseEntity.ok(doctorService.getByDepartmentAndHospital(departmentId, hospitalId));
    }

    @GetMapping("/by-email")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<DoctorResponse> getByEmail(@RequestParam(required = true) String email) {
        return ResponseEntity.ok(doctorService.getByEmail(email));
    }

    @GetMapping("/{id}/patients")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<PatientResponse>> getPatientsByDoctorId(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getPatientsByDoctorId(id));
    }
}
