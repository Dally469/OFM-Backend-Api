package com.dally.ofm_burundi_rwanda.controller;

import com.dally.ofm_burundi_rwanda.custom.ApiResponse;
import com.dally.ofm_burundi_rwanda.entity.Document;
import com.dally.ofm_burundi_rwanda.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    @Autowired
    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllDocuments() {
        List<Document> documents = documentService.getAllDocuments();
        return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), true, "Documents retrieved successfully", documents)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getDocumentById(@PathVariable Long id) {
        return documentService.getDocumentById(id)
                .map(document -> ResponseEntity.ok(
                        new ApiResponse(HttpStatus.OK.value(), true, "Document retrieved successfully", document)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Document not found with id: " + id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createDocument(@RequestBody Document document) {
        Document savedDocument = documentService.createDocument(document);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(HttpStatus.CREATED.value(), true, "Document created successfully", savedDocument));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateDocument(@PathVariable Long id, @RequestBody Document documentDetails) {
        Document updatedDocument = documentService.updateDocument(id, documentDetails);
        if (updatedDocument != null) {
            return ResponseEntity.ok(
                    new ApiResponse(HttpStatus.OK.value(), true, "Document updated successfully", updatedDocument));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Document not found with id: " + id));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteDocument(@PathVariable Long id) {
        boolean isDeleted = documentService.deleteDocument(id);
        if (isDeleted) {
            return ResponseEntity.ok(
                    new ApiResponse(HttpStatus.OK.value(), true, "Document deleted successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse(HttpStatus.NOT_FOUND.value(), false, "Document not found with id: " + id));
        }
    }
}