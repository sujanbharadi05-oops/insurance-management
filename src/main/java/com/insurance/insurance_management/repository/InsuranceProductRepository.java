
package com.insurance.insurance_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.insurance_management.entity.InsuranceProduct;

public interface InsuranceProductRepository extends JpaRepository<InsuranceProduct, Integer> {

}
