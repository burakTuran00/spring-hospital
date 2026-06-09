package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Doctor.DoctorCreateRequest;
import com.bturan.hospital.dto.Doctor.DoctorResponse;
import com.bturan.hospital.dto.Doctor.DoctorUpdateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.entity.Department;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.enums.EmploymentType;
import com.bturan.hospital.exception.custom.BusinessException;
import com.bturan.hospital.exception.custom.DuplicateResourceException;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.DoctorMapper;
import com.bturan.hospital.repository.DoctorRepository;
import com.bturan.hospital.service.interfaces.AppointmentService;
import com.bturan.hospital.service.interfaces.DepartmentService;
import com.bturan.hospital.service.interfaces.DoctorService;
import com.bturan.hospital.service.interfaces.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentService departmentService;
    private final DoctorMapper doctorMapper;
    private final AppointmentService appointmentService;
    private final PatientService patientService;

    @Override
    public DoctorResponse create(DoctorCreateRequest request)
    {
        if (doctorRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Bu e-posta ile kayıtlı doktor mevcut: " + request.email());
        }
        if (doctorRepository.existsByLicenseNumber(request.licenseNumber())) {
            throw new DuplicateResourceException("Bu lisans numarası ile kayıtlı doktor mevcut: " + request.licenseNumber());
        }
        Department department = departmentService.findByIdOrThrow(request.departmentId());

        Doctor doctor = doctorMapper.toEntity(request, department);
        return doctorMapper.toResponse(doctorRepository.save(doctor));
    }

    @Override
    public DoctorResponse update(Long id, DoctorUpdateRequest request) {
        Doctor doctor = findByIdOrThrow(id);
        Department department = departmentService.findByIdOrThrow(request.departmentId());
        doctorMapper.updateEntity(doctor, request, department);
        return doctorMapper.toResponse(doctorRepository.save(doctor));
    }

    @Override
    public List<DoctorResponse> getByDepartmentAndHospital(Long departmentId, Long hospitalId) {
        return doctorRepository.findByDepartmentIdAndDepartmentHospitalId(departmentId, hospitalId)
                .stream()
                .map(doctorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorResponse getByEmail(String email) {
        try
        {
            String decodedEmail = java.net.URLDecoder.decode(email, java.nio.charset.StandardCharsets.UTF_8);
            Doctor doctor = doctorRepository.findByEmail(decodedEmail)
                    .orElseThrow(() -> new BusinessException("Doktor bulunamadı.", HttpStatus.NOT_FOUND));
            return doctorMapper.toResponse(doctor);
        }
        catch (Exception e) {
            throw new BusinessException("E-posta adresi çözümlenirken hata oluştu.", HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    public List<PatientResponse> getPatientsByDoctorId(Long doctorId) {
        return appointmentService.getByDoctorId(doctorId)
                .stream()
                .map(a -> patientService.getById(a.patientId()))
                .distinct()
                .collect(Collectors.toList());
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
    public List<DoctorResponse> getBySpecialization(String specialization) {
        return doctorMapper.toResponseList(doctorRepository.findBySpecialization(specialization));
    }

    @Override
    public void delete(Long id) {
        doctorRepository.delete(findByIdOrThrow(id));
    }

    @Override
    public Doctor findByIdOrThrow(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + id));
    }
}