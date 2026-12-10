# PantryPal – Grocery Inventory REST API

A backend REST API for managing a grocery inventory, built with **Spring Boot**, **Spring Data JPA** and **PostgreSQL**.

> Started from an open-source Spring Boot + MongoDB CRUD demo, then migrated to PostgreSQL with JPA and rebuilt with a layered architecture and REST endpoints.

## Tech Stack
- Java 21
- Spring Boot 4 (Spring Web MVC, Spring Data JPA)
- PostgreSQL
- Hibernate
- Lombok
- Maven

## Architecture
```
Controller  →  Service  →  Repository  →  PostgreSQL
(REST API)    (business logic)  (JpaRepository)
```
- **Controller** – handles HTTP requests and responses
- **Service** – business logic, e.g. throws an error when an item is not found
- **Repository** – database access using Spring Data JPA derived queries

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/items` | Get all items |
| GET | `/api/items/{id}` | Get an item by id |
| GET | `/api/items/search?keyword=milk` | Search items by name (case-insensitive, partial match) |
| GET | `/api/items/category/{category}` | Get items in a category |
| POST | `/api/items` | Add a new item |
| PUT | `/api/items/{id}` | Update an item |
| DELETE | `/api/items/{id}` | Delete an item |

### Sample request body
```json
{
  "name": "Milk",
  "quantity": 2,
  "category": "dairy"
}
```

## Running Locally
1. Install PostgreSQL and make sure it is running on `localhost:5432`.
2. Set your database password as an environment variable:
   ```
   DB_PASSWORD=your_password
   ```
3. Check `src/main/resources/application.properties`:
   ```
   spring.datasource.url=jdbc:postgresql://localhost:5432/postgres
   spring.datasource.username=postgres
   spring.datasource.password=${DB_PASSWORD}
   spring.jpa.hibernate.ddl-auto=update
   ```
4. Run the app:
   ```
   cd Pantry-pal
   ./mvnw spring-boot:run
   ```
5. The API runs at `http://localhost:8080`. The table is created automatically by Hibernate.

## Future Improvements
- Input validation (`@NotBlank`, `@Min`)
- Global exception handling with proper 404 responses
- DTOs to separate the API from the entity
- Pagination and sorting
- Unit tests for the service layer
