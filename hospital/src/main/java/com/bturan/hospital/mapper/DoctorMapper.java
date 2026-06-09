package com.bturan.hospital.mapper;

import com.bturan.hospital.dto.Doctor.DoctorCreateRequest;
import com.bturan.hospital.dto.Doctor.DoctorResponse;
import com.bturan.hospital.dto.Doctor.DoctorUpdateRequest;
import com.bturan.hospital.entity.Department;
import com.bturan.hospital.entity.Doctor;
import org.springframework.stereotype.Component;

@Component
public class DoctorMapper implements BaseMapper<Doctor, DoctorResponse>{

    public Doctor toEntity(DoctorCreateRequest request, Department department) {
        return Doctor.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .title(request.title())
                .specialization(request.specialization())
                .licenseNumber(request.licenseNumber())
                .experienceYears(request.experienceYears())
                .employmentType(request.employmentType())
                .department(department)
                .build();
    }

    public void updateEntity(Doctor doctor, DoctorUpdateRequest request, Department department) {
        doctor.setFirstName(request.firstName());
        doctor.setLastName(request.lastName());
        doctor.setEmail(request.email());
        doctor.setPhone(request.phone());
        doctor.setTitle(request.title());
        doctor.setSpecialization(request.specialization());
        doctor.setLicenseNumber(request.licenseNumber());
        doctor.setExperienceYears(request.experienceYears());
        doctor.setEmploymentType(request.employmentType());
        doctor.setDepartment(department);
    }

    @Override
    public DoctorResponse toResponse(Doctor d) {
        return new DoctorResponse(
                d.getId(),
                d.getFirstName(),
                d.getLastName(),
                d.getEmail(),
                d.getPhone(),
                d.getTitle(),
                d.getSpecialization(),
                d.getLicenseNumber(),
                d.getExperienceYears(),
                d.getEmploymentType(),
                d.getDepartment().getId(),
                d.getDepartment().getName(),
                d.getDepartment().getHospital().getId(),
                d.getDepartment().getHospital().getName(),
                d.getCreatedAt(), d.getUpdatedAt()
        );
    }
}
