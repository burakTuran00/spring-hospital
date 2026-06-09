package com.bturan.hospital.utils.prescription;

import com.bturan.hospital.entity.Medicine;
import com.bturan.hospital.entity.Patient;
import com.bturan.hospital.entity.enums.MedicineClass;

import java.time.LocalDate;

public class PrescriptionValidationUtil {

    private PrescriptionValidationUtil() {}

    public static void validatePrescription(Patient patient, Medicine medicine, LocalDate expiryDate) {
        validateMedicineClass(medicine);
        validatePatientAllergy(patient, medicine);
        validateExpiryDate(expiryDate);
    }

    public static void validateMedicineClass(Medicine medicine) {
        if (medicine.getMedicineClass() == MedicineClass.OTC) {
            throw new RuntimeException(
                    "Reçetesiz (OTC) ilaçlar için reçete yazılamaz: " + medicine.getName());
        }
    }

    public static void validatePatientAllergy(Patient patient, Medicine medicine) {
        if (patient.getAllergies() != null &&
                patient.getAllergies().toLowerCase()
                        .contains(medicine.getActiveIngredient().toLowerCase())) {
            throw new RuntimeException(
                    "Hasta bu ilacın etken maddesine (" + medicine.getActiveIngredient() + ") alerjik.");
        }
    }

    public static void validateExpiryDate(LocalDate expiryDate) {
        if (expiryDate != null && expiryDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Reçete son kullanma tarihi geçmişte olamaz.");
        }
    }
}
