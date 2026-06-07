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
import com.bturan.hospital.service.interfaces.PrescriptionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final MedicineRepository medicineRepository;
    private final PrescriptionMapper prescriptionMapper;

    public PrescriptionServiceImpl(PrescriptionRepository prescriptionRepository,
                                   PatientRepository patientRepository,
                                   DoctorRepository doctorRepository,
                                   MedicineRepository medicineRepository,
                                   PrescriptionMapper prescriptionMapper) {
        this.prescriptionRepository = prescriptionRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.medicineRepository = medicineRepository;
        this.prescriptionMapper = prescriptionMapper;
    }

    @Override
    public PrescriptionResponse create(PrescriptionCreateRequest request) {
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı: " + request.patientId()));
        Doctor doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + request.doctorId()));
        Medicine medicine = medicineRepository.findById(request.medicineId())
                .orElseThrow(() -> new ResourceNotFoundException("İlaç bulunamadı: " + request.medicineId()));
        return prescriptionMapper.toResponse(
                prescriptionRepository.save(prescriptionMapper.toEntity(request, patient, doctor, medicine)));
    }

    @Override
    public PrescriptionResponse update(Long id, PrescriptionUpdateRequest request) {
        Prescription prescription = findByIdOrThrow(id);
        prescriptionMapper.updateEntity(prescription, request);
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
