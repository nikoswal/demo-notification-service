package com.example.notification.service;

import com.example.notification.model.SmsNotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SmsService {

    private static final Logger log = LoggerFactory.getLogger(SmsService.class);

    public void send(SmsNotificationRequest request) {
        String maskedPhone = maskPhone(request.getRecipientPhone());
        log.info("Sending SMS to={} messageLength={} timestamp={}",
                maskedPhone, request.getMessage().length(), Instant.now());
        // TODO: integrate with Twilio / SNS
    }

    private String maskPhone(String phone) {
        if (phone == null || phone.length() < 5) return "***";
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 2);
    }
}
