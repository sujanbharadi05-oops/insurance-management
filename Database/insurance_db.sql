CREATE DATABASE insurance_db;
USE insurance_db;

CREATE TABLE customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_code VARCHAR(20) UNIQUE NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    date_of_birth DATE,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100) UNIQUE,
    address VARCHAR(255)
);

CREATE TABLE insurance_product (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_code VARCHAR(20) UNIQUE NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    insurance_type VARCHAR(50) NOT NULL,
    description VARCHAR(255),
    base_premium DECIMAL(12,2) NOT NULL,
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE policy (
    policy_id INT AUTO_INCREMENT PRIMARY KEY,
    policy_number VARCHAR(30) UNIQUE NOT NULL,
    customer_id INT NOT NULL,
    product_id INT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    premium_amount DECIMAL(12,2) NOT NULL,
    sum_insured DECIMAL(14,2) NOT NULL,
    policy_status VARCHAR(30) NOT NULL,

    FOREIGN KEY (customer_id)
        REFERENCES customer(customer_id),

    FOREIGN KEY (product_id)
        REFERENCES insurance_product(product_id),

    CHECK (end_date >= start_date),
    CHECK (premium_amount >= 0),
    CHECK (sum_insured >= 0)
);

CREATE TABLE claim (
    claim_id INT AUTO_INCREMENT PRIMARY KEY,
    claim_number VARCHAR(30) UNIQUE NOT NULL,
    policy_id INT NOT NULL,
    incident_date DATE NOT NULL,
    claim_date DATE NOT NULL,
    claimed_amount DECIMAL(12,2) NOT NULL,
    approved_amount DECIMAL(12,2),
    claim_status VARCHAR(30) NOT NULL,
    remarks VARCHAR(255),

    FOREIGN KEY (policy_id)
        REFERENCES policy(policy_id),

    CHECK (claimed_amount >= 0),
    CHECK (approved_amount IS NULL OR approved_amount >= 0)
);

CREATE TABLE claim_document (
    document_id INT AUTO_INCREMENT PRIMARY KEY,
    claim_id INT NOT NULL,
    document_type VARCHAR(100) NOT NULL,
    document_reference VARCHAR(255),
    received_date DATE,
    verification_status VARCHAR(30) NOT NULL,
    remarks VARCHAR(255),

    FOREIGN KEY (claim_id)
        REFERENCES claim(claim_id)
);

INSERT INTO customer
(customer_code, full_name, date_of_birth, phone, email, address)
VALUES
('C001', 'Rahul Sharma', '1998-05-12',
 '9876543210', 'rahul@gmail.com', 'Bengaluru'),
('C002', 'Priya Nair', '1995-08-20',
 '9876543211', 'priya@gmail.com', 'Mysuru');

INSERT INTO insurance_product
(product_code, product_name, insurance_type, description, base_premium, active)
VALUES
('P001', 'Health Secure', 'Health',
 'Individual health insurance', 12000, TRUE),
('P002', 'Motor Protect', 'Vehicle',
 'Vehicle insurance coverage', 8000, TRUE);
 
 