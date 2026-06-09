package com.bturan.hospital.mapper;

import com.bturan.hospital.dto.Hospital.HospitalCreateRequest;
import com.bturan.hospital.dto.Hospital.HospitalResponse;
import com.bturan.hospital.dto.Hospital.HospitalUpdateRequest;
import com.bturan.hospital.entity.Hospital;
import org.springframework.stereotype.Component;

@Component
public class HospitalMapper implements BaseMapper<Hospital, HospitalResponse> {

    public Hospital toEntity(HospitalCreateRequest request) {
        return Hospital.builder()
                .name(request.name())
                .city(request.city())
                .district(request.district())
                .address(request.address())
                .postalCode(request.postalCode())
                .phone(request.phone())
                .email(request.email())
                .website(request.website())
                .fax(request.fax())
                .type(request.type())
                .taxNumber(request.taxNumber())
                .bedCapacity(request.bedCapacity())
                .build();
    }

    public void updateEntity(Hospital hospital, HospitalUpdateRequest request) {
        hospital.setName(request.name());
        hospital.setCity(request.city());
        hospital.setDistrict(request.district());
        hospital.setAddress(request.address());
        hospital.setPostalCode(request.postalCode());
        hospital.setPhone(request.phone());
        hospital.setEmail(request.email());
        hospital.setWebsite(request.website());
        hospital.setFax(request.fax());
        hospital.setType(request.type());
        hospital.setTaxNumber(request.taxNumber());
        hospital.setBedCapacity(request.bedCapacity());
    }

    @Override
    public HospitalResponse toResponse(Hospital h) {
        return new HospitalResponse(h.getId(),
                h.getName(),
                h.getCity(),
                h.getDistrict(),
                h.getAddress(),
                h.getPostalCode(),
                h.getPhone(),
                h.getEmail(),
                h.getWebsite(),
                h.getFax(),
                h.getType(),
                h.getTaxNumber(),
                h.getBedCapacity(),
                h.getCreatedAt(),
                h.getUpdatedAt()
        );
    }
}
