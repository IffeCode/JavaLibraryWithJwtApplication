# JavaLibraryWithJWTApplication

## OBS!
Please notice that this repository is a split from original repository, which is why commits aren't as many as to be expected.
Project from the original repository can be found at: https://github.com/IffeCode/JavaWebService where commits up to securityconfig,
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

A successful registration returns `201 Created`.

If the username or email address already exists, the API returns `409 Conflict`.

### User Login

Users can log in using:

    POST /api/users/login

Example JSON body:

    {
      "username": "testuser",
      "password": "SecurePassword123!"
    }

Upon successful login, a JWT token is returned and can be used for subsequent requests to protected endpoints.