# Vue Vben Admin Spring Boot Implementation

This is a Spring Boot implementation of the Vue Vben Admin backend API, generated based on the mock services from the original project.

## Features

- Complete REST API implementation matching the original mock services
- JWT-based authentication with access and refresh tokens
- OpenAPI 3.0 documentation with Swagger UI
- H2 in-memory database for development
- CORS configuration for frontend integration
- Mock data generation using Datafaker library

## Project Structure

```
src/main/java/com/vben/admin/
├── VbenAdminApplication.java          # Main application class
├── common/
│   └── response/                      # Common response classes
├── config/                           # Configuration classes
├── controller/                       # REST controllers
├── dto/                             # Data transfer objects
├── entity/                          # JPA entities
├── repository/                      # Data repositories
├── service/                         # Business logic services
└── util/                           # Utility classes
```

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/logout` - User logout
- `POST /api/auth/refresh` - Refresh access token
- `GET /api/auth/codes` - Get user permission codes

### User Management
- `GET /api/user/info` - Get current user information

### Menu Management
- `GET /api/menu/all` - Get user menus
- `GET /api/system/menu/list` - Get system menu list
- `GET /api/system/menu/name-exists` - Check menu name existence
- `GET /api/system/menu/path-exists` - Check menu path existence

### Department Management
- `GET /api/system/dept/list` - Get department list
- `POST /api/system/dept` - Create department
- `PUT /api/system/dept/{id}` - Update department
- `DELETE /api/system/dept/{id}` - Delete department

### Role Management
- `GET /api/system/role/list` - Get paginated role list with filtering

### Table Data
- `GET /api/table/list` - Get paginated table data with sorting

### File Upload
- `POST /api/upload` - Upload file

### Demo & Test
- `GET /api/demo/bigint` - Big integer demo
- `GET /api/status` - Test status endpoint
- `GET /api/test` - Test GET endpoint
- `POST /api/test` - Test POST endpoint

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone or extract the project
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Default Users

The application comes with three pre-configured users:

| Username | Password | Role  | Home Path   |
|----------|----------|-------|-------------|
| vben     | 123456   | super | -           |
| admin    | 123456   | admin | /workspace  |
| jack     | 123456   | user  | /analytics  |

### API Documentation

Once the application is running, you can access:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **H2 Console**: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`, Username: `sa`, Password: `password`)

### Authentication

Most endpoints require authentication. To authenticate:

1. Send a POST request to `/api/auth/login` with username and password
2. Use the returned `accessToken` in the `Authorization` header as `Bearer {token}`
3. The refresh token is automatically set as an HTTP-only cookie

Example login request:
```json
{
  "username": "vben",
  "password": "123456"
}
```

Example authenticated request:
```bash
curl -H "Authorization: Bearer YOUR_ACCESS_TOKEN" http://localhost:8080/api/user/info
```

## Configuration

Key configuration properties in `application.yml`:

- `jwt.access.secret`: JWT access token secret
- `jwt.access.expiration`: Access token expiration (7 days)
- `jwt.refresh.secret`: JWT refresh token secret
- `jwt.refresh.expiration`: Refresh token expiration (30 days)
- `server.port`: Server port (default: 8080)

## Mock Data

The application generates mock data using the Datafaker library for:
- Departments (with tree structure)
- Roles (with pagination and filtering)
- Table data (with sorting and pagination)

## Development Notes

- The application uses H2 in-memory database, so data is reset on restart
- JWT token validation is simplified for demo purposes
- File upload returns a mock URL
- Some endpoints include artificial delays to simulate real-world latency
- CORS is configured to allow requests from any origin for development

## Production Considerations

For production deployment, consider:

1. Replace H2 with a persistent database (PostgreSQL, MySQL, etc.)
2. Implement proper password hashing (BCrypt)
3. Use environment variables for JWT secrets
4. Implement proper file upload handling
5. Add comprehensive validation and error handling
6. Configure proper CORS origins
7. Add rate limiting and security headers
8. Implement proper logging and monitoring

## Testing

You can test the API using:
- Swagger UI at `http://localhost:8080/swagger-ui.html`
- Postman or any HTTP client
- cURL commands

The provided OpenAPI specification (`openapi.yaml`) can be imported into API testing tools for comprehensive testing.
