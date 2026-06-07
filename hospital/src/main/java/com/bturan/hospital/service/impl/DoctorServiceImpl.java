package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Doctor.DoctorCreateRequest;
import com.bturan.hospital.dto.Doctor.DoctorResponse;
import com.bturan.hospital.dto.Doctor.DoctorUpdateRequest;
import com.bturan.hospital.entity.Department;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.enums.EmploymentType;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.DoctorMapper;
import com.bturan.hospital.repository.DepartmentRepository;
import com.bturan.hospital.repository.DoctorRepository;
import com.bturan.hospital.service.interfaces.DoctorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final DoctorMapper doctorMapper;

    public DoctorServiceImpl(DoctorRepository doctorRepository,
                             DepartmentRepository departmentRepository,
                             DoctorMapper doctorMapper) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
        this.doctorMapper = doctorMapper;
    }

    @Override
    public DoctorResponse create(DoctorCreateRequest request) {
        if (doctorRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Bu e-posta ile kayıtlı doktor mevcut: " + request.email());
        }
        if (doctorRepository.existsByLicenseNumber(request.licenseNumber())) {
            throw new DuplicateResourceException("Bu lisans numarası ile kayıtlı doktor mevcut: " + request.licenseNumber());
        }
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Departman bulunamadı: " + request.departmentId()));
        return doctorMapper.toResponse(doctorRepository.save(doctorMapper.toEntity(request, department)));
    }

    @Override
    public DoctorResponse update(Long id, DoctorUpdateRequest request) {
        Doctor doctor = findByIdOrThrow(id);
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Departman bulunamadı: " + request.departmentId()));
        doctorMapper.updateEntity(doctor, request, department);
        return doctorMapper.toResponse(doctorRepository.save(doctor));
    }

    @Override
    public DoctorResponse getById(Long id) {
        return doctorMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public List<DoctorResponse> getAll() {
        return doctorMapper.toResponseList(doctorRepository.findAll());
    }

    @Override
    public List<DoctorResponse> getByDepartmentId(Long departmentId) {
        return doctorMapper.toResponseList(doctorRepository.findByDepartmentId(departmentId));
    }

    @Override
    public List<DoctorResponse> getByHospitalId(Long hospitalId) {
        return doctorMapper.toResponseList(doctorRepository.findByHospitalId(hospitalId));
    }

    @Override
    public List<DoctorResponse> getByEmploymentType(EmploymentType employmentType) {
        return doctorMapper.toResponseList(doctorRepository.findByEmploymentType(employmentType));
    }

    @Override
    public List<DoctorResponse> searchByName(String keyword) {
        return doctorMapper.toResponseList(doctorRepository.searchByName(keyword));
    }

    @Override
    public List<DoctorResponse> getBySpecialization(String specialization) {
        return doctorMapper.toResponseList(doctorRepository.findBySpecialization(specialization));
    }

    @Override
    public void delete(Long id) {
        doctorRepository.delete(findByIdOrThrow(id));
    }

    private Doctor findByIdOrThrow(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + id));
    }
}