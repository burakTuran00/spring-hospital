package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Patient.PatientCreateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.dto.Patient.PatientUpdateRequest;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.InsuranceType;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.PatientMapper;
import com.bturan.hospital.repository.PatientRepository;
import com.bturan.hospital.service.interfaces.PatientService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientServiceImpl(PatientRepository patientRepository, PatientMapper patientMapper) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
    }

    @Override
    public PatientResponse create(PatientCreateRequest request) {
        if (patientRepository.existsByTcNo(request.tcNo())) {
            throw new DuplicateResourceException("Bu TC No ile kayıtlı hasta mevcut: " + request.tcNo());
        }
        return patientMapper.toResponse(patientRepository.save(patientMapper.toEntity(request)));
    }

    @Override
    public PatientResponse update(Long id, PatientUpdateRequest request) {
        Patient patient = findByIdOrThrow(id);
        patientMapper.updateEntity(patient, request);
        return patientMapper.toResponse(patientRepository.save(patient));
    }

    @Override
    public PatientResponse getById(Long id) {
        return patientMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public PatientResponse getByTcNo(String tcNo) {
        return patientMapper.toResponse(patientRepository.findByTcNo(tcNo)
                .orElseThrow(() -> new RuntimeException("Hasta bulunamadı: " + tcNo)));
    }

    @Override
    public List<PatientResponse> getAll() {
        return patientMapper.toResponseList(patientRepository.findAll());
    }

    @Override
    public List<PatientResponse> getByCity(String city) {
        return patientMapper.toResponseList(patientRepository.findByCityIgnoreCase(city));
    }

    @Override
    public List<PatientResponse> getByInsuranceType(InsuranceType insuranceType) {
        return patientMapper.toResponseList(patientRepository.findByInsuranceType(insuranceType));
    }

    @Override
    public List<PatientResponse> searchByName(String keyword) {
        return patientMapper.toResponseList(patientRepository.searchByName(keyword));
    }

    @Override
    public void delete(Long id) {
        patientRepository.delete(findByIdOrThrow(id));
    }

    private Patient findByIdOrThrow(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı: " + id));
    }
}
