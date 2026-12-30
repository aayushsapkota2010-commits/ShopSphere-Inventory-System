# ShopSphere – Spring Boot REST API

A RESTful Inventory and Order Management API built using Java, Spring Boot, Spring Data JPA and H2 Database.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Postman

## Features

### Product Management
- Add new products.
- Retrieve all products.
- Retrieve a product by ID.
- Find low-stock products using a configurable threshold.

### Order Management
- Place orders containing multiple products.
- Check product availability before placing an order.
- Automatically reduce stock after successful orders.
- Reject orders when stock is insufficient.
- Retrieve order details by ID.

### Error Handling
- 404 Not Found for missing products and orders.
- 400 Bad Request for invalid requests and insufficient stock.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Add a product |
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get product by ID |
| GET | `/products/low-stock?threshold=5` | Get low-stock products |
| POST | `/orders` | Place an order |
| GET | `/orders/{id}` | Get order by ID |

## Sample Requests

### Add Product

`POST /products`

```json
{
  "name": "Laptop",
  "price": 50000,
  "stockQuantity": 10
}
```

### Place Order

`POST /orders`

```json
{
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 2,
      "quantity": 3
    }
  ]
}
```

## Database

This project uses an H2 in-memory database.

H2 Console:

`http://localhost:8080/h2-console`

JDBC URL: `jdbc:h2:mem:shopspheredb`

Username: `sa`

Password: Leave blank.

**Note:** Data is temporary and is reset when the in-memory database shuts down.

## Run Locally

1. Clone the repository.
2. Open the `shopsphere-api` directory.
3. Run:

```bash
.\mvnw.cmd spring-boot:run
```

4. The application starts at:

`http://localhost:8080`

## Testing

All REST endpoints can be tested using Postman.

Tested functionality includes product creation, product retrieval, order placement, stock reduction, insufficient-stock validation, missing-resource responses and low-stock filtering.

---

**Developed as part of the SkillMe Internship – Week 3 Task.**