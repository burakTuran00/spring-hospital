package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Hospital.HospitalCreateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.dto.Hospital.HospitalUpdateRequest;
import com.bturan.hospital.entity.Hospital;
import com.bturan.hospital.entity.enums.HospitalType;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.HospitalMapper;
import com.bturan.hospital.repository.HospitalRepository;
import com.bturan.hospital.service.interfaces.HospitalService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;
    private final HospitalMapper hospitalMapper;

    public HospitalServiceImpl(HospitalRepository hospitalRepository, HospitalMapper hospitalMapper) {
        this.hospitalRepository = hospitalRepository;
        this.hospitalMapper = hospitalMapper;
    }

    @Override
    public HospitalResponse create(HospitalCreateRequest request) {
        if (hospitalRepository.existsByName(request.name())) {
            throw new DuplicateResourceException("Bu isimde bir hastane zaten mevcut: " + request.name());
        }
        return hospitalMapper.toResponse(hospitalRepository.save(hospitalMapper.toEntity(request)));
    }

    @Override
    public HospitalResponse update(Long id, HospitalUpdateRequest request) {
        Hospital hospital = findByIdOrThrow(id);
        hospitalMapper.updateEntity(hospital, request);
        return hospitalMapper.toResponse(hospitalRepository.save(hospital));
    }

    @Override
    public HospitalResponse getById(Long id) {
        return hospitalMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public List<HospitalResponse> getAll() {
        return hospitalMapper.toResponseList(hospitalRepository.findAll());
    }

    @Override
    public List<HospitalResponse> getByCity(String city) {
        return hospitalMapper.toResponseList(hospitalRepository.findByCityIgnoreCase(city));
    }

    @Override
    public List<HospitalResponse> getByType(HospitalType type) {
        return hospitalMapper.toResponseList(hospitalRepository.findByType(type));
    }

    @Override
    public void delete(Long id) {
        hospitalRepository.delete(findByIdOrThrow(id));
    }

    private Hospital findByIdOrThrow(Long id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hastane bulunamadı: " + id));
    }
}