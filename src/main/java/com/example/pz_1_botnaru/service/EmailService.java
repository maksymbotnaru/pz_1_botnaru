package com.example.pz_1_botnaru.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.recipient}")
    private String recipientEmail;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendAbsenceReport(String reportContent) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(senderEmail);

        message.setTo(recipientEmail);
        message.setSubject("Звіт про відсутність студентів");
        message.setText(reportContent);

        mailSender.send(message);
        System.out.print("Email успішно відправлено на " + recipientEmail);
    }
}