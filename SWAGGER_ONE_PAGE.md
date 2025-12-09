# 🚀 SWAGGER/OPENAPI - ONE PAGE REFERENCE

## 🎯 START HERE

```
1. Run: mvn spring-boot:run
2. Open: http://localhost:8080/swagger-ui.html
3. Click endpoint → Try it out → Execute
4. Done!
```

---

## 📍 ALL URLS

| What | URL |
|------|-----|
| **SWAGGER UI** | http://localhost:8080/swagger-ui.html |
| **API Spec** | http://localhost:8080/api-docs |
| **Products** | http://localhost:8080/api/products |

---

## 🔗 7 API ENDPOINTS

```
GET    /api/products              → Get all
GET    /api/products/{id}         → Get by ID
POST   /api/products              → Create
PUT    /api/products/{id}         → Update  
DELETE /api/products/{id}         → Delete
GET    /api/products/search/byname      → Search name
GET    /api/products/search/byprice     → Filter price
```

---

## 🧪 QUICK TEST COMMANDS

### Create Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"Gaming laptop","price":999.99,"quantity":5}'
```

### Get All Products
```bash
curl http://localhost:8080/api/products
```

### Get by ID
```bash
curl http://localhost:8080/api/products/1
```

### Update Product
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated","description":"Updated desc","price":1299.99,"quantity":3}'
```

### Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

### Search by Name
```bash
curl "http://localhost:8080/api/products/search/byname?name=Laptop"
```

### Filter by Price
```bash
curl "http://localhost:8080/api/products/search/byprice?minPrice=500&maxPrice=1500"
```

---

## 📊 PRODUCT SCHEMA

```json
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

| Field | Type | Required | Notes |
|-------|------|----------|-------|
| id | Long | No | Auto-generated |
| name | String | Yes | Product name |
| description | String | Yes | Product details |
| price | Double | Yes | Cost in decimal |
| quantity | Integer | Yes | Stock count |
| createdAt | Long | No | Timestamp |
| updatedAt | Long | No | Timestamp |

---

## 📚 DOCUMENTATION FILES

- `SWAGGER_SUMMARY.md` ← Quick overview
- `SWAGGER_INDEX.md` ← Navigation guide
- `SWAGGER_QUICK_REFERENCE.md` ← Commands & examples
- `SWAGGER_DOCUMENTATION.md` ← Complete guide
- `SWAGGER_URLS.md` ← Architecture & URLs
- `SWAGGER_IMPLEMENTATION.md` ← What was created

---

## 🔧 CONFIGURATION

### pom.xml
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.1.0</version>
</dependency>
```

### application.yml
```yaml
springdoc:
  api-docs:
    path: /api-docs
    enabled: true
  swagger-ui:
    path: /swagger-ui.html
    enabled: true
```

---

## ✅ HTTP STATUS CODES

| Code | Meaning | Method |
|------|---------|--------|
| 200 | Success | GET, PUT, DELETE |
| 201 | Created | POST |
| 400 | Bad Request | Invalid data |
| 404 | Not Found | Wrong ID |
| 500 | Server Error | Internal error |

---

## 💻 IMPORT TO POSTMAN

1. Open Postman
2. Click "Import"
3. Click "Link" tab
4. Paste: `http://localhost:8080/api-docs`
5. Click "Import"
6. Start making requests

---

## 🎯 IN SWAGGER UI

1. Go to: http://localhost:8080/swagger-ui.html
2. Click endpoint name to expand
3. View documentation:
   - Summary
   - Description
   - Parameters
   - Request schema
   - Response schema
4. Click "Try it out"
5. Fill in parameters/body
6. Click "Execute"
7. View response below

---

## 📋 FILE LOCATIONS

```
src/main/java/org/example/
├── config/SwaggerConfig.java        ← Swagger setup
├── controller/ProductController.java ← Endpoints
├── service/ProductService.java       ← Logic
├── repository/ProductRepository.java ← Database
└── entity/Product.java              ← Data model

src/main/resources/
└── application.yml                  ← Configuration
```

