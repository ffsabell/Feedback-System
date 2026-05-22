# Customer Feedback System

A web application built with Java Spring Boot, Thymeleaf, and MySQL for collecting and managing customer feedback.

## Features
- User registration and login
- Admin dashboard to view, edit, and delete feedback
- Feedback submission and editing

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- Thymeleaf
- MySQL
- Lombok

## Getting Started
1. Update `src/main/resources/application.properties` with your MySQL credentials.
2. Create the database in MySQL:
   ```sql
   CREATE DATABASE feedbackdb;
   ```
3. Build and run the project:
   ```sh
   mvn spring-boot:run
   ```
4. Open [http://localhost:8080](http://localhost:8080) in your browser.

## Project Structure
- `controller/` - Spring MVC controllers
- `model/` - JPA entities
- `repository/` - Spring Data JPA repositories
- `service/` - Business logic (to be implemented)
- `templates/` - Thymeleaf HTML templates

---

For any issues, please check your MySQL connection and dependencies in `pom.xml`.
