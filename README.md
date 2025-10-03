# Todo Application - Spring Boot Demo

This Spring Boot application demonstrates a Todo REST API with two different storage implementations for comparison purposes:

1. **In-Memory List** - Uses a concurrent HashMap for storage
2. **H2 Database** - Uses JPA with H2 in-memory database

## Features

- Complete CRUD operations for Todos
- RESTful API endpoints
- Switchable storage implementations
- H2 console for database inspection
- Sample data initialization

## API Endpoints

### Todo Operations
- `GET /api/todos` - Get all todos
- `GET /api/todos/{id}` - Get todo by ID
- `POST /api/todos` - Create new todo
- `PUT /api/todos/{id}` - Update existing todo
- `DELETE /api/todos/{id}` - Delete todo

### Information
- `GET /api/info` - Get current implementation info

## Request/Response Format

### Todo Object
```json
{
  "id": 1,
  "title": "Sample Todo",
  "completed": false
}
```

### Create/Update Request
```json
{
  "title": "New Todo Item",
  "completed": false
}
```

## Switching Implementations

Edit `application.properties` and change the `todo.implementation` property:

### For In-Memory List:
```properties
todo.implementation=memory
```

### For H2 Database (default):
```properties
todo.implementation=database
```

## H2 Database Console

When using the database implementation, you can access the H2 console at:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:todoapp`
- Username: `sa`
- Password: `password`

## Running the Application

1. **Build the project:**
   ```bash
   mvn clean install
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

3. **Test the API:**
   ```bash
   # Get all todos
   curl http://localhost:8080/api/todos
   
   # Create a new todo
   curl -X POST http://localhost:8080/api/todos \
     -H "Content-Type: application/json" \
     -d '{"title": "Test Todo", "completed": false}'
   
   # Get implementation info
   curl http://localhost:8080/api/info
   ```

## Sample Data

Both implementations are initialized with sample todos:
- "Learn Spring Boot" (not completed)
- "Build REST API" (not completed) 
- "Complete Todo App" (not completed)
- "Set up H2 Database" (completed) - only in database implementation

## Project Structure

```
src/main/java/com/example/demo/
├── controllers/
│   ├── TodoController.java     # Main REST controller
│   └── InfoController.java     # Implementation info endpoint
├── entities/
│   ├── Todo.java              # JPA entity
│   └── User.java              # Additional entity
├── services/
│   ├── TodoInMemoryService.java   # In-memory implementation
│   └── TodoDatabaseService.java   # H2 database implementation
├── repositories/
│   └── TodoRepository.java       # JPA repository interface
├── interfaces/
│   └── TodoItf.java              # Service interface
├── records/
│   └── TodoRequest.java          # Request DTO
├── exceptions/
│   └── NotFoundException.java    # Custom exception
└── config/
    └── TodoConfig.java           # Configuration properties
```

## Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- H2 Database
- Jakarta Validation API
- Spring Boot DevTools (development)

## Comparison Notes

### In-Memory Implementation
- **Pros:** Fast, simple, no database setup required
- **Cons:** Data lost on restart, not suitable for production
- **Use case:** Development, testing, prototyping

### H2 Database Implementation  
- **Pros:** Persistent within session, supports complex queries, closer to production setup
- **Cons:** Slightly more overhead, requires JPA knowledge
- **Use case:** Development with persistence, learning JPA, closer to production environment

Both implementations use the same interface (`TodoItf`), demonstrating the Strategy pattern and dependency injection in Spring Boot.