package com.bturan.hospital.utils;



import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.enums.AppointmentStatus;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class AppointmentValidationUtil {

    private static final LocalTime WORK_START = LocalTime.of(8, 0);
    private static final LocalTime WORK_END   = LocalTime.of(17, 0);
    private static final int DEFAULT_DURATION = 30;

    private AppointmentValidationUtil() {}

    public static void validateAppointmentTime(LocalDateTime dateTime) {
        if (isWeekend(dateTime)) {
            throw new RuntimeException("Hafta sonları randevu alınamaz.");
        }
        LocalTime time = dateTime.toLocalTime();
        if (time.isBefore(WORK_START) || time.isAfter(WORK_END.minusMinutes(1))) {
            throw new RuntimeException("Randevu mesai saatleri içinde olmalıdır (08:00 - 17:00).");
        }
    }

    public static void checkDoctorAvailability(List<Appointment> existing,
                                               LocalDateTime start,
                                               LocalDateTime end,
                                               int duration) {
        boolean busy = existing.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.SCHEDULED)
                .anyMatch(a -> isOverlapping(a, start, end, duration));
        if (busy) {
            throw new RuntimeException("Doktor bu saatte başka bir randevuya sahip.");
        }
    }

    public static void checkPatientAvailability(List<Appointment> existing,
                                                LocalDateTime start,
                                                LocalDateTime end,
                                                int duration) {
        boolean busy = existing.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.SCHEDULED)
                .anyMatch(a -> isOverlapping(a, start, end, duration));
        if (busy) {
            throw new RuntimeException("Hastanın bu saatte başka bir randevusu bulunmakta.");
        }
    }

    public static void validateCancelRequest(Appointment appointment, Long patientId) {
        if (!appointment.getPatient().getId().equals(patientId)) {
            throw new RuntimeException("Bu randevu belirtilen hastaya ait değil.");
        }
        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new RuntimeException(
                    "Sadece planlanmış randevular iptal edilebilir. Mevcut durum: " + appointment.getStatus());
        }
        if (appointment.getAppointmentDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Geçmiş tarihli randevular iptal edilemez.");
        }
    }

    public static void validateCompleteRequest(Appointment appointment, Long doctorId) {
        if (!appointment.getDoctor().getId().equals(doctorId)) {
            throw new RuntimeException("Bu randevu belirtilen doktora ait değil.");
        }
        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new RuntimeException(
                    "Sadece planlanmış randevular tamamlanabilir. Mevcut durum: " + appointment.getStatus());
        }
    }

    public static void validateWeekendSlot(LocalDateTime dateTime) {
        if (isWeekend(dateTime)) {
            throw new RuntimeException("Hafta sonları için müsait slot sorgulanamaz.");
        }
    }

    public static List<String> calculateAvailableSlots(List<Appointment> existing,
                                                       LocalDateTime dayStart,
                                                       LocalDateTime dayEnd,
                                                       int duration) {
        List<Appointment> scheduled = existing.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.SCHEDULED)
                .toList();

        List<String> available = new java.util.ArrayList<>();
        LocalDateTime cursor = dayStart;

        while (!cursor.plusMinutes(duration).isAfter(dayEnd)) {
            final LocalDateTime slotStart = cursor;
            final LocalDateTime slotEnd   = cursor.plusMinutes(duration);
            boolean occupied = scheduled.stream()
                    .anyMatch(a -> isOverlapping(a, slotStart, slotEnd, duration));
            if (!occupied) {
                available.add(cursor.toLocalTime().toString());
            }
            cursor = cursor.plusMinutes(duration);
        }
        return available;
    }

    // ── Private helpers ───────────────────────────────────────────

    private static boolean isWeekend(LocalDateTime dt) {
        return switch (dt.getDayOfWeek()) {
            case SATURDAY, SUNDAY -> true;
            default -> false;
        };
    }

    private static boolean isOverlapping(Appointment a,
                                         LocalDateTime slotStart,
                                         LocalDateTime slotEnd,
                                         int defaultDuration) {
        LocalDateTime aEnd = a.getAppointmentDate()
                .plusMinutes(a.getDurationMinutes() != null ? a.getDurationMinutes() : defaultDuration);
        return slotStart.isBefore(aEnd) && slotEnd.isAfter(a.getAppointmentDate());
    }
}
