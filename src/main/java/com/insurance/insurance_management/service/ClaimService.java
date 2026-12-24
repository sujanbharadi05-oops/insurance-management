
package com.insurance.insurance_management.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.insurance.insurance_management.entity.Claim;
import com.insurance.insurance_management.entity.Policy;
import com.insurance.insurance_management.repository.ClaimRepository;
import com.insurance.insurance_management.repository.PolicyRepository;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;

    public ClaimService(
            ClaimRepository claimRepository,
            PolicyRepository policyRepository) {

        this.claimRepository = claimRepository;
        this.policyRepository = policyRepository;
    }

    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    public Claim getClaimById(Integer id) {
        return claimRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Claim not found: " + id));
    }

    public Claim createClaim(Claim claim) {

        Integer policyId = claim.getPolicy().getPolicyId();

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        validateIncidentDate(claim, policy);

        claim.setPolicy(policy);

        return claimRepository.save(claim);
    }

    public Claim updateClaim(Integer id, Claim updatedClaim) {

        Claim existing = getClaimById(id);

        Integer policyId = updatedClaim.getPolicy().getPolicyId();

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        validateIncidentDate(updatedClaim, policy);

        existing.setClaimNumber(updatedClaim.getClaimNumber());
        existing.setPolicy(policy);
        existing.setIncidentDate(updatedClaim.getIncidentDate());
        existing.setClaimDate(updatedClaim.getClaimDate());
        existing.setClaimedAmount(updatedClaim.getClaimedAmount());
        existing.setApprovedAmount(updatedClaim.getApprovedAmount());
        existing.setClaimStatus(updatedClaim.getClaimStatus());
        existing.setRemarks(updatedClaim.getRemarks());

        return claimRepository.save(existing);
    }

    private void validateIncidentDate(Claim claim, Policy policy) {

    if (claim.getIncidentDate() == null) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Incident date is required"
        );
    }

    if (claim.getIncidentDate().isBefore(policy.getStartDate()) ||
        claim.getIncidentDate().isAfter(policy.getEndDate())) {

        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Incident date must fall within policy validity"
        );
    }
} 
public void deleteClaim(Integer id) {
    Claim claim = getClaimById(id);
    claimRepository.delete(claim);
}
};