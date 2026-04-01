package com.example.notification.service;

import com.example.notification.model.EmailNotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    public void send(EmailNotificationRequest request) {
        log.info("Sending email to={} subject='{}'", request.getRecipientEmail(), request.getSubject());
        // TODO: integrate with SMTP / SendGrid
    }
}
