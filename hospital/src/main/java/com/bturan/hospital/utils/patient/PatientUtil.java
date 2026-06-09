package com.bturan.hospital.utils.patient;

import com.bturan.hospital.dto.Auth.RegisterRequest;
import com.bturan.hospital.dto.Patient.PatientCreateRequest;
import com.bturan.hospital.entity.enums.Gender;
import com.bturan.hospital.entity.enums.InsuranceType;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PatientUtil {

    public PatientCreateRequest fromRegisterRequest(RegisterRequest request) {
        Gender gender = null;
        if (request.gender() != null) {
            try { gender = Gender.valueOf(request.gender()); } catch (Exception ignored) {}
        }

        LocalDate birthDate = null;
        if (request.birthDate() != null && !request.birthDate().isBlank()) {
            try { birthDate = LocalDate.parse(request.birthDate()); } catch (Exception ignored) {}
        }

        return new PatientCreateRequest(
                request.firstName(),
                request.lastName(),
                request.tcNo(),
                birthDate,
                request.phone(),
                request.email(),
                null, null,
                gender,
                request.bloodType(),
                null, null, null, null, null, null
        );
    }

    public PatientCreateRequest toPatientRequest(RegisterRequest r) {
        return new PatientCreateRequest(
                r.firstName(),
                r.lastName(),
                r.tcNo(),
                r.birthDate() != null ? LocalDate.parse(r.birthDate()) : null,
                r.phone(),
                r.email(),
                r.address(),
                r.city(),
                r.gender()       != null ? Gender.valueOf(r.gender())           : null,
                r.bloodType(),
                r.allergies(),
                r.chronicDiseases(),
                r.emergencyContact(),
                r.emergencyContactPhone(),
                r.insuranceType() != null ? InsuranceType.valueOf(r.insuranceType()) : null,
                r.insuranceNumber()
        );
    }
}
