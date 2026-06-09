package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Department.DepartmentCreateRequest;
import com.bturan.hospital.dto.Department.DepartmentResponse;
import com.bturan.hospital.dto.Department.DepartmentUpdateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.entity.Department;

import java.util.List;

public interface DepartmentService {
    DepartmentResponse create(DepartmentCreateRequest request);
    DepartmentResponse update(Long id, DepartmentUpdateRequest request);
    DepartmentResponse getById(Long id);
    List<DepartmentResponse> getAll();
    List<DepartmentResponse> getByHospitalId(Long hospitalId);
    void delete(Long id);
    DepartmentResponse getByDoctorId(Long doctorId);
    Department findByIdOrThrow(Long id);
    List<HospitalResponse> getHospitalsByDepartmentId(Long id);
}
