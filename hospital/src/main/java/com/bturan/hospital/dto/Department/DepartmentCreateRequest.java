package com.bturan.hospital.dto.Department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DepartmentCreateRequest(

        @NotBlank(message = "Departman adı boş olamaz")
        String name,

        String description,
        String phone,
        String location,

        @Positive(message = "Kapasite pozitif olmalıdır")
        Integer capacity,

        @NotNull(message = "Hastane ID boş olamaz")
        Long hospitalId
) {}
