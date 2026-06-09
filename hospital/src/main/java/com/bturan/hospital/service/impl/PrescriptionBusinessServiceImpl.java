package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Appointment.PrescriptionWriteRequest;
import com.bturan.hospital.dto.Mail.MailDTO;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import com.bturan.hospital.mapper.PrescriptionBusinessMapper;
import com.bturan.hospital.repository.PrescriptionRepository;
import com.bturan.hospital.service.interfaces.*;
import com.bturan.hospital.utils.common.MailTemplates;
import com.bturan.hospital.utils.prescription.PrescriptionValidationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrescriptionBusinessServiceImpl implements PrescriptionBusinessService {

    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionBusinessMapper prescriptionBusinessMapper;

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final MedicineService medicineService;
    private final MailService mailService;


    @Override
    public PrescriptionResponse write(Long doctorId, PrescriptionWriteRequest request)
    {
        Doctor doctor = doctorService.findByIdOrThrow(doctorId);
        Patient patient = patientService.findByIdOrThrow(request.patientId());
        Medicine medicine = medicineService.findByIdOrThrow(request.medicineId());

        PrescriptionValidationUtil.validatePrescription(patient, medicine, request.expiryDate());

        Prescription prescription = prescriptionBusinessMapper.toEntity(request, patient, doctor, medicine);
        Prescription saved = prescriptionRepository.save(prescription);

        if (patient.getEmail() != null || !patient.getEmail().isBlank()) {
            mailService.send(MailDTO.builder()
                    .to(patient.getEmail())
                    .subject("Reçeteniz Hazır")
                    .template(MailTemplates.PRESCRIPTION_CREATED)
                    .variables(Map.of(
                            "patientName",patient.getFirstName() + " " + patient.getLastName(),
                            "doctorName",doctor.getTitle() + " " + doctor.getFirstName() + " " + doctor.getLastName(),
                            "medicineName",medicine.getName(),
                            "activeIngredient", medicine.getActiveIngredient(),
                            "issueDate", saved.getIssueDate().toString(),
                            "expiryDate", saved.getExpiryDate() != null ? saved.getExpiryDate().toString() : "",
                            "dosageInstruction", saved.getDosageInstruction() != null ? saved.getDosageInstruction() : "",
                            "durationDays", saved.getDurationDays() != null ? saved.getDurationDays() : 0,
                            "quantity", saved.getQuantity() != null ? saved.getQuantity() : 0,
                            "notes", saved.getNotes() != null ? saved.getNotes() : ""
                    ))
                    .build());
        }

        return prescriptionBusinessMapper.toResponse(saved);
    }

    @Override
    public List<PrescriptionResponse> getActivePrescriptions(Long patientId)
    {
        List<Prescription> prescriptions = prescriptionRepository.findByPatientIdAndStatus(patientId, PrescriptionStatus.ACTIVE);
        return prescriptionBusinessMapper.toResponseList(prescriptions);
    }

    @Override
    public void expireOutdatedPrescriptions() {
        List<Prescription> expired = prescriptionRepository.findExpiredActivePresciptions(LocalDate.now());
        expired.forEach(p -> p.setStatus(PrescriptionStatus.EXPIRED));
        prescriptionRepository.saveAll(expired);
        log.info("{} adet reçete EXPIRED durumuna getirildi.", expired.size());
    }
}
