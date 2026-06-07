package com.bturan.hospital.entity;

import com.bturan.hospital.entity.enums.PrescriptionStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "prescriptions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Prescription extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "medicine_id", nullable = false)
    private Medicine medicine;

    @Column(nullable = false)
    private LocalDate issueDate;

    private LocalDate expiryDate;
    private String dosageInstruction;
    private Short durationDays;
    private Short quantity;

    @Enumerated(EnumType.STRING)
    private PrescriptionStatus status;

    private String notes;
}
