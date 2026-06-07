package com.bturan.hospital.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
        int status,
        String error,
        String message,
        LocalDateTime timestamp,
        Map<String, String> validationErrors   // sadece validation hatalarında dolu gelir
) {
    // Tekli hata için
    public static ErrorResponse of(int status, String error, String message) {
        return new ErrorResponse(status, error, message, LocalDateTime.now(), null);
    }

    // Validation hataları için
    public static ErrorResponse ofValidation(int status, String error, Map<String, String> validationErrors) {
        return new ErrorResponse(status, error, "Validasyon hatası", LocalDateTime.now(), validationErrors);
    }
}
