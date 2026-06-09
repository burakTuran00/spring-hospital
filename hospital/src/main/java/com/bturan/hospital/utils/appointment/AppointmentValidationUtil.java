package com.bturan.hospital.utils.appointment;

import com.bturan.hospital.entity.Appointment;
import com.bturan.hospital.entity.enums.AppointmentStatus;
import com.bturan.hospital.exception.custom.BusinessException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class AppointmentValidationUtil {

    public static final LocalTime WORK_START = LocalTime.of(8, 0);
    public static final LocalTime WORK_END   = LocalTime.of(17, 0);
    public static final int DEFAULT_DURATION = 30;

    private AppointmentValidationUtil() {}

    public static void validateAppointmentTime(LocalDateTime dateTime) {
        if (isWeekend(dateTime)) {
            throw new BusinessException("Hafta sonları randevu alınamaz.", HttpStatus.BAD_REQUEST);
        }
        LocalTime time = dateTime.toLocalTime();
        if (time.isBefore(WORK_START) || time.isAfter(WORK_END.minusMinutes(1))) {
            throw new BusinessException("Randevu mesai saatleri içinde olmalıdır (08:00 - 17:00)." , HttpStatus.BAD_REQUEST);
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
            throw new BusinessException("Doktor bu saatte başka bir randevuya sahip.", HttpStatus.CONFLICT);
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
            throw new BusinessException("Bu randevu belirtilen hastaya ait değil.", HttpStatus.FORBIDDEN);
        }

        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new BusinessException("Sadece planlanmış randevular iptal edilebilir. Mevcut durum: " + appointment.getStatus(),
                    HttpStatus.BAD_REQUEST);
        }
        if (appointment.getAppointmentDate().isBefore(LocalDateTime.now())) {
            throw new BusinessException("Geçmiş tarihli randevular iptal edilemez.", HttpStatus.BAD_REQUEST);
        }
    }

    public static void validatePostponeRequest(Appointment appointment, Long doctorId) {
        if (!appointment.getDoctor().getId().equals(doctorId)) {
            throw new BusinessException("Bu randevu size ait değil.", HttpStatus.FORBIDDEN);
        }
        if (appointment.getStatus() != AppointmentStatus.SCHEDULED &&
                appointment.getStatus() != AppointmentStatus.POSTPONED) {
            throw new BusinessException("Sadece planlanmış veya ertelenmiş randevular ertelenebilir.", HttpStatus.BAD_REQUEST);
        }
    }

    public static void validateCompleteRequest(Appointment appointment, Long doctorId) {
        if (!appointment.getDoctor().getId().equals(doctorId)) {
            throw new BusinessException("Bu randevu belirtilen doktora ait değil.", HttpStatus.FORBIDDEN);
        }
        if (appointment.getStatus() != AppointmentStatus.SCHEDULED) {
            throw new RuntimeException(
                    "Sadece planlanmış randevular tamamlanabilir. Mevcut durum: " + appointment.getStatus());
        }
    }

    public static void validateWeekendSlot(LocalDateTime dateTime) {
        if (isWeekend(dateTime)) {
            throw new BusinessException("Hafta sonları için müsait slot sorgulanamaz.", HttpStatus.BAD_REQUEST);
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

    private static boolean isWeekend(LocalDateTime date) {
        return switch (date.getDayOfWeek()) {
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
