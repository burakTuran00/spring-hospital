package com.bturan.hospital.dto.Hospital;


import com.bturan.hospital.entity.enums.HospitalType;
import java.time.LocalDateTime;

public record HospitalResponse(
        Long id,
        String name,
        String city,
        String district,
        String address,
        String postalCode,
        String phone,
        String email,
        String website,
        String fax,
        HospitalType type,
        String taxNumber,
        Integer bedCapacity,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
