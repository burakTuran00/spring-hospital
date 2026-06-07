package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Appointment.PrescriptionWriteRequest;
import com.bturan.hospital.dto.Mail.MailDTO;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import com.bturan.hospital.exception.custom.ResourceNotFoundException;
import com.bturan.hospital.mapper.PrescriptionBusinessMapper;
import com.bturan.hospital.repository.DoctorRepository;
import com.bturan.hospital.repository.MedicineRepository;
import com.bturan.hospital.repository.PatientRepository;
import com.bturan.hospital.repository.PrescriptionRepository;
import com.bturan.hospital.service.interfaces.MailService;
import com.bturan.hospital.service.interfaces.PrescriptionBusinessService;
import com.bturan.hospital.utils.MailTemplates;
import com.bturan.hospital.utils.PrescriptionValidationUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class PrescriptionBusinessServiceImpl implements PrescriptionBusinessService {

    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final MedicineRepository medicineRepository;
    private final PrescriptionBusinessMapper prescriptionBusinessMapper;
    private final MailService mailService;

    public PrescriptionBusinessServiceImpl(PrescriptionRepository prescriptionRepository,
                                           PatientRepository patientRepository,
                                           DoctorRepository doctorRepository,
                                           MedicineRepository medicineRepository,
                                           PrescriptionBusinessMapper prescriptionBusinessMapper, MailService mailService) {
        this.prescriptionRepository = prescriptionRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.medicineRepository = medicineRepository;
        this.prescriptionBusinessMapper = prescriptionBusinessMapper;
        this.mailService = mailService;
    }

    @Override
    public PrescriptionResponse write(Long doctorId, PrescriptionWriteRequest request) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadı: " + doctorId));
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı: " + request.patientId()));
        Medicine medicine = medicineRepository.findById(request.medicineId())
                .orElseThrow(() -> new ResourceNotFoundException("İlaç bulunamadı: " + request.medicineId()));

        PrescriptionValidationUtil.validatePrescription(patient, medicine, request.expiryDate());

        Prescription prescription = prescriptionBusinessMapper.toEntity(request, patient, doctor, medicine);
        Prescription saved = prescriptionRepository.save(prescription);

        // Mail gönder
        if (patient.getEmail() != null) {
            mailService.send(MailDTO.builder()
                    .to(patient.getEmail())
                    .subject("Reçeteniz Hazır")
                    .template(MailTemplates.PRESCRIPTION_CREATED)
                    .variables(Map.of(
                            "patientName",       patient.getFirstName() + " " + patient.getLastName(),
                            "doctorName",        doctor.getTitle() + " " + doctor.getFirstName() + " " + doctor.getLastName(),
                            "medicineName",      medicine.getName(),
                            "activeIngredient",  medicine.getActiveIngredient(),
                            "issueDate",         saved.getIssueDate().toString(),
                            "expiryDate",        saved.getExpiryDate() != null ? saved.getExpiryDate().toString() : "",
                            "dosageInstruction", saved.getDosageInstruction() != null ? saved.getDosageInstruction() : "",
                            "durationDays",      saved.getDurationDays() != null ? saved.getDurationDays() : 0,
                            "quantity",          saved.getQuantity() != null ? saved.getQuantity() : 0,
                            "notes",             saved.getNotes() != null ? saved.getNotes() : ""
                    ))
                    .build());
        }

        return prescriptionBusinessMapper.toResponse(saved);
    }

    @Override
    public List<PrescriptionResponse> getActivePrescriptions(Long patientId) {
        patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadı: " + patientId));
        return prescriptionBusinessMapper.toResponseList(
                prescriptionRepository.findByPatientIdAndStatus(patientId, PrescriptionStatus.ACTIVE));
    }

    @Override
    @Scheduled(cron = "0 0 0 * * *")
    public void expireOutdatedPrescriptions() {
        List<Prescription> expired = prescriptionRepository.findExpiredActivePresciptions(LocalDate.now());
        expired.forEach(p -> p.setStatus(PrescriptionStatus.EXPIRED));
        prescriptionRepository.saveAll(expired);
        log.info("{} adet reçete EXPIRED durumuna getirildi.", expired.size());
    }
}
