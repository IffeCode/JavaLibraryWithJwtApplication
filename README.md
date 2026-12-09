# JavaLibraryWithJWTApplication

## OBS!
Please notice that this repository is a split from original repository, which is why commits aren't as many as to be expected.
Project from the original repository can be found at: https://github.com/IffeCode/JavaWebService/tree/main/JavaLibraryWithJwt where commits up to securityconfig,
can be found.

# JavaLibraryWithJWTApplication

A REST API developed using Java and Spring Boot as part of a backend project at Grit Academy.

The application demonstrates REST API development, CRUD operations, database management, JWT authentication, and role-based access control.

## Getting Started

- Start Docker Desktop
- Run docker compose up -d in the terminal inside the project och start the container by pressing the play button on docker desktop
- Verify that the PostgreSQL container har started
- Make sure the pgdatabasejwt databas is available
- Start the Spring Boot application in IntelliJ 
- Postman or Swagger UI can be user to interact with the API
- The API runs locally at http://localhost:8081

## Features

- Create, retrieve, update, and delete books.
- Create, retrieve, update, and delete authors.
- Associate books with authors.
- Register new users.
- Log in using a username and password.
- JWT authentication.
- Generate JWT tokens upon successful login.
- Include user roles in JWT tokens.
- Password hashing using BCrypt.
- Role-based access control with USER and ADMIN roles.
- ADMIN users can create, update, and delete books.
- USER and ADMIN users can retrieve books and authors.
- Borrow books as an authenticated user.
- Register returned books.
- Ensure users can only return their own loans.
- Prevent the same loan from being returned multiple times.
- Manage loan dates, due dates, and return dates.
- Validate incoming data using Jakarta Bean Validation.
- Centralized exception handling.
- Structured error responses with appropriate HTTP status codes.
- HATEOAS links for books and authors.
- API documentation using Swagger UI.
- Data persistence using PostgreSQL and Spring Data JPA.


## Authentication and Authorization

The API uses Spring Security together with OAuth2 Resource Server and JWT to authenticate users and manage their permissions.

When a user logs in successfully, a JWT token is generated containing the username and role. The token is then used to access protected endpoints.

Authenticated requests must include the following HTTP header:

    Authorization: Bearer YOUR_JWT_TOKEN

## User and Roles

The application uses a separate User entity to manage user accounts and login credentials.

Two roles are available:

- USER – can retrieve books and authors, borrow books, and return their own loans.
- ADMIN – can retrieve, create, update, and delete books.

Newly registered users are automatically assigned the USER role.

### User Registration

New users can register using the following endpoint:

    POST /api/users/register

Example JSON body:

    {
      "username": "testuser",
      "email": "testuser@example.com",
      "password": "SecurePassword123!"
    }

A successful registration returns 201 Created.

If the username or email address already exists, the API returns 409 Conflict.

### User Login

Users can log in using:

    POST /api/users/login

Example JSON body:

    {
      "username": "testuser",
      "password": "SecurePassword123!"
    }

Upon successful login, a JWT token is returned and can be used for subsequent requests to protected endpoints.

### Password Management

Passwords are never stored in plain text. They are hashed using BCrypt through Spring Security's PasswordEncoder before being saved in the database.

## API 

### JavaLibraryWithJwt REST API 

The application provides REST endpoints for managing books, authors and loans.

#### Books - "/api/books"

- GET /api/books/ – Retrieve all books.
- GET /api/books/{id} – Retrieve a specific book.
- POST /api/books – Create a new book.
- PUT /api/books/{id} – Update an existing book.
- DELETE /api/books/{id} – Delete a book.

ADMIN authorization is required to create, update and delete books.

#### Authors – /api/authors

- GET /api/authors/ – Retrieve all authors.
- GET /api/authors/{id} – Retrieve a specific author.
- POST /api/authors – Create a new author.
- PUT /api/authors/{id} – Update an existing author.
- DELETE /api/authors/{id} – Delete an author.

#### Users – /api/users

- POST /api/users/register – Register a new user.
- POST /api/users/login – Log in and receive a JWT token.

Registration and login are accessible without a JWT token.

#### Loans – /api/loans

- GET /api/loans/ – Retrieve all loans.
- GET /api/loans/{id} – Retrieve a specific loan.
- POST /api/loans/borrow – Borrow a book.
- POST /api/loans/{id}/return – Return a book.

Loan operations require authentication. When returning a book, the applicaiton verifies that the loan belongs to the autheticated user.

## Swagger UI

Swagger UI is used to explore and test the API's available endpoints.

When the application is running locally, the documentation is available at:

    http://localhost:8081/swagger-ui/index.html

Swagger UI allows API requests to be tested directly in the browser. The Authorize feature can be used to enter a JWT token and test protected endpoints.


## HATEOAS 

The API uses HATEOAS to include links to related resources in responses for books and authors.

This means that API responses contain navigational links, such as: 

- self - a link to the current resource
- books - a link back to the book collection
- authors - a link back to the author collection

HATEOAS makes it easier for the clients to navigate between resources without having to construct all URLs themselves.

## Application Structure

The application is organized into controllers, services, models, repositories and configuration classes.

### Book Model 

Book represents a book in the library.

The model contains information such as:

- Book ID.
- Title.
- Description.
- Associated author.

Book is connected to Author through a many-to-one relationship.

### Author Model

Author represents an author.

The model contains information such as:

- Author ID.
- First name.
- Last name.

An author can be associated with multiple books.

### User Model

User represents a registered user who can log in and access the library's functionality.

The model contains information such as:

- User ID.
- Username.
- Email address.
- Hashed password.
- User role.

### Loan Model

Loan represents an individual book loan.

The model contains information such as:

- Loan ID.
- User who borrowed the book.
- Borrowed book.
- Loan date.
- Due date.
- Return date.

When a book is returned, the return date is registered in returnDate. The information is saved in the database.

### BorrowRequest

BorrowRequest represents an incoming request to borrow a book.

The class contains the information required to create a loan, such as:

- Book ID.
- Due date.

The request is validated before the loan is processed.

### Controllers

Controllers handle incoming HTTP requests and return responses to the client.

The application contains controllers for:

- Books.
- Authors.
- Users.
- Loans.

They provide endpoints for CRUD operations, registration, login, and loan management.

### Services 

Service classes contain the application business logic.

They handle tasks such as: 

- Creating and updating books and authors.
- User registration.
- User authorization and JWT generation.
- Verifying user permission during loan operations.
- Creating new loans.
- Registrating returned books.

### Repositories

Repository interface handle the communication with the database through Spring Data JPA.

They provide functionality for retreiving, saving, updating and deleting data.

It handles: 

- Password hashing using BCrypt.
- JWT creation and verification.
- JWT authentication configuration.
- Role-based authorization.
- Protection of API endpoints.
- Public access to registration, login, and Swagger without a JWT token.

### GlobalExceptionHandler

GlobalExceptionHandler handles exceptions centrally and returns structured error responses.

This makes error handling more consistent and helps clients understand why an API request failed.

## Technologies

- Java 25
- Spring Boot
- Spring Web MVC
- Spring Security
- Spring Security OAuth2 Resource Server
- JWT
- Spring Data JPA
- Hibernate
- PostgreSQL
- Docker
- Jakarta Bean Validation
- Spring HATEOAS
- Swagger UI / OpenAPI
- REST API
- JSON
- Maven
- Postman
- BCrypt