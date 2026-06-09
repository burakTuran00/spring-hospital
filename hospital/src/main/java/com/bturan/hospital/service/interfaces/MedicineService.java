package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Medicine.MedicineCreateRequest;
import com.bturan.hospital.dto.Medicine.MedicineResponse;
import com.bturan.hospital.dto.Medicine.MedicineUpdateRequest;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.enums.MedicineClass;

import java.util.List;

public interface MedicineService {
    MedicineResponse create(MedicineCreateRequest request);
    MedicineResponse update(Long id, MedicineUpdateRequest request);
    MedicineResponse getById(Long id);
    List<MedicineResponse> getAll();
    List<MedicineResponse> getByMedicineClass(MedicineClass medicineClass);
    List<MedicineResponse> searchByName(String keyword);
    List<MedicineResponse> getByActiveIngredient(String ingredient);
    void delete(Long id);
    Medicine findByIdOrThrow(Long id);
}

