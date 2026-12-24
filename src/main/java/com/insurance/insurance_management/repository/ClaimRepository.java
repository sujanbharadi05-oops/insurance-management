
package com.insurance.insurance_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.insurance_management.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, Integer> {
      boolean existsByPolicy_PolicyId(Integer policyId);
}
