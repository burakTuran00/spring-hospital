package com.bturan.hospital.entity;

import com.bturan.hospital.entity.enums.MedicineClass;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicines")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Medicine extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String activeIngredient;

    private String dosage;
    private String form;
    private String barcode;
    private String manufacturer;

    @Enumerated(EnumType.STRING)
    private MedicineClass medicineClass;

    private String sideEffects;
    private String storageConditions;
}
