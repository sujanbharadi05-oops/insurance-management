
package com.insurance.insurance_management.controller;

import com.insurance.insurance_management.entity.Policy;
import com.insurance.insurance_management.service.PolicyService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
@CrossOrigin(origins = "http://localhost:4200")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyService.getAllPolicies();
    }

    @GetMapping("/{id}")
    public Policy getPolicyById(@PathVariable Integer id) {
        return policyService.getPolicyById(id);
    }

    @PostMapping
    public ResponseEntity<Policy> createPolicy(@RequestBody Policy policy) {

        Policy saved = policyService.createPolicy(policy);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Policy updatePolicy(
            @PathVariable Integer id,
            @RequestBody Policy policy) {

        return policyService.updatePolicy(id, policy);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePolicy(@PathVariable Integer id) {

        policyService.deletePolicy(id);

        return ResponseEntity.noContent().build();
    }
}
