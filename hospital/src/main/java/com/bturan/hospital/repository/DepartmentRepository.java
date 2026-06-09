package com.bturan.hospital.repository;

import com.bturan.hospital.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    List<Department> findByHospitalId(Long hospitalId);
    Department findByDoctorsId(Long doctorId);
    boolean existsByNameAndHospitalId(String name, Long hospitalId);
    List<Department> findByName(String name);

    @Query("SELECT d FROM Department d WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Department> searchByName(@Param("keyword") String keyword);

    @Query("SELECT d FROM Department d WHERE d.hospital.id = :hospitalId ORDER BY d.name ASC")
    List<Department> findByHospitalIdOrderByName(@Param("hospitalId") Long hospitalId);

    @Query("SELECT d FROM Department d WHERE d.capacity >= :minCapacity")
    List<Department> findByMinCapacity(@Param("minCapacity") Integer minCapacity);

    @Query("SELECT d FROM Department d WHERE d.phone IS NOT NULL AND d.hospital.id = :hospitalId")
    List<Department> findByHospitalIdWithPhone(@Param("hospitalId") Long hospitalId);
}
