package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Prescription.PrescriptionCreateRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.dto.Prescription.PrescriptionUpdateRequest;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.PrescriptionMapper;
import com.bturan.hospital.repository.DoctorRepository;
import com.bturan.hospital.repository.MedicineRepository;
import com.bturan.hospital.repository.PatientRepository;
import com.bturan.hospital.repository.PrescriptionRepository;
import com.bturan.hospital.service.interfaces.DoctorService;
import com.bturan.hospital.service.interfaces.MedicineService;
import com.bturan.hospital.service.interfaces.PatientService;
import com.bturan.hospital.service.interfaces.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final MedicineService medicineService;

    private final PrescriptionMapper prescriptionMapper;


    @Override
    public PrescriptionResponse create(PrescriptionCreateRequest request)
    {
        Patient patient = patientService.findByIdOrThrow(request.patientId());
        Doctor doctor = doctorService.findByIdOrThrow(request.doctorId());
        Medicine medicine = medicineService.findByIdOrThrow(request.medicineId());

        Prescription prescription = prescriptionMapper.toEntity(request, patient, doctor, medicine);
        return prescriptionMapper.toResponse(prescriptionRepository.save(prescription));
    }

    @Override
    public PrescriptionResponse update(Long id, PrescriptionUpdateRequest request) {
        Prescription prescription = findByIdOrThrow(id);
        prescriptionMapper.updateEntity(prescription, request);
        return prescriptionMapper.toResponse(prescriptionRepository.save(prescription));
    }

    @Override
    public PrescriptionResponse updateStatus(Long id, PrescriptionStatus status) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reçete bulunamadı: " + id));
        prescription.setStatus(status);
        return prescriptionMapper.toResponse(prescriptionRepository.save(prescription));
    }

    @Override
    public PrescriptionResponse getById(Long id) {
        return prescriptionMapper.toResponse(findByIdOrThrow(id));
    }

    @Override
    public List<PrescriptionResponse> getAll() {
        return prescriptionMapper.toResponseList(prescriptionRepository.findAll());
    }

    @Override
    public List<PrescriptionResponse> getByPatientId(Long patientId) {
        return prescriptionMapper.toResponseList(
                prescriptionRepository.findByPatientIdOrderByIssueDateDesc(patientId));
    }

    @Override
    public List<PrescriptionResponse> getByDoctorId(Long doctorId) {
        return prescriptionMapper.toResponseList(prescriptionRepository.findByDoctorId(doctorId));
    }

    @Override
    public List<PrescriptionResponse> getByStatus(PrescriptionStatus status) {
        return prescriptionMapper.toResponseList(prescriptionRepository.findByStatus(status));
    }

    @Override
    public List<PrescriptionResponse> getActiveByPatientId(Long patientId) {
        return prescriptionMapper.toResponseList(
                prescriptionRepository.findByPatientIdAndStatus(patientId, PrescriptionStatus.ACTIVE));
    }

    @Override
    public void delete(Long id) {
        prescriptionRepository.delete(findByIdOrThrow(id));
    }

    private Prescription findByIdOrThrow(Long id) {
        return prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reçete bulunamadı: " + id));
    }
}
