# Swagger/OpenAPI Architecture & URLs

## 🌐 Complete URL Reference

### Primary URLs (Most Important)

```
┌─────────────────────────────────────────────────────────────────┐
│  SWAGGER UI (Interactive API Documentation)                     │
│  URL: http://localhost:8080/swagger-ui.html                    │
│  ✓ Test all endpoints                                           │
│  ✓ View request/response schemas                                │
│  ✓ Try-it-out functionality                                     │
│  ✓ Parameter validation                                         │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│  OPENAPI SPECIFICATION (JSON Format)                            │
│  URL: http://localhost:8080/api-docs                           │
│  ✓ Machine-readable API specification                           │
│  ✓ Import into Postman, Insomnia, etc.                         │
│  ✓ Generate client libraries                                    │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│  OPENAPI SPECIFICATION (YAML Format)                            │
│  URL: http://localhost:8080/api-docs.yaml                      │
│  ✓ Alternative format for the API spec                          │
│  ✓ Easier to read for humans                                    │
│  ✓ Some tools prefer YAML format                                │
└─────────────────────────────────────────────────────────────────┘
```

### Additional URLs

| URL | Purpose | Type |
|-----|---------|------|
| http://localhost:8080/api/products | Get all products | API Endpoint |
| http://localhost:8080/h2-console | Database console | Database Tool |

---

## 📊 System Architecture

```
┌─────────────────────────────────────────────────────────────────────┐
│                        CLIENT APPLICATIONS                           │
├─────────────────────────────────────────────────────────────────────┤
│                                                                       │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐               │
│  │  Web Browser │  │   Postman    │  │  Insomnia    │  ...          │
│  │  (Swagger UI)│  │  (REST Client)│  │(REST Client) │               │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘               │
│         │                  │                  │                       │
│         └──────────────────┼──────────────────┘                       │
│                            │                                         │
│                            ▼                                         │
├─────────────────────────────────────────────────────────────────────┤
│                   SPRING BOOT APPLICATION (Port 8080)                │
├─────────────────────────────────────────────────────────────────────┤
│                                                                       │
│  ┌────────────────────────────────────────────────────────────┐    │
│  │ SWAGGER / OPENAPI LAYER                                    │    │
│  │ ───────────────────────────────────────────────────────    │    │
│  │ ✓ /swagger-ui.html        - Interactive UI                │    │
│  │ ✓ /api-docs               - OpenAPI JSON Spec             │    │
│  │ ✓ /api-docs.yaml          - OpenAPI YAML Spec             │    │
│  │ ✓ SwaggerConfig.java      - Configuration Bean            │    │
│  └────────────────────────────────────────────────────────────┘    │
│                            │                                        │
│                            ▼                                        │
│  ┌────────────────────────────────────────────────────────────┐    │
│  │ REST API LAYER                                             │    │
│  │ ───────────────────────────────────────────────────────    │    │
│  │ ProductController.java                                     │    │
│  │   @RestController                                          │    │
│  │   @RequestMapping("/api/products")                         │    │
│  │   @Tag(name = "Products")                                  │    │
│  │                                                            │    │
│  │ Endpoints:                                                 │    │
│  │   GET    /api/products              - List all             │    │
│  │   GET    /api/products/{id}         - Get by ID            │    │
│  │   POST   /api/products              - Create               │    │
│  │   PUT    /api/products/{id}         - Update               │    │
│  │   DELETE /api/products/{id}         - Delete               │    │
│  │   GET    /api/products/search/...   - Search/Filter        │    │
│  └────────────────────────────────────────────────────────────┘    │
│                            │                                        │
│                            ▼                                        │
│  ┌────────────────────────────────────────────────────────────┐    │
│  │ SERVICE LAYER                                              │    │
│  │ ───────────────────────────────────────────────────────    │    │
│  │ ProductService.java                                        │    │
│  │   - Business Logic                                         │    │
│  │   - Data Validation                                        │    │
│  │   - Search/Filter Logic                                    │    │
│  └────────────────────────────────────────────────────────────┘    │
│                            │                                        │
│                            ▼                                        │
│  ┌────────────────────────────────────────────────────────────┐    │
│  │ REPOSITORY LAYER                                           │    │
│  │ ───────────────────────────────────────────────────────    │    │
│  │ ProductRepository.java (extends JpaRepository)             │    │
│  │   - Database Access                                        │    │
│  │   - Query Methods                                          │    │
│  └────────────────────────────────────────────────────────────┘    │
│                            │                                        │
│                            ▼                                        │
│  ┌────────────────────────────────────────────────────────────┐    │
│  │ ENTITY LAYER                                               │    │
│  │ ───────────────────────────────────────────────────────    │    │
│  │ Product.java (@Entity)                                     │    │
│  │   - JPA Entity Mapping                                     │    │
│  │   - Swagger Schema Definitions                             │    │
│  │   - Timestamp Management                                   │    │
│  └────────────────────────────────────────────────────────────┘    │
│                            │                                        │
│                            ▼                                        │
├─────────────────────────────────────────────────────────────────────┤
│                        DATABASE LAYER (H2)                           │
├─────────────────────────────────────────────────────────────────────┤
│                                                                       │
│  ┌──────────────────────────────────────────────────────────┐      │
│  │ H2 In-Memory Database                                    │      │
│  │ ────────────────────────────────────────────────────     │      │
│  │ Table: products                                          │      │
│  │   - id (BIGINT)                                          │      │
│  │   - name (VARCHAR)                                       │      │
│  │   - description (VARCHAR)                                │      │
│  │   - price (DOUBLE)                                       │      │
│  │   - quantity (INTEGER)                                   │      │
│  │   - created_at (BIGINT)                                  │      │
│  │   - updated_at (BIGINT)                                  │      │
│  │                                                          │      │
│  │ Access: http://localhost:8080/h2-console               │      │
│  └──────────────────────────────────────────────────────────┘      │
│                                                                       │
└─────────────────────────────────────────────────────────────────────┘
```

