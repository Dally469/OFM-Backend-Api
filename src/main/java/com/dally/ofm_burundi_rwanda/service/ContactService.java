package com.dally.ofm_burundi_rwanda.service;


import com.dally.ofm_burundi_rwanda.entity.ContactSubmission;
import com.dally.ofm_burundi_rwanda.repository.ContactSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    @Autowired
    private ContactSubmissionRepository contactSubmissionRepository;

    @Autowired
    private EmailService emailService;

    @Value("${admin.email}")
    private String adminEmail;

    // Save new contact submission and notify admin
    public ContactSubmission submitContactForm(ContactSubmission submission) {
        ContactSubmission saved = contactSubmissionRepository.save(submission);

        // Notify admin about new contact form submission
        String adminNotification = String.format(
                "New contact form submission:\nName: %s\nEmail: %s\nSubject: %s\nMessage: %s",
                submission.getName(),
                submission.getEmail(),
                submission.getSubject(),
                submission.getMessage()
        );

        emailService.sendSimpleEmail(adminEmail, "New Contact Form Submission", adminNotification);

        // Send confirmation to the user using the template
        emailService.sendContactFormConfirmation(
                submission.getEmail(),
                submission.getName(),
                submission.getSubject(),
                submission.getMessage()
        );

        return saved;
    }
    // Get all contact submissions
    public List<ContactSubmission> getAllSubmissions() {
        return contactSubmissionRepository.findAll();
    }

    // Get unresponded contact submissions
    public List<ContactSubmission> getUnrespondedSubmissions() {
        return contactSubmissionRepository.findByRespondedFalse();
    }

    // Find submission by ID
    public Optional<ContactSubmission> getSubmissionById(Long id) {
        return contactSubmissionRepository.findById(id);
    }

    // Update submission response status
    public ContactSubmission markAsResponded(Long id) {
        Optional<ContactSubmission> submission = contactSubmissionRepository.findById(id);
        if (submission.isPresent()) {
            ContactSubmission cs = submission.get();
            cs.setResponded(true);
            return contactSubmissionRepository.save(cs);
        }
        return null;
    }

    // Send response to a contact submission
    public void respondToSubmission(Long submissionId, String responseMessage) {
        Optional<ContactSubmission> optionalSubmission = contactSubmissionRepository.findById(submissionId);
        if (optionalSubmission.isPresent()) {
            ContactSubmission submission = optionalSubmission.get();

            // Send response email
            String subject = "Re: " + submission.getSubject();
            emailService.sendSimpleEmail(submission.getEmail(), subject, responseMessage);

            // Mark as responded
            submission.setResponded(true);
            contactSubmissionRepository.save(submission);
        }
    }
}