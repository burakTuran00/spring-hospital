package com.bturan.hospital.dto.Department;

import java.time.LocalDateTime;

public record DepartmentResponse(
        Long id,
        String name,
        String description,
        String phone,
        String location,
        Integer capacity,
        Long hospitalId,
        String hospitalName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
