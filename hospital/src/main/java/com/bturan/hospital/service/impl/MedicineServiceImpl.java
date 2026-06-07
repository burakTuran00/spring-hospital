package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Medicine.MedicineCreateRequest;
import com.bturan.hospital.dto.Medicine.MedicineResponse;
import com.bturan.hospital.dto.Medicine.MedicineUpdateRequest;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.enums.MedicineClass;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.MedicineMapper;
import com.bturan.hospital.repository.MedicineRepository;
import com.bturan.hospital.service.interfaces.MedicineService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;
    private final MedicineMapper medicineMapper;

    public MedicineServiceImpl(MedicineRepository medicineRepository, MedicineMapper medicineMapper) {
        this.medicineRepository = medicineRepository;
        this.medicineMapper = medicineMapper;
    }

    @Override
    public MedicineResponse create(MedicineCreateRequest request) {
        if (medicineRepository.existsByName(request.name())) {
            throw new DuplicateResourceException("Bu isimde bir ilaç zaten mevcut: " + request.name());
        }
        return medicineMapper.toResponse(medicineRepository.save(medicineMapper.toEntity(request)));
    }

    @Override
    public MedicineResponse update(Long id, MedicineUpdateRequest request) {
        Medicine medicine = findByIdOrThrow(id);
        medicineMapper.updateEntity(medicine, request);
        return medicineMapper.toResponse(medicineRepository.save(medicine));
    }

    @Override
    public MedicineResponse getById(Long id) {
        return medicineMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public List<MedicineResponse> getAll() {
        return medicineMapper.toResponseList(medicineRepository.findAll());
    }

    @Override
    public List<MedicineResponse> getByMedicineClass(MedicineClass medicineClass) {
        return medicineMapper.toResponseList(medicineRepository.findByMedicineClass(medicineClass));
    }

    @Override
    public List<MedicineResponse> searchByName(String keyword) {
        return medicineMapper.toResponseList(medicineRepository.searchByName(keyword));
    }

    @Override
    public List<MedicineResponse> getByActiveIngredient(String ingredient) {
        return medicineMapper.toResponseList(medicineRepository.findByActiveIngredient(ingredient));
    }

    @Override
    public void delete(Long id) {
        medicineRepository.delete(findByIdOrThrow(id));
    }

    private Medicine findByIdOrThrow(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("İlaç bulunamadı: " + id));
    }
}
