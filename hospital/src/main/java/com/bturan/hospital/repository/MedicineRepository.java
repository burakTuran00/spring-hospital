package com.bturan.hospital.repository;

import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.enums.MedicineClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    Optional<Medicine> findByName(String name);

    Optional<Medicine> findByBarcode(String barcode);

    List<Medicine> findByMedicineClass(MedicineClass medicineClass);

    List<Medicine> findByManufacturerIgnoreCase(String manufacturer);

    boolean existsByName(String name);

    boolean existsByBarcode(String barcode);

    @Query("SELECT m FROM Medicine m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Medicine> searchByName(@Param("keyword") String keyword);

    @Query("SELECT m FROM Medicine m WHERE LOWER(m.activeIngredient) LIKE LOWER(CONCAT('%', :ingredient, '%'))")
    List<Medicine> findByActiveIngredient(@Param("ingredient") String ingredient);
}