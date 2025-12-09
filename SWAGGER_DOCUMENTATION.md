# Product CRUD API - Swagger/OpenAPI Documentation

## Quick Links

| Resource | URL |
|----------|-----|
| **Swagger UI** | [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) |
| **OpenAPI JSON** | [http://localhost:8080/api-docs](http://localhost:8080/api-docs) |
| **OpenAPI YAML** | [http://localhost:8080/api-docs.yaml](http://localhost:8080/api-docs.yaml) |
| **H2 Database Console** | [http://localhost:8080/h2-console](http://localhost:8080/h2-console) |

## What is Swagger/OpenAPI?

- **Swagger** (OpenAPI) is a specification for describing REST APIs
- **Swagger UI** provides an interactive web interface to explore and test your API
- **OpenAPI** files are machine-readable specifications that can be used by various tools

## Accessing Swagger UI

### Step 1: Start the Application
```bash
mvn spring-boot:run
```

### Step 2: Open Swagger UI
Navigate to: **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### Step 3: Explore the API
The Swagger UI will display:
- All available endpoints
- Required and optional parameters
- Request/response schemas
- Example values
- HTTP status codes

## API Endpoints Documentation

All endpoints are documented in Swagger UI. Here's a quick overview:

### Products Tag

#### 1. Get All Products
- **Method**: GET
- **Path**: `/api/products`
- **Description**: Retrieve a list of all products
- **Response**: Array of Product objects

#### 2. Get Product by ID
- **Method**: GET
- **Path**: `/api/products/{id}`
- **Parameters**: `id` (path parameter, required)
- **Response**: Single Product object or 404 error

#### 3. Create Product
- **Method**: POST
- **Path**: `/api/products`
- **Request Body**: Product object (name, description, price, quantity)
- **Response**: Created Product object with ID and timestamps

#### 4. Update Product
- **Method**: PUT
- **Path**: `/api/products/{id}`
- **Parameters**: `id` (path parameter, required)
- **Request Body**: Updated Product object
- **Response**: Updated Product object or 404 error

#### 5. Delete Product
- **Method**: DELETE
- **Path**: `/api/products/{id}`
- **Parameters**: `id` (path parameter, required)
- **Response**: Success message or 404 error

#### 6. Search by Name
- **Method**: GET
- **Path**: `/api/products/search/byname`
- **Query Parameters**: `name` (required)
- **Response**: Array of matching Product objects

#### 7. Filter by Price Range
- **Method**: GET
- **Path**: `/api/products/search/byprice`
- **Query Parameters**: 
  - `minPrice` (required)
  - `maxPrice` (required)
- **Response**: Array of Product objects within price range

## Testing in Swagger UI

### Method 1: Direct Testing in Swagger UI

1. Navigate to [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
2. Click on an endpoint to expand it
3. Click the **"Try it out"** button
4. Fill in the required parameters
5. Click **"Execute"** to send the request
6. View the response code and body

### Method 2: Using cURL from Command Line

#### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "quantity": 5
  }'
```

#### Get All Products
```bash
curl http://localhost:8080/api/products
```

#### Get Product by ID
```bash
curl http://localhost:8080/api/products/1
```

#### Update a Product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Gaming Laptop",
    "description": "High-performance gaming laptop",
    "price": 1299.99,
    "quantity": 3
  }'
```

#### Delete a Product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

#### Search by Name
```bash
curl "http://localhost:8080/api/products/search/byname?name=Laptop"
```

#### Filter by Price Range
```bash
curl "http://localhost:8080/api/products/search/byprice?minPrice=500&maxPrice=1500"
```

## OpenAPI Specification

### Accessing the Specification

#### JSON Format
```
GET http://localhost:8080/api-docs
```

#### YAML Format
```
GET http://localhost:8080/api-docs.yaml
```

### Sample OpenAPI Response Structure

The OpenAPI specification includes:
```json
{
  "openapi": "3.0.1",
  "info": {
    "title": "Product CRUD API",
    "version": "1.0.0"
  },
  "paths": {
    "/api/products": {
      "get": { ... },
      "post": { ... }
    },
    "/api/products/{id}": {
      "get": { ... },
      "put": { ... },
      "delete": { ... }
    }
  },
  "components": {
    "schemas": {
      "Product": { ... }
    }
  }
}
```

## Using OpenAPI with Third-Party Tools

### Postman

1. Open Postman
2. Click **Import**
3. Select **Link** tab
4. Enter: `http://localhost:8080/api-docs`
5. Click **Import**
6. Select the environment (Development Server or Production Server)
7. Start making requests

### Insomnia

1. Open Insomnia
2. Click **Create** → **Request Collection**
3. Right-click collection → **Import**
4. Select **From URL**
5. Enter: `http://localhost:8080/api-docs`
6. Click **Import**

### VS Code REST Client Extension

Create a `requests.rest` file:

```rest
@host = http://localhost:8080/api

### Get all products
GET {{host}}/products

### Create a product
POST {{host}}/products
Content-Type: application/json

{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 5
}

### Get product by ID
GET {{host}}/products/1

### Update product
PUT {{host}}/products/1
Content-Type: application/json

{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 1299.99,
  "quantity": 3
}

### Delete product
DELETE {{host}}/products/1

### Search by name
GET {{host}}/products/search/byname?name=Laptop

### Filter by price range
GET {{host}}/products/search/byprice?minPrice=500&maxPrice=1500
```

## Product Schema

The OpenAPI documentation describes the Product entity with the following properties:

| Property | Type | Required | Description | Example |
|----------|------|----------|-------------|---------|
| id | Long | No | Unique identifier | 1 |
| name | String | Yes | Product name | "Laptop" |
| description | String | Yes | Product description | "High-performance laptop" |
| price | Double | Yes | Product price | 999.99 |
| quantity | Integer | Yes | Stock quantity | 5 |
| createdAt | Long | No | Creation timestamp | 1702000000000 |
| updatedAt | Long | No | Last update timestamp | 1702000000000 |

## Generating Client Libraries

Using the OpenAPI specification, you can generate client libraries for various languages:

### Using OpenAPI Generator

```bash
# Generate Java client
openapi-generator-cli generate -i http://localhost:8080/api-docs \
  -g java -o ./generated-client

# Generate Python client
openapi-generator-cli generate -i http://localhost:8080/api-docs \
  -g python -o ./generated-client

# Generate TypeScript client
openapi-generator-cli generate -i http://localhost:8080/api-docs \
  -g typescript -o ./generated-client
```

## Troubleshooting

### Issue: Cannot access Swagger UI
- **Cause**: Application is not running
- **Solution**: Run `mvn spring-boot:run` to start the application

### Issue: API returns 404 for endpoints
- **Cause**: Endpoint paths might be incorrect
- **Solution**: Check Swagger UI for the exact endpoint paths

### Issue: OpenAPI specification is empty
- **Cause**: Spring Data JPA or other dependencies are missing
- **Solution**: Verify all dependencies are correctly added to pom.xml

## Configuration

The Swagger/OpenAPI configuration is located in:
- **Config Class**: `src/main/java/org/example/config/SwaggerConfig.java`
- **Application Config**: `src/main/resources/application.yml`

### Custom Configuration

To customize the Swagger documentation, edit `SwaggerConfig.java`:

```java
@Bean
public OpenAPI customOpenAPI() {
    return new OpenAPI()
            .info(new Info()
                    .title("Your API Title")
                    .version("1.0.0")
                    .description("Your API description"));
}
```

## Additional Resources

- [OpenAPI 3.0 Specification](https://spec.openapis.org/oas/v3.0.3)
- [SpringDoc OpenAPI Documentation](https://springdoc.org/)
- [Swagger UI Documentation](https://swagger.io/tools/swagger-ui/)
- [OpenAPI Generator](https://openapi-generator.tech/)

## Summary

| Item | URL/Command |
|------|-------------|
| **Swagger UI** | http://localhost:8080/swagger-ui.html |
| **OpenAPI JSON** | http://localhost:8080/api-docs |
| **OpenAPI YAML** | http://localhost:8080/api-docs.yaml |
| **Start App** | `mvn spring-boot:run` |
| **Test Endpoint** | Use "Try it out" in Swagger UI |
| **Import to Postman** | Import > Link > http://localhost:8080/api-docs |
| **View Schema** | See "Schemas" section in Swagger UI |

