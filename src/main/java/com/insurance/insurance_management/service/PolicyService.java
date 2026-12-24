
package com.insurance.insurance_management.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.insurance.insurance_management.entity.Customer;
import com.insurance.insurance_management.entity.InsuranceProduct;
import com.insurance.insurance_management.entity.Policy;
import com.insurance.insurance_management.repository.ClaimRepository;
import com.insurance.insurance_management.repository.CustomerRepository;
import com.insurance.insurance_management.repository.InsuranceProductRepository;
import com.insurance.insurance_management.repository.PolicyRepository;

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final CustomerRepository customerRepository;
    private final InsuranceProductRepository productRepository;
    private final ClaimRepository claimRepository;

    public PolicyService(
            PolicyRepository policyRepository,
            CustomerRepository customerRepository,
            InsuranceProductRepository productRepository,
            ClaimRepository claimRepository) {

        this.policyRepository = policyRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.claimRepository = claimRepository;
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public Policy getPolicyById(Integer id) {
        return policyRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Policy not found: " + id));
    }

    public Policy createPolicy(Policy policy) {

        if (policy.getStartDate() == null ||
            policy.getEndDate() == null ||
            !policy.getEndDate().isAfter(policy.getStartDate())) {

            throw new RuntimeException("Invalid policy dates");
        }

        Integer customerId = policy.getCustomer().getCustomerId();
        Integer productId = policy.getProduct().getProductId();

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        InsuranceProduct product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!Boolean.TRUE.equals(product.getActive())) {
            throw new RuntimeException("Insurance product is inactive");
        }

        policy.setCustomer(customer);
        policy.setProduct(product);

        return policyRepository.save(policy);
    }

    public Policy updatePolicy(Integer id, Policy updatedPolicy) {

        Policy existing = getPolicyById(id);

        if (updatedPolicy.getStartDate() == null ||
            updatedPolicy.getEndDate() == null ||
            !updatedPolicy.getEndDate().isAfter(updatedPolicy.getStartDate())) {

            throw new RuntimeException("Invalid policy dates");
        }

        Integer customerId = updatedPolicy.getCustomer().getCustomerId();
        Integer productId = updatedPolicy.getProduct().getProductId();

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        InsuranceProduct product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setPolicyNumber(updatedPolicy.getPolicyNumber());
        existing.setCustomer(customer);
        existing.setProduct(product);
        existing.setStartDate(updatedPolicy.getStartDate());
        existing.setEndDate(updatedPolicy.getEndDate());
        existing.setPremiumAmount(updatedPolicy.getPremiumAmount());
        existing.setSumInsured(updatedPolicy.getSumInsured());
        existing.setPolicyStatus(updatedPolicy.getPolicyStatus());

        return policyRepository.save(existing);
    }

    public void deletePolicy(Integer id) {

        Policy policy = getPolicyById(id);

        if (claimRepository.existsByPolicy_PolicyId(id)) {
            throw new ResponseStatusException(
    HttpStatus.CONFLICT,
    "Cannot delete policy because claims exist for it");
        }

        policyRepository.delete(policy);
    }
}
