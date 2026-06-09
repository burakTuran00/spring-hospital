package com.bturan.hospital.repository;

import com.bturan.hospital.entity.Doctor;
import com.bturan.hospital.entity.enums.EmploymentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByEmail(String email);
    Optional<Doctor> findByFirstName(String firstName);
    List<Doctor> findByDepartmentId(Long departmentId);
    List<Doctor> findByEmploymentType(EmploymentType employmentType);
    List<Doctor> findByTitleIgnoreCase(String title);
    List<Doctor> findByDepartmentIdAndDepartmentHospitalId(Long departmentId, Long hospitalId);

    boolean existsByEmail(String email);

    boolean existsByLicenseNumber(String licenseNumber);

    @Query("SELECT d FROM Doctor d WHERE LOWER(d.specialization) LIKE LOWER(CONCAT('%', :specialization, '%'))")
    List<Doctor> findBySpecialization(@Param("specialization") String specialization);

    @Query("SELECT d FROM Doctor d WHERE d.department.hospital.id = :hospitalId")
    List<Doctor> findByHospitalId(@Param("hospitalId") Long hospitalId);

    @Query("SELECT d FROM Doctor d WHERE LOWER(d.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(d.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Doctor> searchByName(@Param("keyword") String keyword);

    @Query("SELECT d FROM Doctor d WHERE d.experienceYears >= :minYears")
    List<Doctor> findByMinExperienceYears(@Param("minYears") Integer minYears);

    @Query("SELECT d FROM Doctor d WHERE d.department.id = :departmentId AND d.employmentType = :employmentType")
    List<Doctor> findByDepartmentIdAndEmploymentType(
            @Param("departmentId") Long departmentId,
            @Param("employmentType") EmploymentType employmentType);
}
