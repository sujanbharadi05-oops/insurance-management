
package com.insurance.insurance_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.insurance_management.entity.ClaimDocument;

public interface ClaimDocumentRepository extends JpaRepository<ClaimDocument, Integer> {

}