---

## 🔄 Request/Response Flow with Swagger

```
┌─────────────────────────────────────────────────────────────────┐
│                     USER ACTION IN SWAGGER UI                    │
│              (http://localhost:8080/swagger-ui.html)             │
│                                                                   │
│  1. User clicks on GET /api/products endpoint                   │
│  2. Endpoint expands showing details:                           │
│     - Description (from @Operation)                            │
│     - Parameters (from @Parameter)                             │
│     - Responses (from @ApiResponse)                            │
│     - Request schema (from @RequestBody)                       │
│     - Response schema (from return type)                       │
│  3. User clicks "Try it out"                                   │
│  4. User enters parameters (if any)                            │
│  5. User clicks "Execute"                                      │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌──────────────────────────────────────────────────────────────────┐
│                    HTTP REQUEST SENT                              │
│                  GET /api/products HTTP/1.1                      │
│              Host: localhost:8080                                │
│                                                                  │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌──────────────────────────────────────────────────────────────────┐
│                  SPRING BOOT PROCESSES REQUEST                    │
│  ProductController → ProductService → ProductRepository → DB    │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌──────────────────────────────────────────────────────────────────┐
│                    HTTP RESPONSE RETURNED                         │
│                HTTP/1.1 200 OK                                   │
│            Content-Type: application/json                        │
│                                                                  │
│          [                                                       │
│            {                                                     │
│              "id": 1,                                            │
│              "name": "Laptop",                                   │
│              "description": "...",                              │
│              "price": 999.99,                                    │
│              "quantity": 5,                                      │
│              "createdAt": 1702000000000,                         │
│              "updatedAt": 1702000000000                          │
│            }                                                     │
│          ]                                                       │
│                                                                  │
└──────────────────────────┬──────────────────────────────────────┘
                           │
                           ▼
┌──────────────────────────────────────────────────────────────────┐
│                  RESPONSE DISPLAYED IN SWAGGER UI                 │
│                                                                  │
│  ✓ Response Code: 200                                           │
│  ✓ Response Headers                                             │
│  ✓ Response Body (formatted JSON)                               │
│  ✓ Response matches schema definition                           │
│                                                                  │
└──────────────────────────────────────────────────────────────────┘
```

---

## 📁 File Structure with Swagger