---

## 🚀 QUICK START SEQUENCE

```bash
# 1. Navigate to project
cd C:\Work\Code\ClaudeTest

# 2. Start application
mvn spring-boot:run

# 3. Open browser (after "Started Application" message)
# http://localhost:8080/swagger-ui.html

# 4. Test endpoint:
# - Click GET /api/products
# - Click "Try it out"
# - Click "Execute"
# - See response below
```

---

## 📝 EXAMPLE REQUEST/RESPONSE

### Request (POST /api/products)
```json
{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 1299.99,
  "quantity": 3
}
```

### Response (201 Created)
```json
{
  "id": 1,
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 1299.99,
  "quantity": 3,
  "createdAt": 1702000000000,
  "updatedAt": 1702000000000
}
```

---

## 🔍 SEARCH & FILTER

### Search by Name
```
GET /api/products/search/byname?name=Laptop
```
Returns: All products with "Laptop" in name

### Filter by Price
```
GET /api/products/search/byprice?minPrice=500&maxPrice=1500
```
Returns: Products with price between 500 and 1500

---

## ✨ KEY FEATURES

✅ **7 endpoints** for full CRUD operations  
✅ **Interactive Swagger UI** for testing  
✅ **OpenAPI specification** for tools  
✅ **Search & filter** functionality  
✅ **Automatic timestamps** (created/updated)  
✅ **H2 database** for development  
✅ **CORS enabled** for frontend integration  
✅ **Comprehensive documentation**  

---

## 🎓 COMMON TASKS

### Create a Product
```bash
# Swagger UI
1. Click POST /api/products
2. Click Try it out
3. Enter JSON body
4. Click Execute

# cURL
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Product","description":"Desc","price":99.99,"quantity":10}'
```

### Get All Products
```bash
# Swagger UI
1. Click GET /api/products
2. Click Try it out
3. Click Execute

# cURL
curl http://localhost:8080/api/products
```

### Update a Product
```bash
# Swagger UI
1. Click PUT /api/products/{id}
2. Enter ID in path
3. Click Try it out
4. Enter JSON body
5. Click Execute

# cURL
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated","description":"Updated","price":199.99,"quantity":20}'
```

### Delete a Product
```bash
# Swagger UI
1. Click DELETE /api/products/{id}
2. Enter ID
3. Click Try it out
4. Click Execute

# cURL
curl -X DELETE http://localhost:8080/api/products/1
```

---

## 🔐 SECURITY NOTE

- H2 console enabled at `/h2-console` (development only)
- CORS enabled for all origins (customize in production)
- No authentication required (add if needed)

---

## 📞 NEED HELP?

| Issue | Solution | File |
|-------|----------|------|
| Can't find endpoint | Check Swagger UI | SWAGGER_DOCUMENTATION.md |
| Need command examples | See cURL section | SWAGGER_QUICK_REFERENCE.md |
| Want to understand Swagger | Read intro | SWAGGER_DOCUMENTATION.md |
| Need architecture overview | See diagrams | SWAGGER_URLS.md |
| Want file locations | Check structure | SWAGGER_IMPLEMENTATION.md |
| Need navigation | Check index | SWAGGER_INDEX.md |

---

## 🎉 YOU'RE ALL SET!

```
http://localhost:8080/swagger-ui.html
```

👆 Start here after running: `mvn spring-boot:run`

---

## ⚡ QUICK CHECKLIST

- [ ] Run: `mvn spring-boot:run`
- [ ] Wait for "Started Application" message
- [ ] Open: http://localhost:8080/swagger-ui.html
- [ ] Click any endpoint
- [ ] Click "Try it out"
- [ ] Click "Execute"
- [ ] View response
- [ ] You're done! 🎉

---

*One-page reference for Swagger/OpenAPI Integration*  
*Product CRUD API - Spring Boot*  
*December 8, 2025*

