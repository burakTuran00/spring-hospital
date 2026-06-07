package com.bturan.hospital.dto.Mail;

import lombok.Builder;
import lombok.Getter;

import java.util.Map;

@Getter
@Builder
public class MailDTO {
    private String to;
    private String subject;
    private String template;
    private Map<String, Object> variables;
}
