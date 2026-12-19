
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

### Configuring Tomcat in IntelliJ IDEA

1. Open Run → Edit Configurations.
2. Select your Tomcat Server configuration.
3. Open the Server tab.
4. Find the Environment variables field.
5. Add the following variables:

```text
DB_URL=jdbc:mysql://localhost:3306/spring_mvc_crud
DB_USER=root
DB_PASSWORD=your_password
```

6. Apply the changes and restart Tomcat.

Replace `your_password` with your actual MySQL password.

### Configuring Tomcat on Windows

Before starting Tomcat, configure the environment variables in Windows or in the terminal session.

Example in PowerShell:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/spring_mvc_crud"
$env:DB_USER="root"
$env:DB_PASSWORD="your_password"
```

Then start Tomcat from the same PowerShell session.

## Build and Run

Build the project using Maven:

```bash
mvn clean package
```

The generated WAR file will be located in:

```text
target/spring-mvc-crud.war
```

Deploy the WAR file to Apache Tomcat 11.

Open the application:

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
└── templates/
```
