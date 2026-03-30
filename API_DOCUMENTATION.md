# 📡 API Documentation - Product Management System

## 🚀 Server Status
- **URL Base:** `http://localhost:8081`
- **Status:** ✅ Running
- **Database:** MySQL (j2ee_kiemtra)
- **Port:** 8081

---

## 📊 Database Summary

### Total Products: **35**
### Total Categories: **7**
### Projects per Page: **5**

---

## 🔌 API Endpoints

### 1️⃣ **Get All Products (Paginated)**
```
GET /api/products
```

**Parameters:**
- `page` (int, default: 0) - Page number (0-indexed)
- `pageSize` (int, default: 5) - Items per page
- `keyword` (string, optional) - Search by product name
- `categoryId` (int, optional) - Filter by category
- `sortBy` (string, default: "id") - Sort field: id, price, name
- `sortDirection` (string, default: "asc") - asc or desc

**Example:**
```bash
GET /api/products?page=0&pageSize=5&sortBy=price&sortDirection=desc
```

**Response:**
```json
{
  "products": [
    {
      "id": 1,
      "name": "Laptop",
      "price": 999.99,
      "image": "/images/laptop.jpg",
      "description": "High-performance laptop with i7 processor",
      "category": {
        "id": 1,
        "name": "Electronics"
      }
    }
  ],
  "currentPage": 0,
  "totalPages": 7,
  "totalItems": 35,
  "pageSize": 5
}
```

---

### 2️⃣ **Get All Categories**
```
GET /api/categories
```

**Example:**
```bash
GET /api/categories
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "Electronics"
  },
  {
    "id": 2,
    "name": "Clothing"
  },
  {
    "id": 3,
    "name": "Books"
  },
  {
    "id": 4,
    "name": "Furniture"
  },
  {
    "id": 5,
    "name": "Điện thoại"
  },
  {
    "id": 6,
    "name": "Laptop"
  },
  {
    "id": 7,
    "name": "Phụ kiện"
  }
]
```

---

### 3️⃣ **Get Products by Category**
```
GET /api/products/category/{categoryId}
```

**Parameters:**
- `categoryId` (int, path) - Category ID
- `page` (int, query, default: 0)
- `pageSize` (int, query, default: 5)

**Example:**
```bash
GET /api/products/category/1?page=0&pageSize=5
```

**Response:**
```json
{
  "products": [...],
  "category": {
    "id": 1,
    "name": "Electronics"
  },
  "currentPage": 0,
  "totalPages": 2,
  "totalItems": 10
}
```

---

### 4️⃣ **Get Single Product by ID**
```
GET /api/products/{id}
```

**Example:**
```bash
GET /api/products/1
```

**Response:**
```json
{
  "id": 1,
  "name": "Laptop",
  "price": 999.99,
  "image": "/images/laptop.jpg",
  "description": "High-performance laptop with i7 processor",
  "category": {
    "id": 1,
    "name": "Electronics"
  }
}
```

---

### 5️⃣ **Search Products by Keyword**
```
GET /api/search
```

**Parameters:**
- `keyword` (string, required) - Search term
- `page` (int, default: 0)
- `pageSize` (int, default: 5)

**Example:**
```bash
GET /api/search?keyword=laptop&page=0&pageSize=5
```

**Response:**
```json
{
  "products": [...],
  "currentPage": 0,
  "totalPages": 1,
  "totalItems": 5,
  "keyword": "laptop"
}
```

---

### 6️⃣ **Health Check**
```
GET /api/health
```

**Example:**
```bash
GET /api/health
```

**Response:**
```json
{
  "status": "UP",
  "message": "Product Management API is running",
  "timestamp": "2026-03-30T09:56:00.123456"
}
```

---

## 🧪 PowerShell Examples

### Get All Products
```powershell
(Invoke-WebRequest -Uri "http://localhost:8081/api/products" -UseBasicParsing).Content | ConvertFrom-Json
```

### Get Products with Sorting
```powershell
(Invoke-WebRequest -Uri "http://localhost:8081/api/products?sortBy=price&sortDirection=asc" -UseBasicParsing).Content | ConvertFrom-Json
```

### Search Products
```powershell
(Invoke-WebRequest -Uri "http://localhost:8081/api/search?keyword=laptop" -UseBasicParsing).Content | ConvertFrom-Json
```

### Get Category Products
```powershell
(Invoke-WebRequest -Uri "http://localhost:8081/api/products/category/1" -UseBasicParsing).Content | ConvertFrom-Json
```

### Get Single Product
```powershell
(Invoke-WebRequest -Uri "http://localhost:8081/api/products/1" -UseBasicParsing).Content | ConvertFrom-Json
```

### Check Server Health
```powershell
(Invoke-WebRequest -Uri "http://localhost:8081/api/health" -UseBasicParsing).Content | ConvertFrom-Json
```

---

## 🧪 CURL Examples

### Get All Products
```bash
curl "http://localhost:8081/api/products" | jq
```

### Get Products Sorted by Price (Descending)
```bash
curl "http://localhost:8081/api/products?sortBy=price&sortDirection=desc" | jq
```

### Search Products
```bash
curl "http://localhost:8081/api/search?keyword=laptop" | jq
```

### Get Products from Electronics Category
```bash
curl "http://localhost:8081/api/products/category/1" | jq
```

### Get Single Product
```bash
curl "http://localhost:8081/api/products/1" | jq
```

---

## 📈 Current Database Status

### Products Statistics:
- **Total Products:** 35
- **By Category:**
  - Electronics: 10 products
  - Clothing: 5 products
  - Books: 5 products
  - Furniture: 5 products
  - Điện thoại: 5 products
  - Laptop: 2 products
  - Phụ kiện: 2 products

### Price Range:
- **Lowest:** $15.99 (USB-C Cable)
- **Highest:** $999.99 (Laptop)

---

## 🔄 Request/Response Flow

```
Client
   │
   ├─→ GET /api/products
   │   └─→ ProductController.getProducts()
   │       └─→ ProductService.searchAndFilterProducts()
   │           └─→ ProductRepository.*()
   │               └─→ MySQL Database
   │                   └─→ Return Products
   │
   └─→ GET /api/categories
       └─→ CategoryService.getAllCategories()
           └─→ MySQL Database
               └─→ Return Categories
```

---

## 🎯 Response Headers

```
Content-Type: application/json
Access-Control-Allow-Origin: *
Cache-Control: no-cache
```

---

## ⚠️ Error Responses

### 404 Not Found
```json
{
  "timestamp": "2026-03-30T09:56:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product with ID 999 not found"
}
```

### 400 Bad Request
```json
{
  "timestamp": "2026-03-30T09:56:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid page number"
}
```

---

## 📝 Notes

- All API responses use JSON format
- CORS is enabled for cross-origin requests
- Pagination is zero-indexed (page 0 = first page)
- Default page size is 5 products
- Sorting supports: id, price, name
- Search is case-insensitive
- All timestamps are in ISO 8601 format

---

## 🔗 Related Resources

- **UI Interface:** `http://localhost:8081/`
- **Database:** MySQL (j2ee_kiemtra)
- **ORM:** Hibernate/JPA
- **Port:** 8081

---

**Generated:** 2026-03-30  
**API Version:** 1.0  
**Status:** Active ✅
