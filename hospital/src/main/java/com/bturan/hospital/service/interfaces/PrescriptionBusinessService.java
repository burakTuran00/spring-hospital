package com.bturan.hospital.service.interfaces;



import com.bturan.hospital.dto.Appointment.PrescriptionWriteRequest;
import com.bturan.hospital.dto.Prescription.PrescriptionResponse;

import java.util.List;

public interface PrescriptionBusinessService {
    PrescriptionResponse write(Long doctorId, PrescriptionWriteRequest request);
    List<PrescriptionResponse> getActivePrescriptions(Long patientId);
    void expireOutdatedPrescriptions();
}
