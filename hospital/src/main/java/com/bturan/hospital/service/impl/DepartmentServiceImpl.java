package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Department.DepartmentCreateRequest;
import com.bturan.hospital.dto.Department.DepartmentResponse;
import com.bturan.hospital.dto.Department.DepartmentUpdateRequest;
import com.bturan.hospital.entity.Department;
import com.bturan.hospital.entity.Hospital;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.DepartmentMapper;
import com.bturan.hospital.repository.DepartmentRepository;
import com.bturan.hospital.repository.HospitalRepository;
import com.bturan.hospital.service.interfaces.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final HospitalRepository hospitalRepository;
    private final DepartmentMapper departmentMapper;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository,
                                 HospitalRepository hospitalRepository,
                                 DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.hospitalRepository = hospitalRepository;
        this.departmentMapper = departmentMapper;
    }

    @Override
    public DepartmentResponse create(DepartmentCreateRequest request) {
        if (departmentRepository.existsByNameAndHospitalId(request.name(), request.hospitalId())) {
            throw new DuplicateResourceException("Bu hastanede aynı isimli departman mevcut: " + request.name());
        }
        Hospital hospital = hospitalRepository.findById(request.hospitalId())
                .orElseThrow(() -> new ResourceNotFoundException("Hastane bulunamadı: " + request.hospitalId()));
        return departmentMapper.toResponse(departmentRepository.save(departmentMapper.toEntity(request, hospital)));
    }

    @Override
    public DepartmentResponse update(Long id, DepartmentUpdateRequest request) {
        Department department = findByIdOrThrow(id);
        departmentMapper.updateEntity(department, request);
        return departmentMapper.toResponse(departmentRepository.save(department));
    }

    @Override
    public DepartmentResponse getById(Long id) {
        return departmentMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public List<DepartmentResponse> getAll() {
        return departmentMapper.toResponseList(departmentRepository.findAll());
    }

    @Override
    public List<DepartmentResponse> getByHospitalId(Long hospitalId) {
        return departmentMapper.toResponseList(departmentRepository.findByHospitalIdOrderByName(hospitalId));
    }

    @Override
    public List<DepartmentResponse> search(String keyword) {
        return departmentMapper.toResponseList(departmentRepository.searchByName(keyword));
    }

    @Override
    public void delete(Long id) {
        departmentRepository.delete(findByIdOrThrow(id));
    }

    @Override
    public DepartmentResponse getByDoctorId(Long doctorId) {
        return departmentMapper.toResponse(departmentRepository.findByDoctorsId(doctorId));
    }

    private Department findByIdOrThrow(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departman bulunamadı: " + id));
    }
}
