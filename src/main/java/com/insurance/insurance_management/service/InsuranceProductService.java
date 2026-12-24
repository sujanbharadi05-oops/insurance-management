
package com.insurance.insurance_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.insurance_management.entity.InsuranceProduct;
import com.insurance.insurance_management.repository.InsuranceProductRepository;

@Service
public class InsuranceProductService {

    private final InsuranceProductRepository productRepository;

    public InsuranceProductService(InsuranceProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<InsuranceProduct> getAllProducts() {
        return productRepository.findAll();
    }

    public InsuranceProduct getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Product not found with ID: " + id));
    }

    public InsuranceProduct createProduct(InsuranceProduct product) {
        return productRepository.save(product);
    }

    public InsuranceProduct updateProduct(Integer id, InsuranceProduct updatedProduct) {

        InsuranceProduct existing = getProductById(id);

        existing.setProductCode(updatedProduct.getProductCode());
        existing.setProductName(updatedProduct.getProductName());
        existing.setInsuranceType(updatedProduct.getInsuranceType());
        existing.setDescription(updatedProduct.getDescription());
        existing.setBasePremium(updatedProduct.getBasePremium());
        existing.setActive(updatedProduct.getActive());

        return productRepository.save(existing);
    }

    public void deleteProduct(Integer id) {
        InsuranceProduct product = getProductById(id);
        productRepository.delete(product);
    }
}
