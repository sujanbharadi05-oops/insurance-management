
package com.insurance.insurance_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.insurance_management.entity.Claim;
import com.insurance.insurance_management.entity.ClaimDocument;
import com.insurance.insurance_management.repository.ClaimDocumentRepository;
import com.insurance.insurance_management.repository.ClaimRepository;

@Service
public class ClaimDocumentService {

    private final ClaimDocumentRepository documentRepository;
    private final ClaimRepository claimRepository;

    public ClaimDocumentService(
            ClaimDocumentRepository documentRepository,
            ClaimRepository claimRepository) {

        this.documentRepository = documentRepository;
        this.claimRepository = claimRepository;
    }

    public List<ClaimDocument> getAllDocuments() {
        return documentRepository.findAll();
    }

    public ClaimDocument getDocumentById(Integer id) {
        return documentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Document not found: " + id));
    }

    public ClaimDocument createDocument(ClaimDocument document) {

        Integer claimId = document.getClaim().getClaimId();

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        document.setClaim(claim);

        return documentRepository.save(document);
    }

    public ClaimDocument updateDocument(
            Integer id, ClaimDocument updatedDocument) {

        ClaimDocument existing = getDocumentById(id);

        Integer claimId = updatedDocument.getClaim().getClaimId();

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        existing.setClaim(claim);
        existing.setDocumentType(updatedDocument.getDocumentType());
        existing.setDocumentReference(updatedDocument.getDocumentReference());
        existing.setReceivedDate(updatedDocument.getReceivedDate());
        existing.setVerificationStatus(updatedDocument.getVerificationStatus());
        existing.setRemarks(updatedDocument.getRemarks());

        return documentRepository.save(existing);
    }

    public void deleteDocument(Integer id) {
        ClaimDocument document = getDocumentById(id);
        documentRepository.delete(document);
    }
}
