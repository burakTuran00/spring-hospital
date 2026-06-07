package com.bturan.hospital.mapper;

import com.bturan.hospital.dto.Department.DepartmentCreateRequest;
import com.bturan.hospital.dto.Department.DepartmentResponse;
import com.bturan.hospital.dto.Department.DepartmentUpdateRequest;
import com.bturan.hospital.entity.Department;
import com.bturan.hospital.entity.Hospital;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DepartmentMapper {

    public Department toEntity(DepartmentCreateRequest request, Hospital hospital) {
        return Department.builder()
                .name(request.name())
                .description(request.description())
                .phone(request.phone())
                .location(request.location())
                .capacity(request.capacity())
                .hospital(hospital)
                .build();
    }

    public void updateEntity(Department department, DepartmentUpdateRequest request) {
        department.setName(request.name());
        department.setDescription(request.description());
        department.setPhone(request.phone());
        department.setLocation(request.location());
        department.setCapacity(request.capacity());
    }

    public DepartmentResponse toResponse(Department d) {
        return new DepartmentResponse(
                d.getId(), d.getName(), d.getDescription(), d.getPhone(),
                d.getLocation(), d.getCapacity(),
                d.getHospital().getId(), d.getHospital().getName(),
                d.getCreatedAt(), d.getUpdatedAt()
        );
    }

    public List<DepartmentResponse> toResponseList(List<Department> departments) {
        return departments.stream().map(this::toResponse).toList();
    }
}
