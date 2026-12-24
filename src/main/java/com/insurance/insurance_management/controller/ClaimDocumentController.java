
package com.insurance.insurance_management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insurance.insurance_management.entity.ClaimDocument;
import com.insurance.insurance_management.service.ClaimDocumentService;

@RestController
@RequestMapping("/api/claim-documents")
@CrossOrigin(origins = "http://localhost:4200")
public class ClaimDocumentController {

    private final ClaimDocumentService documentService;

    public ClaimDocumentController(ClaimDocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping
    public List<ClaimDocument> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    @GetMapping("/{id}")
    public ClaimDocument getDocumentById(@PathVariable Integer id) {
        return documentService.getDocumentById(id);
    }

    @PostMapping
    public ResponseEntity<ClaimDocument> createDocument(
            @RequestBody ClaimDocument document) {

        ClaimDocument saved = documentService.createDocument(document);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ClaimDocument updateDocument(
            @PathVariable Integer id,
            @RequestBody ClaimDocument document) {

        return documentService.updateDocument(id, document);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Integer id) {

        documentService.deleteDocument(id);

        return ResponseEntity.noContent().build();
    }
}
