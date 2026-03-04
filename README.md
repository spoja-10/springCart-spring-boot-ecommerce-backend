# SpringCart - Spring Boot E-Commerce Backend

Production-ready e-commerce backend built with Spring Boot, JWT auth, role-based security, product/order management, payment simulation, caching, and analytics.

## Features

- **User Management**
  - Registration and login
  - BCrypt password hashing
  - JWT-based stateless authentication
  - Role-based access control (`ROLE_ADMIN`, `ROLE_CUSTOMER`)

- **Product Management**
  - CRUD for categories and products
  - Inventory quantity tracking
  - Product pagination + filtering (by category or keyword)

- **Order Management**
  - Create orders with multiple products
  - Automatic totals calculation
  - Inventory deduction in a transaction
  - Order status tracking

- **Payment Simulation**
  - Mock payment endpoint
  - Generates transaction reference
  - Updates order status to `PAID`

- **Database & Architecture**
  - Spring Data JPA entities/relations:
    - User → Orders
    - Category → Products
    - Order → OrderItems
    - Order ↔ Payment
  - PostgreSQL by default (MySQL dependency included)

- **Extras**
  - Redis cache for product listings
  - Admin analytics endpoint (`/api/admin/analytics`)
  - OpenAPI/Swagger UI

---

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL / MySQL
- Redis
- Maven

---

## Setup

### 1) Prerequisites

- Java 17+
- Maven 3.9+
- PostgreSQL (or MySQL)
- Redis (optional but recommended for caching)

### 2) Configure database

Default config in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/springcart
    username: springcart
    password: springcart
```

Create DB/user as needed.

### 3) Run application

```bash
mvn spring-boot:run
```

App starts at: `http://localhost:8080`

Swagger UI: `http://localhost:8080/swagger-ui.html`

---

## Authentication Flow

1. Register `POST /api/auth/register`
2. Login `POST /api/auth/login`
3. Use token in header:

```http
Authorization: Bearer <JWT>
```

---

## API Overview

### Auth
- `POST /api/auth/register`
- `POST /api/auth/login`

### Categories (Admin)
- `POST /api/categories`
- `PUT /api/categories/{id}`
- `DELETE /api/categories/{id}`

### Products
- `POST /api/products` (Admin)
- `PUT /api/products/{id}` (Admin)
- `DELETE /api/products/{id}` (Admin)
- `GET /api/products?page=0&size=10&categoryId=1&keyword=phone`

### Orders
- `POST /api/orders`
- `GET /api/orders`
- `PATCH /api/orders/{id}/status?status=SHIPPED` (Admin)

### Payments
- `POST /api/payments`

### Admin
- `GET /api/admin/analytics`

---

## Sample Payloads

### Register

```json
{
  "fullName": "Admin User",
  "email": "admin@shop.com",
  "password": "StrongPass123",
  "role": "ROLE_ADMIN"
}
```

### Create Product

```json
{
  "name": "Laptop X",
  "description": "16GB RAM, 512GB SSD",
  "price": 999.99,
  "inventoryQuantity": 20,
  "categoryId": 1
}
```

### Create Order

```json
{
  "items": [
    {"productId": 1, "quantity": 2},
    {"productId": 2, "quantity": 1}
  ]
}
```

### Pay Order

```json
{
  "orderId": 1,
  "paymentMethod": "CARD"
}
```

---

## Notes

- For production, move JWT secret and DB credentials to environment variables or a secrets manager.
- Add CI checks and integration tests before go-live.
- If Redis is unavailable, disable cache config or provide a fallback `CacheManager` profile.
