package com.bturan.hospital.dto.Doctor;


import com.bturan.hospital.entity.enums.EmploymentType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DoctorUpdateRequest(

        @NotBlank(message = "Ad boş olamaz")
        String firstName,

        @NotBlank(message = "Soyad boş olamaz")
        String lastName,

        @Email(message = "Geçerli bir e-posta adresi giriniz")
        String email,

        String phone,
        String title,
        String specialization,
        String licenseNumber,

        @Positive(message = "Deneyim yılı pozitif olmalıdır")
        Integer experienceYears,

        EmploymentType employmentType,

        @NotNull(message = "Departman ID boş olamaz")
        Long departmentId
) {}
