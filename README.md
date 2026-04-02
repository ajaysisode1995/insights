# INSIGHTS - Blog Management System

A comprehensive Spring Boot REST API application for managing blog posts, comments, categories, and users with complete CRUD operations.

## 📋 Project Overview

**INSIGHTS** is a modern, scalable blog management platform built with Spring Boot that covers all types of blogging functionality. It provides a robust REST API for managing posts, comments, user accounts, and content categories.

## 🛠️ Tech Stack

| Component | Version |
|-----------|---------|
| **Java** | 21 |
| **Spring Boot** | 4.0.3 |
| **Database** | MySQL |
| **Build Tool** | Maven |
| **ORM** | JPA/Hibernate |
| **API Documentation** | Swagger/OpenAPI 3.0 |
| **Mapping** | ModelMapper |

## 📦 Key Dependencies

```xml
- Spring Boot Starter Web (MVC)
- Spring Boot Starter Data JPA
- Spring Boot Actuator
- Spring Boot DevTools
- Lombok (for boilerplate reduction)
- ModelMapper (for DTO mapping)
- MySQL Connector/J
- SpringDoc OpenAPI 3.0 (Swagger UI)
```

## 🏗️ Project Structure

```
insights/
├── src/main/java/com/ajay/insights/
│   ├── InsightsApplication.java          # Main Spring Boot Application
│   ├── config/                           # Configuration Classes
│   │   ├── ContentConfig.java           # Content Configuration
│   │   └── ModelMapperConfig.java       # ModelMapper Configuration
│   ├── controller/                       # REST Controllers
│   │   ├── UserController.java
│   │   ├── PostController.java
│   │   ├── CommentController.java
│   │   └── CategoryController.java
│   ├── service/                          # Business Logic Layer
│   │   ├── UserService.java
│   │   ├── PostService.java
│   │   ├── CommentService.java
│   │   ├── CategoryService.java
│   │   └── impl/                         # Service Implementations
│   ├── entity/                           # JPA Entities
│   │   ├── User.java
│   │   ├── Post.java
│   │   ├── Comment.java
│   │   └── Category.java
│   ├── dto/                              # Data Transfer Objects
│   │   ├── UserDto.java
│   │   ├── PostDto.java
│   │   ├── CommentDto.java
│   │   ├── CategoryDto.java
│   │   └── UserSummaryDto.java
│   ├── request/                          # Request Objects
│   │   ├── UserRegistrationRequest.java
│   │   ├── UserUpdateRequest.java
│   │   ├── PostCreatedRequest.java
│   │   ├── PostUpdatedRequest.java
│   │   ├── CommentCreatedRequest.java
│   │   ├── CommentUpdatedRequest.java
│   │   ├── CategoryCreateRequest.java
│   │   └── CategoryUpdateRequest.java
│   ├── response/                         # Response Objects
│   ├── repo/                             # Spring Data JPA Repositories
│   │   ├── UserRepo.java
│   │   ├── PostRepo.java
│   │   ├── CommentRepo.java
│   │   └── CategoryRepo.java
│   ├── mapper/                           # Custom Mappers
│   │   └── GenericMapper.java
│   ├── error/                            # Error Handling
│   │   └── ErrorResponse.java
│   └── exception/                        # Custom Exceptions
│       ├── GlobalAPIExceptionHandler.java
│       ├── UserAlreadyExistsException.java
│       ├── CategoryAlreadyExistsException.java
│       └── ResourceNotFoundException.java
├── src/main/resources/
│   ├── application.properties             # Application Configuration
│   ├── static/                            # Static Resources
│   └── templates/                         # HTML Templates
├── src/test/java/                         # Unit Tests
├── pom.xml                                # Maven Configuration
└── README.md                              # This File
```

## 🗄️ Database Schema

### Core Entities

#### 1. **User**
- Manages user accounts and authentication
- Fields: id, name, email, password, createdAt, updatedAt
- One-to-Many relationship with Posts
- One-to-Many relationship with Comments

#### 2. **Post**
- Represents individual blog posts
- Fields: id, title, content, slug, status, authorId, createdAt, updatedAt, publishedAt
- Status: DRAFT, PUBLISHED, ARCHIVED
- Many-to-One relationship with User (author)
- One-to-Many relationship with Comments
- Many-to-Many relationship with Categories

#### 3. **Comment**
- Represents comments on posts
- Fields: id, content, postId, userId, createdAt, updatedAt
- Many-to-One relationship with Post
- Many-to-One relationship with User

#### 4. **Category**
- Represents post categories/tags
- Fields: id, name, description, createdAt, updatedAt
- Many-to-Many relationship with Posts

## 🔌 API Endpoints

### User Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users/register` | Register a new user |
| GET | `/api/users/{id}` | Get user by ID |
| GET | `/api/users/email/{email}` | Get user by email |
| GET | `/api/users` | Get all users (paginated) |
| PUT | `/api/users/{id}` | Update user details |
| DELETE | `/api/users/{id}` | Delete user account |

