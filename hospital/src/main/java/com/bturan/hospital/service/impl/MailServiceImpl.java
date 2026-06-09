package com.bturan.hospital.service.impl;

import com.bturan.hospital.dto.Mail.MailDTO;
import com.bturan.hospital.service.interfaces.MailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailServiceImpl implements MailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Async
    @Override
    public void send(MailDTO mailDTO) {
        try {
            Context context = new Context();
            context.setVariables(mailDTO.getVariables());

            String htmlContent = templateEngine.process(mailDTO.getTemplate(), context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom("noreply@hospital.com");
            helper.setTo(mailDTO.getTo());
            helper.setSubject(mailDTO.getSubject());
            helper.setText(htmlContent, true);

            mailSender.send(message);
            log.info("Mail gönderildi: {} → {}", mailDTO.getTemplate(), mailDTO.getTo());

        }
        catch (MessagingException e) {
            log.error("Mail gönderilemedi: {}", e.getMessage());
        }
    }
}
