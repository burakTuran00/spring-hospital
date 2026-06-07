package com.bturan.hospital.entity;

import com.bturan.hospital.entity.enums.HospitalType;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "hospitals")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Hospital extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String city;
    private String district;
    private String address;
    private String postalCode;

    private String phone;
    private String email;
    private String website;
    private String fax;

    @Enumerated(EnumType.STRING)
    private HospitalType type;

    private String taxNumber;
    private Integer bedCapacity;

    @JsonManagedReference
    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    private List<Department> departments;
}
