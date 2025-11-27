# Spring-boot-ecommerce

**Spring Boot Back-End for E-Commerce Platform**

## Project Overview
Spring-boot-ecommerce is a Spring Boot back-end application that integrates a MySQL database with an Angular front-end to create a fully functional e-commerce system. The project handles customer management, cart and order processing, and database interaction, implementing entity relationships and back-end services for seamless operation.

## Features
- **Database Integration**: Connects to MySQL database and maps entities according to provided ERD.
- **Entity Relationships**: Implements OneToMany and ManyToMany relationships using JPA/Hibernate.
- **Order Management**: Handles customer carts, order placement, and tracking numbers.
- **Data Validation**: Ensures required fields are populated and prevents empty cart submissions.
- **REST Services**: Provides services for handling purchases and back-end business logic.
- **Cross-Origin Support**: Enables Angular front-end to communicate with the back-end seamlessly.

## Prerequisites
- Java 17+ (or compatible)
- Maven 3.8+
- MySQL 8+
- IntelliJ IDEA (recommended)
- Basic knowledge of SQL and D287 Java Frameworks concepts

## Installation & Setup
1. Clone the repository:  
```
   git clone https://github.com/k-higg/spring-boot-ecommerce.git

   Navigate to the project directory:
```
cd Spring-boot-ecommerce

Ensure MySQL is running and import the provided database schema.

Update application.properties with your database credentials.

Build and run the application with Maven:
```
    mvn clean install
    mvn spring-boot:run

    Launch the Angular front-end (on port 4200) and verify connectivity with the back-end (default port 8080).
```
## Project Structure
├── BootStrapData/       # Bootstrap data loader
├── config/              # Application configuration
├── controllers/         # REST controllers
├── dao/                 # Repository interfaces
├── entities/            # JPA entity classes
├── services/            # Business logic and service classes
└── SpringBootEcommerceApplication.java  # Main Spring Boot entry point

Usage
```
    Access the Angular front-end at http://localhost:4200.

    Add customers and place orders to see the back-end logic in action.

    Orders generate tracking numbers, update database tables, and enforce cart validation rules.
```
Technologies Used
```
    Java 17

    Spring Boot 3.3.6

    Lombok 1.18.36

    JPA / Hibernate

    MySQL 8

    Maven 3.8+
```
