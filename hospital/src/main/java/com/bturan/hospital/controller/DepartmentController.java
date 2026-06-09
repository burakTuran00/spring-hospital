package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Department.DepartmentCreateRequest;
import com.bturan.hospital.dto.Department.DepartmentResponse;
import com.bturan.hospital.dto.Department.DepartmentUpdateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.service.interfaces.DepartmentService;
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
@RequestMapping("/v1/departments")
@RequiredArgsConstructor
@Tag(name = "Department", description = "Departman yönetimi")
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAll() {
        return ResponseEntity.ok(departmentService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<DepartmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getById(id));
    }

    @GetMapping("/hospital/{hospitalId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<DepartmentResponse>> getByHospitalId(@PathVariable Long hospitalId) {
        return ResponseEntity.ok(departmentService.getByHospitalId(hospitalId));
    }

    @GetMapping("/doctor/{doctorId}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<DepartmentResponse> getByDoctorId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.getByDoctorId(doctorId));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<DepartmentResponse> create(@Valid @RequestBody DepartmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<DepartmentResponse> update(@PathVariable Long id,
                                                     @Valid @RequestBody DepartmentUpdateRequest request) {
        return ResponseEntity.ok(departmentService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        departmentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/hospitals")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<HospitalResponse>> getHospitalsByDepartment(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getHospitalsByDepartmentId(id));
    }
}