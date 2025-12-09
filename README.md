# Product CRUD API - Spring Boot

A simple Spring Boot REST API for managing Products with full CRUD operations.

## Features

- **Create** products with name, description, price, and quantity
- **Read** all products or retrieve a specific product by ID
- **Update** product information
- **Delete** products
- **Search** products by name
- **Filter** products by price range
- Automatic timestamp tracking (created_at, updated_at)
- H2 in-memory database for development and testing

## Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17+
- **Build Tool**: Maven
- **Database**: H2 (in-memory)
- **ORM**: Spring Data JPA with Hibernate
- **Libraries**: Lombok

## Project Structure

```
src/
├── main/
│   ├── java/org/example/
│   │   ├── Application.java                 # Main Spring Boot application
│   │   ├── controller/ProductController.java # REST endpoints
│   │   ├── service/ProductService.java      # Business logic
│   │   ├── repository/ProductRepository.java # Database access layer
│   │   └── entity/Product.java              # Product model
│   └── resources/
│       └── application.yml                  # Application configuration
└── test/
    └── java/org/example/
        └── controller/ProductControllerTest.java
```

## API Endpoints

### Get All Products
```http
GET /api/products
```
**Response**: 200 OK
```json
[
  {
    "id": 1,
    "name": "Product 1",
    "description": "Product description",
    "price": 99.99,
    "quantity": 10,
    "createdAt": 1702000000000,
    "updatedAt": 1702000000000
  }
]
```

### Get Product by ID
```http
GET /api/products/{id}
```
**Response**: 200 OK or 404 Not Found

### Create Product
```http
POST /api/products
Content-Type: application/json

{
  "name": "New Product",
  "description": "Product description",
  "price": 99.99,
  "quantity": 10
}
```
**Response**: 201 Created

### Update Product
```http
PUT /api/products/{id}
Content-Type: application/json

{
  "name": "Updated Product",
  "description": "Updated description",
  "price": 129.99,
  "quantity": 15
}
```
**Response**: 200 OK or 404 Not Found

### Delete Product
```http
DELETE /api/products/{id}
```
**Response**: 200 OK or 404 Not Found

### Search Products by Name
```http
GET /api/products/search/byname?name=ProductName
```
**Response**: 200 OK with matching products

### Filter Products by Price Range
```http
GET /api/products/search/byprice?minPrice=50&maxPrice=150
```
**Response**: 200 OK with products in price range

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.8 or higher

### Build
```bash
mvn clean install
```

### Run
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Access H2 Console
Visit `http://localhost:8080/h2-console` to access the H2 database console.

**JDBC URL**: `jdbc:h2:mem:testdb`
**Username**: `sa`
**Password**: (leave blank)

## Testing

Run the test suite:
```bash
mvn test
```

## Swagger/OpenAPI Documentation

Once the application is running, you can access the interactive API documentation using Swagger UI:

### Swagger UI
**URL**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

The Swagger UI provides:
- Interactive API documentation
- Try-out functionality to test API endpoints
- Request/response examples
- Parameter validation
- Authentication support (if configured)

### OpenAPI JSON Specification
**URL**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

The OpenAPI specification file (JSON format) can be used to:
- Generate client SDKs
- Import into API management tools
- Share API contracts with API consumers
- Integrate with third-party tools (Postman, Insomnia, etc.)

### Swagger Endpoints
- **Swagger UI HTML**: `GET /swagger-ui.html`
- **OpenAPI JSON**: `GET /api-docs`
- **OpenAPI YAML**: `GET /api-docs.yaml`

### Using OpenAPI Specification with Third-Party Tools
<img width="1876" height="1025" alt="image" src="https://github.com/user-attachments/assets/4eb3014d-9841-40e6-997c-6f852d7d589c" />

#### Postman
1. Open Postman
2. Click **Import**
3. Select **Link** tab
4. Paste: `http://localhost:8080/api-docs`
5. Click **Import**

#### Insomnia
1. Open Insomnia
2. Click **Create** → **Request Collection**
3. Right-click collection → **Import**
4. Select **From URL**
5. Paste: `http://localhost:8080/api-docs`

#### VS Code REST Client
Create a file `requests.rest` and use the OpenAPI spec to build requests:
```rest
@host = http://localhost:8080/api

### Get all products
GET {{host}}/api/products

### Create a product
POST {{host}}/api/products
Content-Type: application/json

{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 1299.99,
  "quantity": 3
}
```

## Product Model

```java
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String description;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private Long createdAt;
    
    @Column(name = "updated_at")
    private Long updatedAt;
}
```

## Example Usage with cURL

### Create a product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"High-performance laptop","price":999.99,"quantity":5}'
```

### Get all products
```bash
curl http://localhost:8080/api/products
```

### Get product by ID
```bash
curl http://localhost:8080/api/products/1
```

### Update a product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Gaming Laptop","description":"High-performance gaming laptop","price":1299.99,"quantity":3}'
```

### Delete a product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

### Search by name
```bash
curl "http://localhost:8080/api/products/search/byname?name=Laptop"
```

### Filter by price range
```bash
curl "http://localhost:8080/api/products/search/byprice?minPrice=500&maxPrice=1500"
```

## Configuration

Edit `src/main/resources/application.yml` to customize:
- Server port
- Database connection
- Hibernate/JPA settings
- Logging levels

## License

This project is provided as-is for educational purposes.

