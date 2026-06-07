package com.bturan.hospital.mapper;


import com.bturan.hospital.dto.Prescription.PrescriptionCreateRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.dto.Prescription.PrescriptionUpdateRequest;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PrescriptionMapper {

    public Prescription toEntity(PrescriptionCreateRequest request,
                                 Patient patient, Doctor doctor, Medicine medicine) {
        return Prescription.builder()
                .patient(patient)
                .doctor(doctor)
                .medicine(medicine)
                .issueDate(request.issueDate())
                .expiryDate(request.expiryDate())
                .dosageInstruction(request.dosageInstruction())
                .durationDays(request.durationDays())
                .quantity(request.quantity())
                .status(PrescriptionStatus.ACTIVE)
                .notes(request.notes())
                .build();
    }

    public void updateEntity(Prescription prescription, PrescriptionUpdateRequest request) {
        prescription.setExpiryDate(request.expiryDate());
        prescription.setDosageInstruction(request.dosageInstruction());
        prescription.setDurationDays(request.durationDays());
        prescription.setQuantity(request.quantity());
        prescription.setStatus(request.status());
        prescription.setNotes(request.notes());
    }

    public PrescriptionResponse toResponse(Prescription p) {
        return new PrescriptionResponse(
                p.getId(),
                p.getPatient().getId(),
                p.getPatient().getFirstName() + " " + p.getPatient().getLastName(),
                p.getDoctor().getId(),
                p.getDoctor().getFirstName() + " " + p.getDoctor().getLastName(),
                p.getMedicine().getId(),
                p.getMedicine().getName(),
                p.getMedicine().getActiveIngredient(),
                p.getIssueDate(), p.getExpiryDate(),
                p.getDosageInstruction(), p.getDurationDays(), p.getQuantity(),
                p.getStatus(), p.getNotes(),
                p.getCreatedAt(), p.getUpdatedAt()
        );
    }

    public List<PrescriptionResponse> toResponseList(List<Prescription> prescriptions) {
        return prescriptions.stream().map(this::toResponse).toList();
    }
}
