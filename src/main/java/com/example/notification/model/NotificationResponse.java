package com.example.notification.model;

import java.time.Instant;
import java.util.UUID;

public class NotificationResponse {

    private String notificationId;
    private String status;
    private Instant timestamp;

    public NotificationResponse(String status) {
        this.notificationId = UUID.randomUUID().toString();
        this.status = status;
        this.timestamp = Instant.now();
    }

    public String getNotificationId() { return notificationId; }
    public String getStatus() { return status; }
    public Instant getTimestamp() { return timestamp; }
}
