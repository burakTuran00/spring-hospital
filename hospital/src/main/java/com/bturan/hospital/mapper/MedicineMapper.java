package com.bturan.hospital.mapper;


import com.bturan.hospital.dto.Medicine.MedicineCreateRequest;
import com.bturan.hospital.dto.Medicine.MedicineResponse;
import com.bturan.hospital.dto.Medicine.MedicineUpdateRequest;
import com.bturan.hospital.entity.Medicine;
import org.springframework.stereotype.Component;

@Component
public class MedicineMapper implements BaseMapper<Medicine, MedicineResponse>{

    public Medicine toEntity(MedicineCreateRequest request) {
        return Medicine.builder()
                .name(request.name())
                .activeIngredient(request.activeIngredient())
                .dosage(request.dosage())
                .form(request.form())
                .barcode(request.barcode())
                .manufacturer(request.manufacturer())
                .medicineClass(request.medicineClass())
                .sideEffects(request.sideEffects())
                .storageConditions(request.storageConditions())
                .build();
    }

    public void updateEntity(Medicine medicine, MedicineUpdateRequest request) {
        medicine.setName(request.name());
        medicine.setActiveIngredient(request.activeIngredient());
        medicine.setDosage(request.dosage());
        medicine.setForm(request.form());
        medicine.setBarcode(request.barcode());
        medicine.setManufacturer(request.manufacturer());
        medicine.setMedicineClass(request.medicineClass());
        medicine.setSideEffects(request.sideEffects());
        medicine.setStorageConditions(request.storageConditions());
    }

    @Override
    public MedicineResponse toResponse(Medicine m) {
        return new MedicineResponse(
                m.getId(),
                m.getName(),
                m.getActiveIngredient(),
                m.getDosage(),
                m.getForm(),
                m.getBarcode(),
                m.getManufacturer(),
                m.getMedicineClass(),
                m.getSideEffects(),
                m.getStorageConditions(),
                m.getCreatedAt(),
                m.getUpdatedAt()
        );
    }
}
