package com.bturan.hospital.exception.custom;

import org.springframework.http.HttpStatus;

public class MappingException extends BusinessException {

    public MappingException(String message, Throwable cause) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR);
        initCause(cause);
    }
}
