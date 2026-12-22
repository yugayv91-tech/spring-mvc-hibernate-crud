# Spring Boot CRUD Application

A web application for managing users with role-based access control, built with Spring Boot, Spring Security, Spring Data JPA, Hibernate, Thymeleaf and MySQL.

## Technologies

- Java 17
- Spring Boot 3.5.9
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate 6
- MySQL 8
- Thymeleaf
- Jakarta Bean Validation
- Maven
- Embedded Apache Tomcat

## Features

### User Management

- Display all users
- Add new users
- Edit existing users
- Delete users
- Validate user input
- Display validation errors
- Persist data in MySQL

### Security

- Authentication using Spring Security
- Database-based authentication with `UserDetailsService`
- Password encryption using BCrypt
- Role-based access control
- Many-to-Many relationship between users and roles
- Support for multiple roles per user
- Custom login success handler
- Logout functionality

### Access Control

| Resource | Required role |
|---|---|
| `/login` | Public |
| `/admin/**` | ADMIN |
| `/user` | USER or ADMIN |

After successful authentication:

- ADMIN users are redirected to `/admin`.
- USER users are redirected to `/user`.

The `/user` page displays information about the currently authenticated user.

Only users with the ADMIN role can access user management pages.

## Data Access

The application uses Spring Data JPA and `JpaRepository` for database operations.

Main entities:

- `User` — implements `UserDetails`.
- `Role` — implements `GrantedAuthority`.

Users and roles are connected through a Many-to-Many relationship using the `users_roles` join table.

## Database Configuration

Create the database in MySQL:

```sql
CREATE DATABASE spring_mvc_crud;
```

The application uses Hibernate to manage the database schema.

## Environment Variables

The application uses environment variables to configure the database connection and initial administrator and user accounts.

### Database variables

| Variable | Description | Example |
|---|---|---|
| `DB_URL` | Database connection URL | `jdbc:mysql://localhost:3306/spring_mvc_crud` |
| `DB_USER` | MySQL username | `root` |
| `DB_PASSWORD` | MySQL password | `your_password` |

### Initial account variables

| Variable | Description |
|---|---|
| `APP_ADMIN_USERNAME` | Administrator username |
| `APP_ADMIN_PASSWORD` | Administrator password |
| `APP_USER_USERNAME` | Regular user username |
| `APP_USER_PASSWORD` | Regular user password |

The application creates the following roles automatically if they do not exist:

- `ROLE_ADMIN`
- `ROLE_USER`

It also creates the initial administrator and regular user accounts if their usernames are not already present.

Passwords are encrypted using BCrypt before being stored in the database.

Do not commit real credentials to the repository.

## Configuring Environment Variables in IntelliJ IDEA

1. Open **Run → Edit Configurations**.
2. Select `SpringBootCrudApplication`.
3. Find the **Environment variables** field.
4. Configure all required variables:

```text
DB_URL=jdbc:mysql://localhost:3306/spring_mvc_crud
DB_USER=root
DB_PASSWORD=your_password
APP_ADMIN_USERNAME=admin
APP_ADMIN_PASSWORD=your_admin_password
APP_USER_USERNAME=testuser
APP_USER_PASSWORD=your_user_password
```

5. Replace example passwords with your own passwords.
6. Apply the changes and click OK.

## Build and Run

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Make sure Java 17 is configured.
3. Configure all required environment variables.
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

Make sure all required environment variables are configured before starting the application.

## Application URLs

| URL | Description |
|---|---|
| `http://localhost:8080/login` | Login page |
| `http://localhost:8080/admin` | Administrator panel |
| `http://localhost:8080/admin/users` | User management |
| `http://localhost:8080/user` | Current user profile |

## Project Structure

```text
src/main/java/jm/task/
├── config/
│   ├── DataInitializer.java
│   ├── LoginSuccessHandler.java
│   └── WebSecurityConfig.java
├── controller/
│   ├── AdminController.java
│   ├── HomeController.java
│   ├── LoginController.java
│   ├── UserController.java
│   └── UserHomeController.java
├── model/
│   ├── Role.java
│   └── User.java
├── repository/
│   ├── RoleRepository.java
│   └── UserRepository.java
├── service/
│   ├── CustomUserDetailsService.java
│   ├── UserService.java
│   └── UserServiceImpl.java
└── SpringBootCrudApplication.java

src/main/resources/
├── application.properties
└── templates/
    ├── admin.html
    ├── login.html
    ├── user.html
    ├── user-form.html
    └── users.html
```

## Configuration

Application settings are stored in `application.properties`.

Hibernate schema management:

```properties
spring.jpa.hibernate.ddl-auto=update
```

This setting allows Hibernate to update the database schema based on entity definitions.

## Security Notes

- Passwords are stored as BCrypt hashes.
- Access to administrative endpoints is restricted to users with the ADMIN role.
- CSRF protection is enabled.
- Authentication is performed using credentials stored in the database.
- Initial accounts are configured through environment variables.
