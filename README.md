# Insurance Policy and Claims Administration System

## 1. Project Overview

The Insurance Policy and Claims Administration System is a web-based application developed to manage insurance customers, insurance products, policies, claims and claim document records.

The application provides a centralized platform for maintaining insurance-related information and performing basic administrative operations.

## 2. Technologies Used

**Frontend:**
- Angular
- HTML
- CSS
- TypeScript

**Backend:**
- Java
- Spring Boot
- Spring Data JPA
- Maven
- REST APIs

**Database:**
- MySQL

**API Testing:**
- Postman

## 3. Project Modules

1. Customer Management
2. Insurance Product Management
3. Policy Management
4. Claim Management
5. Claim Document Management

## 4. Project Structure

- `insurance-frontend/` – Angular frontend application.
- `src/` – Spring Boot backend source code.
- `database/` – MySQL database SQL script.
- `postman/` – Postman API collection.
- `pom.xml` – Maven project configuration.
- `mvnw` and `mvnw.cmd` – Maven wrapper scripts.

## 5. Database Setup

1. Open MySQL Workbench.
2. Open the SQL script available in the `database` folder.
3. Execute the script to create the database, tables and sample records.
4. Configure the database connection in the Spring Boot application configuration.

## 6. Running the Backend

1. Open the project in VS Code.
2. Configure the MySQL connection details.
3. Open a terminal in the project root directory.
4. Run:

```bash
mvnw.cmd spring-boot:run
```

The backend application runs on the configured Spring Boot port.

## 7. Running the Frontend

1. Open a separate terminal.
2. Navigate to the frontend directory:

```bash
cd insurance-frontend
```

3. Install dependencies:

```bash
npm install
```

4. Start the Angular application:

```bash
ng serve
```

5. Open `http://localhost:4200` in your browser.

## 8. API Testing

The Postman collection is available in the `postman` folder.

It contains API requests for testing the application's customer, insurance product, policy, claim and claim document modules.

## 9. Project Objective

The objective is to simplify the administrative management of insurance records through a web-based application with an Angular frontend, Spring Boot backend and MySQL database.

## 10. Project Scope

The system focuses on maintaining customer, product, policy, claim and claim document metadata. It does not implement automated underwriting, premium payment processing or automated legal claim decisions.