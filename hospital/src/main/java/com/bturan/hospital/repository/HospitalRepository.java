package com.bturan.hospital.repository;


import com.bturan.hospital.entity.Hospital;
import com.bturan.hospital.entity.enums.HospitalType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    List<Hospital> findAll();

    Optional<Hospital> findById(Long id);

    List<Hospital> findByType(HospitalType type);

    List<Hospital> findByCityIgnoreCase(String city);

    boolean existsByName(String name);

}
