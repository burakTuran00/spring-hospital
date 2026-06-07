package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Medicine.MedicineCreateRequest;
import com.bturan.hospital.dto.Medicine.MedicineResponse;
import com.bturan.hospital.dto.Medicine.MedicineUpdateRequest;
import com.bturan.hospital.entity.enums.MedicineClass;
import com.bturan.hospital.service.interfaces.MedicineService;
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
@RequestMapping("/v1/medicines")
@RequiredArgsConstructor
@Tag(name = "Medicine", description = "İlaç yönetimi")
public class MedicineController {

    private final MedicineService medicineService;

    @GetMapping
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<MedicineResponse>> getAll() {
        return ResponseEntity.ok(medicineService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<MedicineResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(medicineService.getById(id));
    }

    @GetMapping("/class/{medicineClass}")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<MedicineResponse>> getByMedicineClass(
            @PathVariable MedicineClass medicineClass) {
        return ResponseEntity.ok(medicineService.getByMedicineClass(medicineClass));
    }

    @GetMapping("/search")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<MedicineResponse>> searchByName(@RequestParam String keyword) {
        return ResponseEntity.ok(medicineService.searchByName(keyword));
    }

    @GetMapping("/ingredient")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<List<MedicineResponse>> getByActiveIngredient(
            @RequestParam String ingredient) {
        return ResponseEntity.ok(medicineService.getByActiveIngredient(ingredient));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<MedicineResponse> create(
            @Valid @RequestBody MedicineCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicineService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<MedicineResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody MedicineUpdateRequest request) {
        return ResponseEntity.ok(medicineService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(RoleConstants.ADMIN_ONLY)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        medicineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
