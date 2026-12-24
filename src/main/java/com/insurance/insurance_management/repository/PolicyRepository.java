
package com.insurance.insurance_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.insurance_management.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Integer> {

}
