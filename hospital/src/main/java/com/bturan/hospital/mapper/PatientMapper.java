package com.bturan.hospital.mapper;

import com.bturan.hospital.dto.Patient.PatientCreateRequest;
import com.bturan.hospital.dto.Patient.PatientResponse;
import com.bturan.hospital.dto.Patient.PatientUpdateRequest;
import com.bturan.hospital.entity.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper implements BaseMapper<Patient, PatientResponse> {

    public Patient toEntity(PatientCreateRequest request) {
        return Patient.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .tcNo(request.tcNo())
                .birthDate(request.birthDate())
                .phone(request.phone())
                .email(request.email())
                .address(request.address())
                .city(request.city())
                .gender(request.gender())
                .bloodType(request.bloodType())
                .allergies(request.allergies())
                .chronicDiseases(request.chronicDiseases())
                .emergencyContact(request.emergencyContact())
                .emergencyContactPhone(request.emergencyContactPhone())
                .insuranceType(request.insuranceType())
                .insuranceNumber(request.insuranceNumber())
                .build();
    }

    public void updateEntity(Patient patient, PatientUpdateRequest request) {
        patient.setFirstName(request.firstName());
        patient.setLastName(request.lastName());
        patient.setBirthDate(request.birthDate());
        patient.setPhone(request.phone());
        patient.setEmail(request.email());
        patient.setAddress(request.address());
        patient.setCity(request.city());
        patient.setGender(request.gender());
        patient.setBloodType(request.bloodType());
        patient.setAllergies(request.allergies());
        patient.setChronicDiseases(request.chronicDiseases());
        patient.setEmergencyContact(request.emergencyContact());
        patient.setEmergencyContactPhone(request.emergencyContactPhone());
        patient.setInsuranceType(request.insuranceType());
        patient.setInsuranceNumber(request.insuranceNumber());
    }

    @Override
    public PatientResponse toResponse(Patient p) {
        return new PatientResponse(
                p.getId(),
                p.getFirstName(),
                p.getLastName(),
                p.getTcNo(),
                p.getBirthDate(),
                p.getPhone(),
                p.getEmail(),
                p.getAddress(),
                p.getCity(),
                p.getGender(),
                p.getBloodType(),
                p.getAllergies(),
                p.getChronicDiseases(),
                p.getEmergencyContact(),
                p.getEmergencyContactPhone(),
                p.getInsuranceType(),
                p.getInsuranceNumber(),
                p.getCreatedAt(),
                p.getUpdatedAt()
        );
    }

}
