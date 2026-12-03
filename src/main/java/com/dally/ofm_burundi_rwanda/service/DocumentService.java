package com.dally.ofm_burundi_rwanda.service;

import com.dally.ofm_burundi_rwanda.entity.Document;
import com.dally.ofm_burundi_rwanda.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    @Autowired
    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Optional<Document> getDocumentById(Long id) {
        return documentRepository.findById(id);
    }

    public Document createDocument(Document document) {
        // Set creation timestamp
        document.setCreatedAt(LocalDateTime.now());
        return documentRepository.save(document);
    }

    public Document updateDocument(Long id, Document documentDetails) {
        return documentRepository.findById(id)
                .map(existingDocument -> {
                    existingDocument.setTitle(documentDetails.getTitle());
                    existingDocument.setYear(documentDetails.getYear());
                    existingDocument.setDocument_url(documentDetails.getDocument_url());
                    existingDocument.setLanguages(documentDetails.getLanguages());
                    existingDocument.setCategories(documentDetails.getCategories());
                    existingDocument.setUpdatedAt(LocalDateTime.now());
                    return documentRepository.save(existingDocument);
                })
                .orElse(null);
    }

    public boolean deleteDocument(Long id) {
        return documentRepository.findById(id)
                .map(document -> {
                    documentRepository.delete(document);
                    return true;
                })
                .orElse(false);
    }
}