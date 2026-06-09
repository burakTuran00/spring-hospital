package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Prescription.PrescriptionCreateRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.dto.Prescription.PrescriptionUpdateRequest;
import com.bturan.hospital.entity.enums.PrescriptionStatus;

import java.util.List;

public interface PrescriptionService {
    PrescriptionResponse create(PrescriptionCreateRequest request);
    PrescriptionResponse update(Long id, PrescriptionUpdateRequest request);
    PrescriptionResponse getById(Long id);
    List<PrescriptionResponse> getAll();
    List<PrescriptionResponse> getByPatientId(Long patientId);
    List<PrescriptionResponse> getByDoctorId(Long doctorId);
    List<PrescriptionResponse> getByStatus(PrescriptionStatus status);
    List<PrescriptionResponse> getActiveByPatientId(Long patientId);
    void delete(Long id);

    PrescriptionResponse updateStatus(Long id, PrescriptionStatus status);
}
