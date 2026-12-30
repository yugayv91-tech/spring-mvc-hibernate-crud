# Spring Boot CRUD Application

A web application for managing users with role-based access control. Built with Spring Boot, Spring Security, Spring Data JPA, Hibernate, Thymeleaf, MySQL and Bootstrap 5.1.3.

## Technologies

- Java 17
- Spring Boot 3.5.9
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate 6
- MySQL 8
- Thymeleaf
- Bootstrap 5.1.3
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
- Prevent duplicate usernames
- Validate first and last names to prevent numeric characters
- Display validation errors
- Preserve the existing password when the password field is left empty during editing
- Persist data in MySQL

### User Interface

- Responsive interface built with Bootstrap 5.1.3
- Sidebar navigation
- Top navigation bar
- Updated administrator panel
- User management table with Bootstrap styling
- Bootstrap modal windows for editing and deleting users
- Styled login and user profile pages

### Security

- Authentication using Spring Security
- Database-based authentication with UserDetailsService
- Password encryption using BCrypt
- Role-based access control
- Many-to-Many relationship between users and roles
- Support for multiple roles per user
- Custom login success handler
- Logout functionality

## Access Control

| Resource | Required role |
|---|---|
| `/login` | Public |
| `/admin/**` | ADMIN |
| `/user` | USER or ADMIN |

After successful authentication:

- ADMIN users are redirected to `/admin`.
- USER users are redirected to `/user`.
- The `/user` page displays information about the currently authenticated user.
- Only users with the ADMIN role can access user management pages.

## Application Architecture

The application follows a layered architecture.

### Controller Layer

Handles HTTP requests, processes user input and returns Thymeleaf views.

- `AdminController` — handles administrator panel requests.
- `HomeController` — handles the home page.
- `LoginController` — handles login page requests.
- `UserController` — handles user management operations.
- `UserHomeController` — displays the authenticated user's profile.

### Service Layer

Contains business logic and separates controllers from database operations.

- `UserService` — interface defining user management operations.
- `UserServiceImpl` — implements user management, password encoding and username uniqueness checks.
- `RoleService` — interface defining role retrieval and validation operations.
- `RoleServiceImpl` — implements role management operations, including retrieving roles by their IDs.
- `CustomUserDetailsService` — loads users from the database for Spring Security authentication.

### Repository Layer

Responsible for database access using Spring Data JPA.

- `UserRepository` — provides user database operations and username lookup.
- `RoleRepository` — provides role database operations and role lookup.

### Model Layer

Contains JPA entities representing database tables.

- `User` — represents a user and implements `UserDetails`.
- `Role` — represents a role and implements `GrantedAuthority`.

### Configuration Layer

Contains application and security configuration.

- `WebSecurityConfig` — configures authentication, authorization, password encoding and security filters.
- `LoginSuccessHandler` — redirects users according to their assigned roles after successful authentication.
- `DataInitializer` — initializes roles and initial administrator and regular user accounts.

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

**Do not commit real credentials to the repository.**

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

Replace example passwords with your own passwords.

5. Apply the changes and click **OK**.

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
src/
└── main/
    ├── java/
    │   └── jm/task/
    │       ├── config/
    │       ├── controller/
    │       ├── model/
    │       ├── repository/
    │       └── service/
    └── resources/
        ├── static/
        │   └── css/
        │       └── app.css
        └── templates/
            ├── admin.html
            ├── login.html
            ├── user-form.html
            ├── user.html
            └── users.html
```
