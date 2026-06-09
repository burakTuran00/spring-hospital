package com.bturan.hospital.repository;

import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.Gender;
import com.bturan.hospital.entity.enums.InsuranceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByTcNo(String tcNo);
    Optional<Patient> findByEmail(String email);
    List<Patient> findByCityIgnoreCase(String city);
    List<Patient> findByInsuranceType(InsuranceType insuranceType);
    List<Patient> findByGender(Gender gender);
    boolean existsByTcNo(String tcNo);
    boolean existsByEmail(String email);

    @Query("SELECT p FROM Patient p WHERE LOWER(p.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Patient> searchByName(@Param("keyword") String keyword);

    @Query("SELECT p FROM Patient p WHERE p.birthDate BETWEEN :startDate AND :endDate")
    List<Patient> findByBirthDateBetween(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

    @Query("SELECT p FROM Patient p WHERE p.bloodType = :bloodType")
    List<Patient> findByBloodType(@Param("bloodType") String bloodType);

    @Query("SELECT p FROM Patient p WHERE LOWER(p.allergies) LIKE LOWER(CONCAT('%', :allergy, '%'))")
    List<Patient> findByAllergy(@Param("allergy") String allergy);

    @Query("SELECT p FROM Patient p WHERE LOWER(p.chronicDiseases) LIKE LOWER(CONCAT('%', :disease, '%'))")
    List<Patient> findByChronicDisease(@Param("disease") String disease);
}
