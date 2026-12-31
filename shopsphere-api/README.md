# ShopSphere – Spring Boot REST API

A RESTful Inventory and Order Management API built using Java 21, Spring Boot, Spring Data JPA and H2 Database.

This project is part of my SkillMe Spring Boot Internship, where I progressively developed an inventory management application with REST APIs, request validation, automated testing and API documentation.

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Bean Validation
- JUnit 5
- Mockito
- Springdoc OpenAPI (Swagger UI)
- Maven
- Postman

## Features

### Product Management

- Add new products with input validation.
- Retrieve all products.
- Retrieve a product by ID.
- Check available stock for a product.
- Find low-stock products using a configurable threshold.

### Order Management

- Place orders containing multiple products.
- Validate product IDs and order quantities.
- Check product availability before placing orders.
- Automatically reduce stock after successful orders.
- Reject orders when stock is insufficient.
- Retrieve order details by ID.

### Validation and Error Handling

- Validate product names, prices and stock quantities.
- Validate order items and product IDs.
- Reject empty orders and invalid quantities.
- Centralized exception handling using `@RestControllerAdvice`.
- Return clean JSON error responses.
- HTTP 400 Bad Request for invalid requests and insufficient stock.
- HTTP 404 Not Found for missing products and orders.

### Automated Testing

- JUnit 5 for writing unit tests.
- Mockito for mocking repository dependencies.
- Five automated tests for OrderService.
- Tests cover successful order placement, insufficient stock, missing products and stock reduction.

### API Documentation

- Interactive API documentation using Swagger UI.
- View and test REST endpoints directly from the browser.
- OpenAPI documentation generated using Springdoc.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Add a product |
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get product by ID |
| GET | `/products/{id}/stock` | Get available product stock |
| GET | `/products/low-stock?threshold=5` | Get low-stock products |
| POST | `/orders` | Place an order |
| GET | `/orders/{id}` | Get order by ID |

## Sample API Requests

### 1. Add Product

**POST** `/products`

```json
{
  "name": "Laptop",
  "price": 50000,
  "stockQuantity": 10
}
```

### 2. Place Order

**POST** `/orders`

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

### 3. Get Product Stock

**GET** `/products/1/stock`

Returns the available stock quantity of the requested product.

### 4. Get Low-Stock Products

**GET** `/products/low-stock?threshold=5`

Returns products whose stock quantity is less than or equal to the specified threshold.

### 5. Invalid Product Request

**POST** `/products`

```json
{
  "name": "",
  "price": -100,
  "stockQuantity": -5
}
```

Returns `400 Bad Request` with validation error messages.

## Swagger API Documentation

Swagger UI provides an interactive interface for exploring and testing all available API endpoints.

After starting the application, open:

`http://localhost:8080/swagger-ui.html`

OpenAPI JSON documentation:

`http://localhost:8080/v3/api-docs`

## Database Configuration

This project uses an H2 in-memory database.

**H2 Console:**

`http://localhost:8080/h2-console`

**Database Configuration:**

- JDBC URL: `jdbc:h2:mem:shopspheredb`
- Username: `sa`
- Password: Leave blank.

**Note:** Since this is an in-memory database, data is temporary and gets reset when the application shuts down.

## Run Locally

### Prerequisites

- Java 21 or higher
- Git
- Maven (or use the included Maven Wrapper)

### Installation

1. Clone the repository:

```bash
git clone https://github.com/aayushsapkota2010-commits/ShopSphere-Inventory-System.git
```

2. Navigate to the Spring Boot project directory:

```bash
cd ShopSphere-Inventory-System/shopsphere-api
```

3. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

4. The application starts at:

`http://localhost:8080`

## Run Automated Tests

To execute the JUnit and Mockito test cases, run:

```powershell
.\mvnw.cmd test
```

To clean and run all tests:

```powershell
.\mvnw.cmd clean test
```

**Current Test Results:**

- Tests run: 5
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

## API Testing

REST API endpoints were tested using Postman.

Tested functionality includes:

- Product creation and retrieval.
- Product stock checking.
- Low-stock filtering.
- Successful order placement.
- Automatic stock reduction.
- Insufficient-stock validation.
- Invalid request validation.
- Missing product and order responses.
- Order retrieval.

## Project Structure

```text
shopsphere-api
├── src
│   ├── main
│   │   ├── java/com/shopsphere/api
│   │   │   ├── controller
│   │   │   ├── dto
│   │   │   ├── entity
│   │   │   ├── exception
│   │   │   ├── repository
│   │   │   ├── service
│   │   │   └── ShopsphereApiApplication.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java/com/shopsphere/api/service
│           └── OrderServiceTest.java
├── pom.xml
└── README.md
```

---

**Developed as part of the SkillMe Spring Boot Internship – Week 3 and Week 4 Tasks.**

Learning, building and improving my backend development skills one step at a time. 🚀