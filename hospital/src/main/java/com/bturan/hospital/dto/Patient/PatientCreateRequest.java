package com.bturan.hospital.dto.Patient;

import com.bturan.hospital.entity.enums.Gender;
import com.bturan.hospital.entity.enums.InsuranceType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record PatientCreateRequest(

        @NotBlank(message = "Ad boş olamaz")
        String firstName,

        @NotBlank(message = "Soyad boş olamaz")
        String lastName,

        @Size(min = 11, max = 11, message = "TC No 11 karakter olmalıdır")
        String tcNo,

        @Past(message = "Doğum tarihi geçmişte olmalıdır")
        LocalDate birthDate,

        String phone,

        @Email(message = "Geçerli bir e-posta adresi giriniz")
        String email,

        String address,
        String city,
        Gender gender,
        String bloodType,
        String allergies,
        String chronicDiseases,
        String emergencyContact,
        String emergencyContactPhone,
        InsuranceType insuranceType,
        String insuranceNumber
) {}
