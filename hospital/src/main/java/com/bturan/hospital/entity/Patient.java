package com.bturan.hospital.entity;

import com.bturan.hospital.entity.enums.Gender;
import com.bturan.hospital.entity.enums.InsuranceType;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patients")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Patient extends BaseEntity {

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true)
    private String tcNo;

    private LocalDate birthDate;
    private String phone;
    private String email;
    private String address;
    private String city;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String bloodType;
    private String allergies;
    private String chronicDiseases;
    private String emergencyContact;
    private String emergencyContactPhone;

    @Enumerated(EnumType.STRING)
    private InsuranceType insuranceType;

    private String insuranceNumber;

    @JsonManagedReference
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Appointment> appointments;

    @JsonManagedReference
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Prescription> prescriptions;
}
