package com.bturan.hospital.repository;

import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByPatientId(Long patientId);

    List<Prescription> findByDoctorId(Long doctorId);

    List<Prescription> findByMedicineId(Long medicineId);

    List<Prescription> findByStatus(PrescriptionStatus status);

    List<Prescription> findByPatientIdAndStatus(Long patientId, PrescriptionStatus status);

    @Query("SELECT p FROM Prescription p WHERE p.expiryDate < :today AND p.status = 'ACTIVE'")
    List<Prescription> findExpiredActivePresciptions(@Param("today") LocalDate today);

    @Query("SELECT p FROM Prescription p WHERE p.patient.id = :patientId ORDER BY p.issueDate DESC")
    List<Prescription> findByPatientIdOrderByIssueDateDesc(@Param("patientId") Long patientId);

    @Query("SELECT p FROM Prescription p WHERE p.doctor.id = :doctorId AND p.issueDate BETWEEN :startDate AND :endDate")
    List<Prescription> findByDoctorIdAndDateRange(
            @Param("doctorId") Long doctorId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

    @Query("SELECT COUNT(p) FROM Prescription p WHERE p.medicine.id = :medicineId")
    Long countByMedicineId(@Param("medicineId") Long medicineId);
}
