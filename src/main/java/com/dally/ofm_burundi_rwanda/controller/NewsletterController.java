package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.entity.NewsletterSubscriber;
import com.dally.ofm_burundi_rwanda.service.NewsletterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/newsletter")
public class NewsletterController {

    @Autowired
    private NewsletterService newsletterService;

    // Subscribe to newsletter
    @PostMapping("/subscribe")
    public ResponseEntity<NewsletterSubscriber> subscribe(@RequestBody NewsletterSubscriber subscriber) {
        NewsletterSubscriber savedSubscriber = newsletterService.subscribe(subscriber);
        return new ResponseEntity<>(savedSubscriber, HttpStatus.CREATED);
    }

    // Unsubscribe from newsletter
    @GetMapping("/unsubscribe")
    public ResponseEntity<String> unsubscribe(@RequestParam String email) {
        boolean result = newsletterService.unsubscribe(email);
        if (result) {
            return new ResponseEntity<>("Successfully unsubscribed", HttpStatus.OK);
        }
        return new ResponseEntity<>("Email not found in subscribers list", HttpStatus.NOT_FOUND);
    }

    // Get all active subscribers (admin endpoint)
    @GetMapping("/admin/subscribers")
    public ResponseEntity<List<NewsletterSubscriber>> getAllActiveSubscribers() {
        List<NewsletterSubscriber> subscribers = newsletterService.getAllActiveSubscribers();
        return new ResponseEntity<>(subscribers, HttpStatus.OK);
    }

    // Send newsletter to all subscribers (admin endpoint)
    @PostMapping("/admin/send-all")
    public ResponseEntity<String> sendNewsletterToAll(@RequestBody Map<String, Object> newsletterData) {
        String subject = (String) newsletterData.get("subject");
        String content = (String) newsletterData.get("content");
        boolean isHtml = newsletterData.containsKey("isHtml") ? (boolean) newsletterData.get("isHtml") : true;

        if (subject == null || content == null) {
            return new ResponseEntity<>("Subject and content are required", HttpStatus.BAD_REQUEST);
        }

        newsletterService.sendNewsletterToAllSubscribers(subject, content, isHtml);
        return new ResponseEntity<>("Newsletter sent successfully", HttpStatus.OK);
    }

    // Send newsletter to selected subscribers (admin endpoint)
    @PostMapping("/admin/send-selected")
    public ResponseEntity<String> sendNewsletterToSelected(@RequestBody Map<String, Object> newsletterData) {
        String subject = (String) newsletterData.get("subject");
        String content = (String) newsletterData.get("content");
        boolean isHtml = newsletterData.containsKey("isHtml") ? (boolean) newsletterData.get("isHtml") : true;
        @SuppressWarnings("unchecked")
        List<Long> subscriberIds = (List<Long>) newsletterData.get("subscriberIds");

        if (subject == null || content == null || subscriberIds == null) {
            return new ResponseEntity<>("Subject, content, and subscriberIds are required", HttpStatus.BAD_REQUEST);
        }

        newsletterService.sendNewsletterToSelectedSubscribers(subscriberIds, subject, content, isHtml);
        return new ResponseEntity<>("Newsletter sent successfully", HttpStatus.OK);
    }
}
