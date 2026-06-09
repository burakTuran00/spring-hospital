package com.bturan.hospital.controller;

import com.bturan.hospital.dto.Appointment.*;
import com.bturan.hospital.service.interfaces.AppointmentBusinessService;
import com.bturan.hospital.utils.common.RoleConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;

@RestController
@RequestMapping("/v1/appointments")
@RequiredArgsConstructor
@Tag(name = "Appointment Business", description = "Randevu iş akışları")
public class AppointmentBusinessController {

    private final AppointmentBusinessService appointmentBusinessService;

    @PostMapping("/book")
    @PreAuthorize(RoleConstants.ADMIN_OR_PATIENT)
    public ResponseEntity<AppointmentResponse> book(@Valid @RequestBody AppointmentBookRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentBusinessService.book(request));
    }

    @PatchMapping("/{appointmentId}/cancel")
    @PreAuthorize(RoleConstants.ADMIN_OR_PATIENT)
    public ResponseEntity<AppointmentResponse> cancel(@PathVariable Long appointmentId,
                                                      @RequestParam Long patientId,
                                                      @Valid @RequestBody AppointmentCancelRequest request) {
        return ResponseEntity.ok(appointmentBusinessService.cancel(appointmentId, patientId, request));
    }

    @PatchMapping("/{appointmentId}/complete")
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<CompleteAppointmentResponse> complete(@PathVariable Long appointmentId,
                                                                @RequestParam Long doctorId,
                                                                @Valid @RequestBody CompleteAppointmentRequest request) {
        return ResponseEntity.ok(appointmentBusinessService.complete(appointmentId, doctorId, request));
    }

    @GetMapping("/available-slots")
    @PreAuthorize(RoleConstants.ALL_ROLES)
    public ResponseEntity<AvailableSlotResponse> getAvailableSlots(@RequestParam Long doctorId,
                                                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                                                   @RequestParam(defaultValue = "30") Integer durationMinutes) {
        return ResponseEntity.ok(appointmentBusinessService.getAvailableSlots(doctorId, date, durationMinutes));
    }

    @PostMapping
    @PreAuthorize(RoleConstants.ADMIN_OR_DOCTOR)
    public ResponseEntity<AppointmentResponse> create(@Valid @RequestBody AppointmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentBusinessService.create(request));
    }

    @PatchMapping("/{id}/postpone")
    @PreAuthorize(RoleConstants.DOCTOR_OR_ADMIN)
    public ResponseEntity<AppointmentResponse> postpone(@PathVariable Long id,
                                                        @RequestParam Long doctorId,
                                                        @RequestBody AppointmentPostponeRequest request) {
        return ResponseEntity.ok(appointmentBusinessService.postpone(id, doctorId, request));
    }
}