```
ClaudeTest/
│
├── pom.xml
│   └── Added: springdoc-openapi-starter-webmvc-ui dependency
│
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── Application.java
│   │   │   │
│   │   │   ├── config/
│   │   │   │   └── SwaggerConfig.java
│   │   │   │       └── Defines OpenAPI bean with:
│   │   │   │           - Title, version, description
│   │   │   │           - Contact info
│   │   │   │           - License
│   │   │   │           - Servers
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java
│   │   │   │       └── Annotations:
│   │   │   │           - @Tag (API grouping)
│   │   │   │           - @Operation (endpoint docs)
│   │   │   │           - @ApiResponse (response docs)
│   │   │   │           - @Parameter (param docs)
│   │   │   │
│   │   │   ├── service/
│   │   │   │   └── ProductService.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java
│   │   │   │
│   │   │   └── entity/
│   │   │       └── Product.java
│   │   │           └── Annotations:
│   │   │               - @Schema (entity docs)
│   │   │               - @Schema on fields (field docs)
│   │   │
│   │   └── resources/
│   │       └── application.yml
│   │           └── Configuration:
│   │               - springdoc.api-docs.path: /api-docs
│   │               - springdoc.swagger-ui.path: /swagger-ui.html
│   │
│   └── test/
│       └── ProductControllerTest.java
│
├── README.md
│   └── Updated with Swagger section
│
├── SWAGGER_DOCUMENTATION.md
│   └── Comprehensive guide (80+ kb)
│
├── SWAGGER_QUICK_REFERENCE.md
│   └── Quick reference card
│
├── SWAGGER_IMPLEMENTATION.md
│   └── Implementation summary
│
└── SWAGGER_URLS.md
    └── This file - URL reference and architecture
```

---

## 🎯 Access Patterns

### Pattern 1: Browser (Easiest)
```
1. Open browser
2. Go to: http://localhost:8080/swagger-ui.html
3. Click endpoint
4. Click "Try it out"
5. Enter data
6. Click "Execute"
7. View response
```

### Pattern 2: API Specification (For Tools)
```
Import the spec:
  http://localhost:8080/api-docs

Into:
  - Postman
  - Insomnia
  - OpenAPI Generator
  - Swagger Editor
  - Any OpenAPI-compatible tool
```

### Pattern 3: Direct API Calls (For Developers)
```
Use the documented endpoints:
  GET    http://localhost:8080/api/products
  POST   http://localhost:8080/api/products
  PUT    http://localhost:8080/api/products/{id}
  DELETE http://localhost:8080/api/products/{id}
```

---

## 🚀 Quick Start Checklist

- [ ] Clone/navigate to project
- [ ] Run: `mvn spring-boot:run`
- [ ] Wait for startup message
- [ ] Open browser: **http://localhost:8080/swagger-ui.html**
- [ ] Click on "GET /api/products"
- [ ] Click "Try it out"
- [ ] Click "Execute"
- [ ] See the response!

---

## 📚 Important Files to Know

| File | Purpose | Key Content |
|------|---------|-------------|
| `SwaggerConfig.java` | OpenAPI configuration | OpenAPI bean definition |
| `ProductController.java` | REST endpoints + docs | @Operation, @ApiResponse, etc. |
| `Product.java` | Entity + schema | @Schema annotations |
| `application.yml` | Spring config | Swagger UI/API docs paths |
| `README.md` | Main documentation | Overview + Swagger section |
| `SWAGGER_DOCUMENTATION.md` | Detailed guide | Complete usage guide |
| `SWAGGER_QUICK_REFERENCE.md` | Quick reference | Cheat sheet |

---

## ✅ Verification

After starting the application:

```bash
# Test Swagger UI is accessible
curl http://localhost:8080/swagger-ui.html

# Test OpenAPI JSON spec
curl http://localhost:8080/api-docs

# Test API endpoint
curl http://localhost:8080/api/products
```

All should return HTTP 200.

---

## 💡 Pro Tips

1. **Bookmark Swagger UI**: http://localhost:8080/swagger-ui.html
2. **Share OpenAPI Spec**: http://localhost:8080/api-docs
3. **Generate Clients**: Use OpenAPI Generator with the spec
4. **Monitor API**: Check H2 console for actual data
5. **Test Edge Cases**: Use Swagger UI to test all scenarios

---

## 🔗 Quick Links

| Link | Description |
|------|-------------|
| [Swagger UI](http://localhost:8080/swagger-ui.html) | Interactive API Testing |
| [OpenAPI JSON](http://localhost:8080/api-docs) | Machine-Readable Spec |
| [OpenAPI YAML](http://localhost:8080/api-docs.yaml) | Machine-Readable Spec (YAML) |
| [Products API](http://localhost:8080/api/products) | Products Endpoint |
| [H2 Console](http://localhost:8080/h2-console) | Database Management |

---

**🎉 Your API is fully documented and ready to use!**

Start at: **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

