package com.bturan.hospital.dto.Medicine;

import com.bturan.hospital.entity.enums.MedicineClass;
import java.time.LocalDateTime;

public record MedicineResponse(
        Long id,
        String name,
        String activeIngredient,
        String dosage,
        String form,
        String barcode,
        String manufacturer,
        MedicineClass medicineClass,
        String sideEffects,
        String storageConditions,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
