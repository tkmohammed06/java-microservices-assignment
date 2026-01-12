# Java Microservices Assignment – Inventory & Order Services

## Overview

This project demonstrates a **Java Spring Boot microservices architecture** for managing inventory and orders in an e-commerce-like system.

The system consists of **two independent microservices**:

* **Inventory Service** – Manages product inventory in batches with expiry dates.
* **Order Service** – Places orders and updates inventory by communicating with Inventory Service via REST APIs.

The implementation focuses on **clean code, SOLID principles, Factory Design Pattern**, and pragmatic engineering as per the assignment requirements.

---

## Tech Stack

* Java 17
* Spring Boot 3.x
* Spring Web
* Spring Data JPA
* H2 In-Memory Database
* Liquibase (schema + CSV data loading)
* JUnit 5 & Mockito (unit testing)
* Maven

---

## Project Structure

```
java-microservices-assignment
│
├── inventory-service
│   ├── src/main/java/com/koerber/inventory
│   ├── src/main/resources
│   └── src/test/java
│
├── order-service
│   ├── src/main/java/com/koerber/order
│   ├── src/main/resources
│   └── src/test/java
│
└── README.md
```

---

## Inventory Service

### Responsibilities

* Maintain inventory at **batch level**
* Each product can have **multiple batches with different expiry dates**
* Inventory allocation is done using **expiry-based strategy (FIFO by expiry)**
* Designed using **Factory Design Pattern** for future extensibility

### Port

```
8081
```

### Key Endpoints

#### Get Inventory by Product

```
GET /inventory/{productId}
```

**Example**

```
GET http://localhost:8081/inventory/1005
```

**Response**

```json
[
  {
    "batchId": 5,
    "productId": 1005,
    "productName": "Smartwatch",
    "quantity": 39,
    "expiryDate": "2026-03-31"
  },
  {
    "batchId": 7,
    "productId": 1005,
    "productName": "Smartwatch",
    "quantity": 40,
    "expiryDate": "2026-04-24"
  }
]
```

---

#### Update Inventory (called internally by Order Service)

```
POST /inventory/update
```

**Request**

```json
{
  "productId": 1005,
  "quantity": 10
}
```

---

### Data Initialization

* Uses **Liquibase**
* Schema and data are automatically loaded at startup
* Inventory data is loaded from `inventory.csv`

---

## Order Service

### Responsibilities

* Accept and process orders
* Communicate with Inventory Service using REST
* Persist order details

### Port

```
8080
```

### Key Endpoint

#### Place Order

```
POST /order
```

**Request**

```json
{
  "productId": 1005,
  "quantity": 10
}
```

**Response**

```json
{
  "orderId": 1,
  "productId": 1005,
  "quantity": 10,
  "status": "PLACED",
  "orderDate": "2026-01-12"
}
```

---

## Inter-Service Communication

* Order Service calls Inventory Service synchronously using `RestTemplate`
* Inventory is updated before order is persisted
* Services are **loosely coupled** and **independently deployable**

---

## Running the Application

### Prerequisites

* Java 17+
* Maven

---

### Step 1 – Start Inventory Service

```bash
cd inventory-service
mvn spring-boot:run
```

Inventory Service will start on:

```
http://localhost:8081
```

---

### Step 2 – Start Order Service

```bash
cd order-service
mvn spring-boot:run
```

Order Service will start on:

```
http://localhost:8080
```

---

## H2 Console Access

### Inventory Service

```
http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:inventorydb
Username: sa
Password: (empty)
```

### Order Service

```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:orderdb
Username: sa
Password: (empty)
```

---

## Testing

### Unit Tests

* Implemented using **JUnit 5 and Mockito**
* Service layer is tested in isolation
* Repositories and external REST calls are mocked

### Run Tests

```bash
mvn test
```

All tests pass successfully.

---

## Design Decisions & Principles

* **Factory Design Pattern**

    * Used in Inventory Service to allow future inventory allocation strategies without modifying existing code.

* **SOLID Principles**

    * Clear separation of Controller, Service, Repository layers
    * Open for extension, closed for modification

* **Pragmatic Approach**

    * No authentication, security, or production optimizations
    * Focused strictly on assignment requirements

---

## Possible Future Improvements

* Add Swagger/OpenAPI documentation
* Introduce WebClient instead of RestTemplate
* Add integration tests
* Handle partial inventory availability
* Add async communication using messaging (Kafka/RabbitMQ)

---

## Conclusion

This project fulfills all assignment requirements and demonstrates:

* Strong Spring Boot fundamentals
* Clean microservices communication
* Proper use of design patterns
* Testable, maintainable, and extendable code

---

