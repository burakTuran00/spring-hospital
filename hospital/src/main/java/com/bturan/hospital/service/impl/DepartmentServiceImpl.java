package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Department.DepartmentCreateRequest;
import com.bturan.hospital.dto.Department.DepartmentResponse;
import com.bturan.hospital.dto.Department.DepartmentUpdateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.entity.Department;
import com.bturan.hospital.entity.Hospital;
import com.bturan.hospital.exception.custom.BusinessException;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.DepartmentMapper;
import com.bturan.hospital.repository.DepartmentRepository;
import com.bturan.hospital.service.interfaces.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    private final HospitalServiceImpl hospitalService;

    @Override
    public DepartmentResponse create(DepartmentCreateRequest request)
    {
        if (departmentRepository.existsByNameAndHospitalId(request.name(), request.hospitalId())) {
            throw new DuplicateResourceException("Bu hastanede aynı isimli departman mevcut: " + request.name());
        }

        Hospital hospital = hospitalService.findByIdOrThrow(request.hospitalId());

        Department department = departmentMapper.toEntity(request, hospital);
        departmentRepository.save(department);
        return departmentMapper.toResponse(department);
    }

    @Override
    public DepartmentResponse update(Long id, DepartmentUpdateRequest request) {
        Department department = findByIdOrThrow(id);
        departmentMapper.updateEntity(department, request);
        return departmentMapper.toResponse(departmentRepository.save(department));
    }

    @Override
    public List<HospitalResponse> getHospitalsByDepartmentId(Long departmentId) {
        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new BusinessException("Departman bulunamadı.", HttpStatus.NOT_FOUND));

        List<Department> sameDepartments = departmentRepository.findByName(dept.getName());

        return sameDepartments.stream()
                .map(d -> hospitalService.getById(d.getHospital().getId()))
                .collect(Collectors.toList());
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
    public void delete(Long id) {
        departmentRepository.delete(findByIdOrThrow(id));
    }

    @Override
    public DepartmentResponse getByDoctorId(Long doctorId) {
        return departmentMapper.toResponse(departmentRepository.findByDoctorsId(doctorId));
    }

    @Override
    public Department findByIdOrThrow(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Departman bulunamadı: " + id));
    }
}
