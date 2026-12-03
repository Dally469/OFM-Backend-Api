package com.dally.ofm_burundi_rwanda.service;

import com.dally.ofm_burundi_rwanda.entity.NewsletterSubscriber;
import com.dally.ofm_burundi_rwanda.repository.NewsletterSubscriberRepository;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NewsletterService {

    @Autowired
    private NewsletterSubscriberRepository subscriberRepository;

    @Autowired
    private EmailService emailService;

    // Subscribe a new user
    public NewsletterSubscriber subscribe(NewsletterSubscriber subscriber) {
        // Check if already exists
        Optional<NewsletterSubscriber> existingSubscriber = subscriberRepository.findByEmail(subscriber.getEmail());

        if (existingSubscriber.isPresent()) {
            NewsletterSubscriber existing = existingSubscriber.get();
            if (!existing.isActive()) {
                // Reactivate subscription
                existing.setActive(true);
                NewsletterSubscriber saved = subscriberRepository.save(existing);
                emailService.sendNewsletterWelcome(saved.getEmail(), saved.getName());
                return saved;
            }
            return existing; // Already subscribed and active
        }

        // Save new subscriber
        NewsletterSubscriber saved = subscriberRepository.save(subscriber);

        // Send welcome email using the template
        emailService.sendNewsletterWelcome(saved.getEmail(), saved.getName());

        return saved;
    }

    // Unsubscribe
    public boolean unsubscribe(String email) {
        Optional<NewsletterSubscriber> subscriber = subscriberRepository.findByEmail(email);
        if (subscriber.isPresent()) {
            NewsletterSubscriber ns = subscriber.get();
            ns.setActive(false);
            subscriberRepository.save(ns);

            // Send unsubscribe confirmation
            emailService.sendSimpleEmail(
                    email,
                    "Newsletter Unsubscription Confirmation",
                    "You have been successfully unsubscribed from our newsletter. We're sorry to see you go!"
            );

            return true;
        }
        return false;
    }

    // Get all active subscribers
    public List<NewsletterSubscriber> getAllActiveSubscribers() {
        return subscriberRepository.findByActive(true);
    }

    // Send newsletter to all active subscribers
    public void sendNewsletterToAllSubscribers(String subject, String content, boolean isHtml) {
        List<NewsletterSubscriber> activeSubscribers = subscriberRepository.findByActive(true);

        if (activeSubscribers.isEmpty()) {
            return;
        }

        String[] recipients = activeSubscribers.stream()
                .map(NewsletterSubscriber::getEmail)
                .toArray(String[]::new);

        emailService.sendBulkEmails(recipients, subject, content, isHtml);
    }

    // Send newsletter to selected subscribers
    public void sendNewsletterToSelectedSubscribers(List<Long> subscriberIds, String subject, String content, boolean isHtml) {
        List<NewsletterSubscriber> selectedSubscribers = subscriberRepository.findAllById(subscriberIds)
                .stream()
                .filter(NewsletterSubscriber::isActive)
                .collect(Collectors.toList());

        if (selectedSubscribers.isEmpty()) {
            return;
        }

        String[] recipients = selectedSubscribers.stream()
                .map(NewsletterSubscriber::getEmail)
                .toArray(String[]::new);

        emailService.sendBulkEmails(recipients, subject, content, isHtml);
    }

    // Send welcome email to new subscriber
    private void sendWelcomeEmail(String email, String name) {
        String welcomeSubject = "Welcome to Our Newsletter!";
        try {
            String welcomeHtml = String.format(
                    "<html><body>" +
                            "<h2>Welcome to Our Newsletter, %s!</h2>" +
                            "<p>Thank you for subscribing to our newsletter. You'll now receive updates about our products, services, and promotions.</p>" +
                            "<p>If you wish to unsubscribe at any time, please click <a href=\"https://yourwebsite.com/unsubscribe?email=%s\">here</a>.</p>" +
                            "<p>Best regards,<br>Your Company Team</p>" +
                            "</body></html>",
                    name != null ? name : "Valued Subscriber",
                    email
            );

            emailService.sendHtmlEmail(email, welcomeSubject, welcomeHtml);
        } catch (MessagingException e) {
            // Fallback to plain text email
            String welcomeText = String.format(
                    "Welcome to Our Newsletter, %s!\n\n" +
                            "Thank you for subscribing to our newsletter. You'll now receive updates about our products, services, and promotions.\n\n" +
                            "If you wish to unsubscribe at any time, please visit: https://yourwebsite.com/unsubscribe\n\n" +
                            "Best regards,\nYour Company Team",
                    name != null ? name : "Valued Subscriber"
            );

            emailService.sendSimpleEmail(email, welcomeSubject, welcomeText);
        }
    }
}