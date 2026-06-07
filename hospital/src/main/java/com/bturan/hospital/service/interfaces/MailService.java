package com.bturan.hospital.service.interfaces;

import com.bturan.hospital.dto.Mail.MailDTO;

public interface MailService {
    void send(MailDTO mailDTO);
}
