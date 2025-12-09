# Swagger/OpenAPI Quick Reference

## 🚀 Quick Start

### Start the Application
```bash
mvn spring-boot:run
```

### Access Swagger UI
📍 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

## 📋 Available URLs

| Purpose | URL |
|---------|-----|
| Interactive API Explorer | [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) |
| OpenAPI JSON Spec | [http://localhost:8080/api-docs](http://localhost:8080/api-docs) |
| OpenAPI YAML Spec | [http://localhost:8080/api-docs.yaml](http://localhost:8080/api-docs.yaml) |
| Database Console | [http://localhost:8080/h2-console](http://localhost:8080/h2-console) |

## 🔗 API Endpoints

### Products API

```
GET    /api/products                      # Get all products
GET    /api/products/{id}                 # Get product by ID
POST   /api/products                      # Create new product
PUT    /api/products/{id}                 # Update product
DELETE /api/products/{id}                 # Delete product
GET    /api/products/search/byname        # Search by name
GET    /api/products/search/byprice       # Filter by price range
```

## 📝 Request/Response Examples

### Create Product
```json
POST /api/products
Content-Type: application/json

{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 5
}

Response: 201 Created
{
  "id": 1,
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 5,
  "createdAt": 1702000000000,
  "updatedAt": 1702000000000
}
```

### Get All Products
```
GET /api/products

Response: 200 OK
[
  {
    "id": 1,
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "quantity": 5,
    "createdAt": 1702000000000,
    "updatedAt": 1702000000000
  }
]
```

### Update Product
```json
PUT /api/products/1
Content-Type: application/json

{
  "name": "Gaming Laptop",
  "description": "Updated laptop",
  "price": 1299.99,
  "quantity": 3
}

Response: 200 OK
```

### Delete Product
```
DELETE /api/products/1

Response: 200 OK
"Product with ID 1 has been deleted successfully"
```

## 🧪 Test in Browser

1. Go to [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
2. Click on any endpoint to expand it
3. Click **"Try it out"** button
4. Enter parameters (if needed)
5. Click **"Execute"** button
6. View the response

## 💻 Test with cURL

### Create
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"High-performance laptop","price":999.99,"quantity":5}'
```

### Read
```bash
curl http://localhost:8080/api/products
curl http://localhost:8080/api/products/1
```

### Update
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Gaming Laptop","description":"Gaming laptop","price":1299.99,"quantity":3}'
```

### Delete
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

### Search
```bash
curl "http://localhost:8080/api/products/search/byname?name=Laptop"
curl "http://localhost:8080/api/products/search/byprice?minPrice=500&maxPrice=1500"
```

## 📦 Import to Postman

1. Open Postman
2. **File** → **Import**
3. Select **Link** tab
4. Paste: `http://localhost:8080/api-docs`
5. Click **Import**

## 📦 Import to Insomnia

1. Open Insomnia
2. **Create** → **Request Collection**
3. Right-click → **Import**
4. Select **From URL**
5. Paste: `http://localhost:8080/api-docs`

## 🛠️ File Locations

```
Project Root/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── config/SwaggerConfig.java       ← Swagger configuration
│   │   │   ├── controller/ProductController.java ← API endpoints
│   │   │   ├── entity/Product.java              ← Data model
│   │   │   ├── service/ProductService.java      ← Business logic
│   │   │   └── repository/ProductRepository.java ← Database access
│   │   └── resources/
│   │       └── application.yml                  ← App configuration
│   └── test/
│       └── ProductControllerTest.java           ← API tests
├── pom.xml
├── README.md
└── SWAGGER_DOCUMENTATION.md
```

## ⚙️ Configuration

Edit `src/main/resources/application.yml`:

```yaml
springdoc:
  api-docs:
    path: /api-docs                    # OpenAPI JSON endpoint
    enabled: true
  swagger-ui:
    path: /swagger-ui.html             # Swagger UI endpoint
    enabled: true
    operations-sorter: method          # Sort by HTTP method
    tags-sorter: alpha                 # Sort tags alphabetically
```

## 📚 Product Entity Schema

| Field | Type | Required | Example |
|-------|------|----------|---------|
| id | Long | No | 1 |
| name | String | Yes | "Laptop" |
| description | String | Yes | "High-performance laptop" |
| price | Double | Yes | 999.99 |
| quantity | Integer | Yes | 5 |
| createdAt | Long | No | 1702000000000 |
| updatedAt | Long | No | 1702000000000 |

## ✅ HTTP Status Codes

| Code | Meaning | Example |
|------|---------|---------|
| 200 | Success | GET, PUT, DELETE successful |
| 201 | Created | POST successful |
| 400 | Bad Request | Invalid input data |
| 404 | Not Found | Product ID doesn't exist |
| 500 | Server Error | Internal error |

## 🔍 Key Features

✅ Full CRUD operations (Create, Read, Update, Delete)
✅ Search products by name
✅ Filter products by price range
✅ Automatic timestamp tracking
✅ H2 in-memory database
✅ Swagger UI for interactive testing
✅ OpenAPI specification
✅ CORS enabled
✅ Comprehensive error handling

## 📖 Learn More

- **OpenAPI Spec**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)
- **OpenAPI YAML**: [http://localhost:8080/api-docs.yaml](http://localhost:8080/api-docs.yaml)
- **Official OpenAPI**: https://spec.openapis.org/
- **SpringDoc Docs**: https://springdoc.org/

---

🎉 **Start testing your API at**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

