package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Hospital.HospitalCreateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.dto.Hospital.HospitalUpdateRequest;
import com.bturan.hospital.entity.enums.HospitalType;
import com.bturan.hospital.service.interfaces.HospitalService;
import com.bturan.hospital.utils.CacheNames;
import com.bturan.hospital.utils.RoleConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;

@RestController
@RequestMapping("/v1/hospitals")
@RequiredArgsConstructor
@Tag(name = "Hospital", description = "Hastane yönetimi")
public class HospitalController {

    private final HospitalService hospitalService;

    @GetMapping
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<HospitalResponse>> getAll() {
        return ResponseEntity.ok(hospitalService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<HospitalResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(hospitalService.getById(id));
    }

    @GetMapping("/city/{city}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<HospitalResponse>> getByCity(@PathVariable String city) {
        return ResponseEntity.ok(hospitalService.getByCity(city));
    }

    @GetMapping("/type/{type}")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<List<HospitalResponse>> getByType(@PathVariable HospitalType type) {
        return ResponseEntity.ok(hospitalService.getByType(type));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<HospitalResponse> create(@Valid @RequestBody HospitalCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hospitalService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<HospitalResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody HospitalUpdateRequest request) {
        return ResponseEntity.ok(hospitalService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hospitalService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
