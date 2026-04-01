package com.example.notification.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class SmsNotificationRequest {

    @NotBlank(message = "Recipient phone number is required")
    @Pattern(regexp = "^\\+[1-9]\\d{7,14}$", message = "Phone number must be in E.164 format (e.g. +14155552671)")
    private String recipientPhone;

    @NotBlank(message = "Message is required")
    @Size(max = 160, message = "Message must not exceed 160 characters")
    private String message;

    public String getRecipientPhone() { return recipientPhone; }
    public void setRecipientPhone(String recipientPhone) { this.recipientPhone = recipientPhone; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
