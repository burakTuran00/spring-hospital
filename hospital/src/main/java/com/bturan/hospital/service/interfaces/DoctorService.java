package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Doctor.DoctorCreateRequest;
import com.bturan.hospital.dto.Doctor.DoctorResponse;
import com.bturan.hospital.dto.Doctor.DoctorUpdateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.enums.EmploymentType;

import java.util.List;

public interface DoctorService {
    DoctorResponse create(DoctorCreateRequest request);
    DoctorResponse update(Long id, DoctorUpdateRequest request);
    DoctorResponse getById(Long id);
    List<DoctorResponse> getAll();
    List<DoctorResponse> getByDepartmentId(Long departmentId);
    List<DoctorResponse> getByHospitalId(Long hospitalId);
    List<DoctorResponse> getByEmploymentType(EmploymentType employmentType);
    List<DoctorResponse> getBySpecialization(String specialization);
    void delete(Long id);
    List<DoctorResponse> getByDepartmentAndHospital(Long departmentId, Long hospitalId);
    DoctorResponse getByEmail(String email);
    List<PatientResponse> getPatientsByDoctorId(Long id);
    Doctor findByIdOrThrow(Long id);
}
