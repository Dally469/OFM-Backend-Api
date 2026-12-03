package com.dally.ofm_burundi_rwanda.service;


import com.dally.ofm_burundi_rwanda.utils.EmailTemplates;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender emailSender;

    @Value("${email.sender.name}")
    private String senderName;

    @Value("${email.sender.email}")
    private String senderEmail;

    // Method to send simple text emails
    public void sendSimpleEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            message.setFrom(senderEmail);
            emailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send simple email: " + e.getMessage());
        }
    }

    // Method to send HTML emails
    public void sendHtmlEmail(String to, String subject, String htmlContent) throws MessagingException {
        try {
            MimeMessage message = emailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            // Set the from address with a display name
            helper.setFrom(new InternetAddress(senderEmail, senderName));

            emailSender.send(message);
        } catch (UnsupportedEncodingException e) {
            System.err.println("Failed to set sender name: " + e.getMessage());
            // Fallback to simple sender email without display name
            MimeMessage message = emailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);
            helper.setFrom(senderEmail);

            emailSender.send(message);
        }
    }

    // Send contact form confirmation email
    public void sendContactFormConfirmation(String to, String name, String subject, String message) {
        try {
            String htmlContent = EmailTemplates.getContactFormConfirmationTemplate(name, subject, message);
            sendHtmlEmail(to, "We've Received Your Message", htmlContent);
        } catch (Exception e) {
            System.err.println("Failed to send contact form confirmation: " + e.getMessage());
            // Fallback to simple text email
            String plainText = "Dear " + name + ",\n\nThank you for contacting us. We have received your message regarding \"" +
                    subject + "\" and will get back to you shortly.\n\nBest regards,\nORF Burundi-Rwanda Team";
            sendSimpleEmail(to, "We've Received Your Message", plainText);
        }
    }

    // Send newsletter welcome email
    public void sendNewsletterWelcome(String to, String name) {
        try {
            String htmlContent = EmailTemplates.getNewsletterConfirmationTemplate(name, to);
            sendHtmlEmail(to, "Welcome to Our Newsletter!", htmlContent);
        } catch (Exception e) {
            System.err.println("Failed to send newsletter welcome: " + e.getMessage());
            // Fallback to simple text email
            String plainText = "Dear " + name + ",\n\nThank you for subscribing to our newsletter. " +
                    "You'll now receive our latest updates and news.\n\nBest regards,\nORF Burundi-Rwanda Team";
            sendSimpleEmail(to, "Welcome to Our Newsletter!", plainText);
        }
    }

    // Send verification email
    public void sendVerificationEmail(String to, String name, String verificationLink) {
        try {
            String htmlContent = EmailTemplates.getVerificationEmailTemplate(name, verificationLink);
            sendHtmlEmail(to, "Please Verify Your Email", htmlContent);
        } catch (Exception e) {
            System.err.println("Failed to send verification email: " + e.getMessage());
            // Fallback to simple text email
            String plainText = "Dear " + name + ",\n\nPlease verify your email by clicking the link below:\n" +
                    verificationLink + "\n\nBest regards,\nORF Burundi-Rwanda Team";
            sendSimpleEmail(to, "Please Verify Your Email", plainText);
        }
    }

    // Method for bulk emails (newsletter)
    public void sendBulkEmails(String[] recipients, String subject, String content, boolean isHtml) {
        for (String recipient : recipients) {
            try {
                if (isHtml) {
                    sendHtmlEmail(recipient, subject, content);
                } else {
                    sendSimpleEmail(recipient, subject, content);
                }
            } catch (Exception e) {
                // Log error and continue with next recipient
                System.err.println("Failed to send email to " + recipient + ": " + e.getMessage());
            }
        }
    }
}