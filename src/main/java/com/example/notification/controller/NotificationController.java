package com.example.notification.controller;

import com.example.notification.model.EmailNotificationRequest;
import com.example.notification.model.NotificationResponse;
import com.example.notification.model.SmsNotificationRequest;
import com.example.notification.service.EmailService;
import com.example.notification.service.SmsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final EmailService emailService;
    private final SmsService smsService;

    public NotificationController(EmailService emailService, SmsService smsService) {
        this.emailService = emailService;
        this.smsService = smsService;
    }

    @PostMapping("/email")
    public ResponseEntity<NotificationResponse> sendEmail(
            @Valid @RequestBody EmailNotificationRequest request) {
        emailService.send(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new NotificationResponse("ACCEPTED"));
    }

    @PostMapping("/sms")
    public ResponseEntity<NotificationResponse> sendSms(
            @Valid @RequestBody SmsNotificationRequest request) {
        smsService.send(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new NotificationResponse("ACCEPTED"));
    }
}
