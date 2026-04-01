package com.example.notification;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void sendEmail_validRequest_returns202() throws Exception {
        mockMvc.perform(post("/notifications/email")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "recipientEmail": "user@example.com",
                          "subject": "Test",
                          "message": "Hello"
                        }
                        """))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.notificationId").isNotEmpty())
                .andExpect(jsonPath("$.status").value("ACCEPTED"));
    }

    @Test
    void sendEmail_invalidEmail_returns400() throws Exception {
        mockMvc.perform(post("/notifications/email")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "recipientEmail": "not-an-email",
                          "subject": "Test",
                          "message": "Hello"
                        }
                        """))
                .andExpect(status().isBadRequest());
    }
}
