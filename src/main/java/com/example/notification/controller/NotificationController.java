package com.example.notification.controller;

import com.example.notification.model.EmailNotificationRequest;
import com.example.notification.model.NotificationResponse;
import com.example.notification.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final EmailService emailService;

    public NotificationController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/email")
    public ResponseEntity<NotificationResponse> sendEmail(
            @Valid @RequestBody EmailNotificationRequest request) {
        emailService.send(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(new NotificationResponse("ACCEPTED"));
    }
}
