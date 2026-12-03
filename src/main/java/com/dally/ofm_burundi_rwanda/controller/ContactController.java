package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.entity.ContactSubmission;
import com.dally.ofm_burundi_rwanda.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    @Autowired
    private ContactService contactService;

    // Submit a new contact form
    @PostMapping("/submit")
    public ResponseEntity<ContactSubmission> submitContactForm(@RequestBody ContactSubmission submission) {
        ContactSubmission savedSubmission = contactService.submitContactForm(submission);
        return new ResponseEntity<>(savedSubmission, HttpStatus.CREATED);
    }

    // Get all submissions (admin endpoint)
    @GetMapping("/admin/submissions")
    public ResponseEntity<List<ContactSubmission>> getAllSubmissions() {
        List<ContactSubmission> submissions = contactService.getAllSubmissions();
        return new ResponseEntity<>(submissions, HttpStatus.OK);
    }

    // Get unresponded submissions (admin endpoint)
    @GetMapping("/admin/unresponded")
    public ResponseEntity<List<ContactSubmission>> getUnrespondedSubmissions() {
        List<ContactSubmission> submissions = contactService.getUnrespondedSubmissions();
        return new ResponseEntity<>(submissions, HttpStatus.OK);
    }

    // Get submission by ID (admin endpoint)
    @GetMapping("/admin/submissions/{id}")
    public ResponseEntity<ContactSubmission> getSubmissionById(@PathVariable Long id) {
        Optional<ContactSubmission> submission = contactService.getSubmissionById(id);
        return submission.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Mark submission as responded (admin endpoint)
    @PutMapping("/admin/submissions/{id}/respond")
    public ResponseEntity<ContactSubmission> markAsResponded(@PathVariable Long id) {
        ContactSubmission updated = contactService.markAsResponded(id);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Send response to a submission (admin endpoint)
    @PostMapping("/admin/submissions/{id}/send-response")
    public ResponseEntity<String> respondToSubmission(@PathVariable Long id, @RequestBody Map<String, String> response) {
        String responseMessage = response.get("message");
        if (responseMessage == null || responseMessage.trim().isEmpty()) {
            return new ResponseEntity<>("Response message cannot be empty", HttpStatus.BAD_REQUEST);
        }

        contactService.respondToSubmission(id, responseMessage);
        return new ResponseEntity<>("Response sent successfully", HttpStatus.OK);
    }
}