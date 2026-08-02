# Smart Expense Tracker API

A RESTful API built using **Java**, **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing personal expenses. The application allows users to add, retrieve, filter, calculate, and delete expense records. The project also includes **OpenAPI (Swagger)** documentation for interactive API testing and **JUnit 5** test cases.

---

# Project Overview

The Smart Expense Tracker API is designed to simplify personal expense management by providing RESTful services for common expense operations.

The project follows a layered architecture consisting of:

- Controller Layer
- Service Layer
- Repository Layer
- Entity Layer
- Exception Handling Layer

This project was developed as part of the **Software Engineering Apprenticeship 2026 Take-Home Assignment**.

---

# Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense
- Global exception handling
- Swagger/OpenAPI documentation
- Unit testing using JUnit 5

---

# Technology Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger/OpenAPI
- JUnit 5
- Postman

---

# Prerequisites

Before running this project, make sure you have installed:

- Java 21
- Maven 3.9 or above
- MySQL 8.x
- Eclipse IDE / IntelliJ IDEA

---

# Project Structure

```
Smart-Expense-Tracker-API
│
├── README.md
├── AI_NOTES.md
├── pom.xml
├── mvnw
├── mvnw.cmd
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── controller
│   │   │   ├── service
│   │   │   ├── serviceImpl
│   │   │   ├── repository
│   │   │   ├── model
│   │   │   ├── exceptionhandler
│   │   │   ├── exceptions
│   │   │   ├── util
│   │   │   └── SmartExpensesTrackerApiApplication.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
```

---

# Expense Model

Each expense contains the following fields.

| Field    | Data Type |
|----------|-----------|
| id       | Integer   |
| title    | String    |
| amount   | Double    |
| category | String    |
| date     | LocalDate |

Example

```json
{
    "id":1,
    "title":"House Rent",
    "amount":12000,
    "category":"Home Expenses",
    "date":"2026-08-01"
}
```

---

# API Endpoints

## 1. Add Expense

Method

```
POST
```

Endpoint

```
/expenses
```

---

## 2. View All Expenses

Method

```
GET
```

Endpoint

```
/expenses
```

---

## 3. Filter Expenses By Category

Method

```
GET
```

Endpoint

```
/expenses/category/{category}
```

Example

```
/expenses/category/Food
```

---

## 4. Calculate Total Expenses

Method

```
GET
```

Endpoint

```
/expenses/total
```

---

## 5. Calculate Total Expenses By Category

Method

```
GET
```

Endpoint

```
/expenses/total/{category}
```

Example

```
/expenses/total/Food
```

---

## 6. Delete Expense

Method

```
DELETE
```

Endpoint

```
/expenses/id/{id}
```

(Change this endpoint if your actual controller mapping is different.)

---

# API Response Example

```json
{
    "statusCode":200,
    "message":"Expense Created Successfully",
    "data":{
        "id":1,
        "title":"House Rent",
        "amount":12000,
        "category":"Home Expenses",
        "date":"2026-08-01"
    }
}
```

---

# Exception Handling

Global exception handling has been implemented using **@RestControllerAdvice**.

Custom exceptions include:

- ExpenseNotFoundException
- ExpenseNotFoundByIdException
- ExpenseNotFoundByCategoryException

---

# Database Configuration

Database Used

```
MySQL
```

Example configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expence_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# Installation

Clone the repository

```bash
git clone https://github.com/ayaanahmed2910/Smart-Expense-Tracker-API.git
```

Move into the project

```bash
cd Smart-Expense-Tracker-API
```

---

# Install Dependencies

```bash
mvn clean install
```

---

# Start the Server

```bash
mvn spring-boot:run
```

Or run

```
SmartExpensesTrackerApiApplication.java
```

from Eclipse or IntelliJ IDEA.

---

# Running Tests

Execute

```bash
mvn test
```

---

# API Documentation

Swagger/OpenAPI documentation is available after starting the application.

Open

```
http://localhost:8085/swagger-ui/index.html
```

You can test all APIs directly from the browser.

---

# Testing

The application was tested using

- Swagger UI
- Postman
- JUnit 5

---

# Bonus Feature Implemented

OpenAPI / Swagger Documentation

Interactive API documentation has been integrated using SpringDoc OpenAPI, allowing users to explore and test all REST endpoints directly from the browser.

---

# Future Enhancements

- Update Expense API
- Search Expenses
- Monthly Expense Summary
- JWT Authentication
- Docker Support
- Cloud Deployment

---

# Author

**Ayaan Ahmed**

Software Engineering Apprenticeship 2026

Spring Boot REST API Project