### Post Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/posts` | Create new post |
| GET | `/api/posts/{id}` | Get post by ID |
| GET | `/api/posts` | Get all posts (paginated) |
| GET | `/api/posts/author/{authorId}` | Get posts by author |
| GET | `/api/posts/status/{status}` | Get posts by status |
| PUT | `/api/posts/{id}` | Update post |
| DELETE | `/api/posts/{id}` | Delete post |

### Comment Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/comments` | Create comment |
| GET | `/api/comments/{id}` | Get comment by ID |
| GET | `/api/comments/post/{postId}` | Get all comments on a post |
| PUT | `/api/comments/{id}` | Update comment |
| DELETE | `/api/comments/{id}` | Delete comment |

### Category Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/categories` | Create category |
| GET | `/api/categories/{id}` | Get category by ID |
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/name/{name}` | Search category by name |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category |

## 🚀 Getting Started

### Prerequisites
- Java 21 or higher
- MySQL 8.0+
- Maven 3.6+
- Git (optional)

### Installation Steps

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd insights
   ```

2. **Configure Database Connection**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/insights
   spring.datasource.username=root
   spring.datasource.password=root
   ```
   
   Create the database:
   ```sql
   CREATE DATABASE insights;
   ```

3. **Build the Project**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```
   
   Or using Java directly:
   ```bash
   java -jar target/insights-0.0.1-SNAPSHOT.jar
   ```

5. **Access the Application**
   - API Base URL: `http://localhost:8181`
   - Swagger UI: `http://localhost:8181/swagger-ui/index.html`
   - API Docs: `http://localhost:8181/v3/api-docs`

## 📊 Default Configuration

| Property | Value |
|----------|-------|
| **Application Name** | insights |
| **Server Port** | 8181 |
| **Database Driver** | MySQL (com.mysql.cj.jdbc.Driver) |
| **JPA DDL Strategy** | update |
| **Actuator Enabled** | Yes |

## 🔐 Exception Handling

The application includes global exception handling with custom exceptions:

- **UserAlreadyExistsException**: Thrown when attempting to register a user with existing email
- **CategoryAlreadyExistsException**: Thrown when attempting to create a duplicate category
- **ResourceNotFoundException**: Thrown when requested resource is not found
- **MethodArgumentNotValidException**: Handled for validation errors

All exceptions return standardized error responses with HTTP status codes.

## 🛡️ Error Response Format

```json
{
  "status": 400,
  "message": "Error message describing the issue",
  "success": false,
  "timestamp": "2026-04-02T10:30:00"
}
```

## 🔧 Development Tools

### Swagger/OpenAPI Documentation
- Interactive API documentation available at: `http://localhost:8181/swagger-ui/index.html`
- Try out API endpoints directly from the UI
- View request/response schemas

### Spring Boot Actuator
- Health check: `http://localhost:8181/actuator/health`
- Application metrics and monitoring available

### DevTools
- Automatic application restart on file changes
- Live reload support for templates and static files

## 🧪 Testing

Run tests with:
```bash
mvn test
```

Test classes located in: `src/test/java/com/ajay/insights/`

## 📝 Logging

- Default logging level: INFO
- Logs are output to console and can be configured in `application.properties`

## 🏛️ Design Patterns Used

1. **MVC Pattern**: Separation of Model, View, and Controller layers
2. **DTO Pattern**: Data Transfer Objects for API communication
3. **Repository Pattern**: Abstraction over data access logic
4. **Service Layer Pattern**: Business logic encapsulation
5. **Global Exception Handler**: Centralized exception management
6. **Mapper Pattern**: Object-to-object mapping using ModelMapper

## 🔄 Workflow

1. **Request** → Controller → Service → Repository → Database
2. **Response** → Entity → DTO (via ModelMapper) → JSON → Client

## 📚 API Documentation Standards

- All endpoints return consistent JSON responses
- Requests use appropriate HTTP methods (GET, POST, PUT, DELETE)
- Responses include proper HTTP status codes
- Pagination supported for list endpoints
- Input validation on all requests

## 🚀 Performance Features

- **Lazy Loading**: Used in entity relationships to prevent N+1 queries
- **Pagination**: Implemented for large datasets
- **Database Indexing**: Applied to frequently queried fields
- **Spring DevTools**: Speeds up development cycle
- **Actuator**: Real-time application monitoring

## 📦 Deployment

### Maven Build
```bash
mvn clean package
```

### Docker Deployment (Optional)
```bash
docker build -t insights:0.0.1 .
docker run -p 8181:8181 insights:0.0.1
```

## 🐛 Troubleshooting

### Database Connection Issues
- Verify MySQL is running
- Check credentials in `application.properties`
- Ensure database exists

### Port Already in Use
- Change port in `application.properties`: `server.port=8182`
- Or kill existing process using port 8181

### Compilation Errors
- Ensure Java 21 is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Rebuild: `mvn clean install`

## 📄 License

This project is part of AMDOCS Desktop collection.

## 👤 Developer

- **Author**: Ajay
- **Project**: INSIGHTS Blog Management System

## 📞 Support

For issues or questions, please contact the development team or check the project documentation.

---

**Last Updated**: April 2, 2026  
**Version**: 0.0.1-SNAPSHOT
