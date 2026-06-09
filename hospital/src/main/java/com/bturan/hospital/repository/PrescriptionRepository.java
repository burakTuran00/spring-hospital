package com.bturan.hospital.repository;

import com.bturan.hospital.dto.Prescription.PrescriptionDetailResponse;
import com.bturan.hospital.entity.Prescription;
import com.bturan.hospital.entity.enums.PrescriptionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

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

    @Query(value = """
    SELECT
        p.id,
        p.dosage_instruction,
        p.issue_date,
        p.expiry_date,
        p.duration_days,
        p.quantity,
        p.status,
        p.notes,
        pat.id              AS patient_id,
        pat.first_name || ' ' || pat.last_name AS patient_full_name,
        pat.tc_no           AS patient_tc_no,
        pat.phone           AS patient_phone,
        pat.email           AS patient_email,
        pat.blood_type      AS patient_blood_type,
        doc.id              AS doctor_id,
        doc.first_name || ' ' || doc.last_name AS doctor_full_name,
        doc.title           AS doctor_title,
        doc.specialization  AS doctor_specialization,
        dept.id             AS department_id,
        dept.name           AS department_name,
        hosp.id             AS hospital_id,
        hosp.name           AS hospital_name,
        med.id              AS medicine_id,
        med.name            AS medicine_name,
        med.active_ingredient,
        med.dosage,
        med.form,
        med.manufacturer,
        p.created_at,
        p.updated_at
    FROM prescriptions p
    INNER JOIN patients  pat  ON pat.id  = p.patient_id
    INNER JOIN doctors   doc  ON doc.id  = p.doctor_id
    INNER JOIN departments dept ON dept.id = doc.department_id
    INNER JOIN hospitals hosp ON hosp.id = dept.hospital_id
    INNER JOIN medicines med  ON med.id  = p.medicine_id
    WHERE p.id = :id
    """, nativeQuery = true)
    Optional<PrescriptionDetailResponse> findDetailById(@Param("id") Long id);
}
