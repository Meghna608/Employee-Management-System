EMPLOYEE MANAGEMENT SYSTEM - Spring Boot + Hibernate/JPA + MySQL + HTML/CSS/JS

Requirements: Java 17, Maven, MySQL 8, Eclipse/STS or IntelliJ.

1. Create database (optional; createDatabaseIfNotExist=true):
   CREATE DATABASE employee_db;
2. Open src/main/resources/application.properties and set spring.datasource.password to your MySQL password.
3. Import as Existing Maven Project in Eclipse (File > Import > Maven > Existing Maven Projects).
4. Run EmployeeManagementApplication.java as Java Application.
5. Open http://localhost:8080 in browser.
6. REST endpoints:
   GET    /api/employees
   GET    /api/employees/{id}
   POST   /api/employees
   PUT    /api/employees/{id}
   DELETE /api/employees/{id}

Note: This is a learning/demo starter. For production add authentication, authorization, stronger validation,
centralized exception handling, pagination, and restrict CORS. Never commit database credentials.
