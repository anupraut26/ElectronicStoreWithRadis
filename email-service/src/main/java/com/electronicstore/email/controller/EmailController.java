package com.electronicstore.email.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emails")
public class EmailController {

    @PostMapping("/send")
    public String sendEmail(@RequestBody EmailRequest request) {
        // Mock email sending
        System.out.println("Sending email to " + request.getTo() + " with subject " + request.getSubject());
        return "Email sent successfully";
    }

    public static class EmailRequest {
        private String to;
        private String subject;
        private String body;

        public String getTo() { return to; }
        public void setTo(String to) { this.to = to; }
        public String getSubject() { return subject; }
        public void setSubject(String subject) { this.subject = subject; }
        public String getBody() { return body; }
        public void setBody(String body) { this.body = body; }
    }
}
