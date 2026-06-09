package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Hospital.HospitalCreateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.dto.Hospital.HospitalUpdateRequest;
import com.bturan.hospital.entity.Hospital;
import com.bturan.hospital.entity.enums.HospitalType;

import java.util.List;

public interface HospitalService {
    void delete(Long id);
    HospitalResponse create(HospitalCreateRequest request);
    HospitalResponse update(Long id, HospitalUpdateRequest request);
    HospitalResponse getById(Long id);
    List<HospitalResponse> getAll();
    List<HospitalResponse> getByCity(String city);
    List<HospitalResponse> getByType(HospitalType type);
    Hospital findByIdOrThrow(Long id);
}
