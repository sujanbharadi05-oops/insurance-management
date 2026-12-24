
package com.insurance.insurance_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.insurance_management.entity.Customer;
import com.insurance.insurance_management.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get customer by ID
    public Customer getCustomerById(Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Customer not found with ID: " + id));
    }

    // Add customer
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    // Update customer
    public Customer updateCustomer(Integer id, Customer updatedCustomer) {

        Customer existingCustomer = getCustomerById(id);

        existingCustomer.setCustomerCode(updatedCustomer.getCustomerCode());
        existingCustomer.setFullName(updatedCustomer.getFullName());
        existingCustomer.setDateOfBirth(updatedCustomer.getDateOfBirth());
        existingCustomer.setPhone(updatedCustomer.getPhone());
        existingCustomer.setEmail(updatedCustomer.getEmail());
        existingCustomer.setAddress(updatedCustomer.getAddress());

        return customerRepository.save(existingCustomer);
    }

    // Delete customer
    public void deleteCustomer(Integer id) {

        Customer customer = getCustomerById(id);

        customerRepository.delete(customer);
    }
}
