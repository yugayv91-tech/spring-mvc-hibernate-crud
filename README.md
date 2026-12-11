# Spring MVC Hibernate CRUD

A web application for managing users, built with Spring MVC, Hibernate, Thymeleaf and MySQL.

## Technologies

- Java 17
- Spring Framework 6
- Spring MVC
- Hibernate 6
- JPA
- MySQL 8
- Thymeleaf
- Maven
- Apache Tomcat 11
- Jakarta Bean Validation

## Features

- Display all users
- Add a new user
- Edit existing users
- Delete users
- Validate user input
- Display validation errors
- Persist data in MySQL

## Configuration

Create a MySQL database:

```sql
CREATE DATABASE spring_mvc_crud;
```

Configure the following environment variables:

- `DB_URL` — `jdbc:mysql://localhost:3306/spring_mvc_crud`
- `DB_USER` — your MySQL username
- `DB_PASSWORD` — your MySQL password

## Build and Run

Build the project:

```bash
mvn clean package
```

Deploy the generated WAR file from the `target` directory to Apache Tomcat 11.

Open the application in your browser:

```text
http://localhost:8080/spring-mvc-crud/
```

## Project Structure

```text
src/main/java/jm/task/
├── config/
├── controller/
├── dao/
├── model/
└── service/

src/main/resources/
├── templates/
└── application.properties
```