# Spring Boot CRUD Application

A web application for managing users, built with Spring Boot, Spring Data JPA, Hibernate, Thymeleaf and MySQL.

## Technologies

- Java 17
- Spring Boot 3.5.9
- Spring MVC
- Spring Data JPA
- Hibernate 6
- MySQL 8
- Thymeleaf
- Jakarta Bean Validation
- Maven
- Embedded Apache Tomcat

## Features

- Display all users
- Add a new user
- Edit existing users
- Delete users
- Validate user input
- Display validation errors
- Persist data in MySQL

## Data Access

The application uses Spring Data JPA with JpaRepository
for database operations.

## Database Configuration

Create the database in MySQL:

```sql
CREATE DATABASE spring_mvc_crud;
```

## Environment Variables

The application uses environment variables to configure the database connection.

Set the following variables:

| Variable | Description | Example |
|---|---|---|
| DB_URL | Database connection URL | jdbc:mysql://localhost:3306/spring_mvc_crud |
| DB_USER | MySQL username | root |
| DB_PASSWORD | MySQL password | your_password |

Do not commit real database credentials to the repository.

### Configuring Environment Variables in IntelliJ IDEA

1. Open **Run → Edit Configurations**.
2. Select `SpringBootCrudApplication`.
3. Find the **Environment variables** field.
4. Add the following variables:

```text
DB_URL=jdbc:mysql://localhost:3306/spring_mvc_crud
DB_USER=root
DB_PASSWORD=your_password
```

5. Replace `your_password` with your actual MySQL password.
6. Apply the changes.

## Build and Run

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Make sure Java 17 is configured.
3. Configure the database environment variables.
4. Run the `SpringBootCrudApplication` class.

The application starts with an embedded Tomcat server on port `8080`.

### Using Maven

Build the project:

```bash
mvn clean package
```

The generated JAR file will be located in:

```text
target/spring-mvc-crud-1.0-SNAPSHOT.jar
```

Run the application:

```bash
java -jar target/spring-mvc-crud-1.0-SNAPSHOT.jar
```

Make sure the database environment variables are configured before starting the application.

## Application URL

Open the application in your browser:

```text
http://localhost:8080/
```

## Project Structure

```text
src/main/java/jm/task/
├── controller/
├── model/
├── repository/
├── service/
└── SpringBootCrudApplication.java

src/main/resources/
├── application.properties
└── templates/
```

## Configuration

Application settings are stored in `application.properties`.

Hibernate schema management is configured using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

This setting allows Hibernate to update the database schema based on entity definitions.