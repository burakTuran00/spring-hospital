package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Patient.PatientCreateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.dto.Patient.PatientUpdateRequest;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.InsuranceType;

import java.util.List;

public interface PatientService {
    PatientResponse create(PatientCreateRequest request);
    PatientResponse update(Long id, PatientUpdateRequest request);
    PatientResponse getById(Long id);
    PatientResponse getByTcNo(String tcNo);
    List<PatientResponse> getAll();
    List<PatientResponse> getByCity(String city);
    List<PatientResponse> getByInsuranceType(InsuranceType insuranceType);
    void delete(Long id);
    PatientResponse getByEmail(String email);
    Patient findByIdOrThrow(Long id);

}
