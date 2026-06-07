package com.bturan.hospital.dto.Medicine;

import com.bturan.hospital.entity.enums.MedicineClass;
import jakarta.validation.constraints.NotBlank;

public record MedicineUpdateRequest(

        @NotBlank(message = "İlaç adı boş olamaz")
        String name,

        @NotBlank(message = "Etken madde boş olamaz")
        String activeIngredient,

        String dosage,
        String form,
        String barcode,
        String manufacturer,
        MedicineClass medicineClass,
        String sideEffects,
        String storageConditions
) {}
