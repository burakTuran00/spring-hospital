package com.bturan.hospital.dto.Hospital;

import com.bturan.hospital.entity.enums.HospitalType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record HospitalUpdateRequest(

        @NotBlank(message = "Hastane adı boş olamaz")
        String name,

        String city,
        String district,
        String address,
        String postalCode,

        String phone,

        @Email(message = "Geçerli bir e-posta adresi giriniz")
        String email,

        String website,
        String fax,

        HospitalType type,
        String taxNumber,

        @Positive(message = "Yatak kapasitesi pozitif olmalıdır")
        Integer bedCapacity
) {}
