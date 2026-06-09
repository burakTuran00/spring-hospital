package com.bturan.hospital.utils.doctor;


import com.bturan.hospital.dto.Auth.RegisterRequest;
import com.bturan.hospital.dto.Doctor.DoctorCreateRequest;
import com.bturan.hospital.entity.enums.EmploymentType;
import org.springframework.stereotype.Component;

@Component
public class DoctorUtil {

    public DoctorCreateRequest fromRegisterRequest(RegisterRequest request) {
        return new DoctorCreateRequest(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.phone(),
                null,
                null,
                null,
                null,
                null,
                request.departmentId()
        );
    }


    public DoctorCreateRequest toDoctorRequest(RegisterRequest r) {
        return new DoctorCreateRequest(
                r.firstName(),
                r.lastName(),
                r.email(),
                r.phone(),
                r.title(),
                r.specialization(),
                r.licenseNumber(),
                r.experienceYears(),
                r.employmentType() != null ? EmploymentType.valueOf(r.employmentType()) : null,
                r.departmentId()
        );
    }
}
