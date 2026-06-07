package com.bturan.hospital.mapper;


import com.bturan.hospital.dto.Appointment.PrescriptionWriteRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;
import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class PrescriptionBusinessMapper {

    public Prescription toEntity(PrescriptionWriteRequest request,
                                 Patient patient, Doctor doctor, Medicine medicine) {
        return Prescription.builder()
                .patient(patient)
                .doctor(doctor)
                .medicine(medicine)
                .issueDate(request.issueDate())
                .expiryDate(request.expiryDate() != null
                        ? request.expiryDate()
                        : request.issueDate().plusMonths(3))
                .dosageInstruction(request.dosageInstruction())
                .durationDays(request.durationDays())
                .quantity(request.quantity())
                .status(PrescriptionStatus.ACTIVE)
                .notes(request.notes())
                .build();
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
