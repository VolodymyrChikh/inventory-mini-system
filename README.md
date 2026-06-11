# Inventory Mini System

A simple full-stack application for managing products in inventory.

## Technologies Used

### Backend

* Java 21
* Spring Boot 3
* Spring Data JPA
* Spring Security
* MapStruct
* PostgreSQL
* Gradle

### Frontend

* React
* Vite
* CSS Modules

### Infrastructure

* Docker
* Docker Compose

---

## Project Structure

```text
inventory-mini-system/
├── frontend/
├── backend/
├── docker-compose.yml
└── README.md
```

---

## How to Run the Project

### Option 1: Docker

Run the entire application using Docker Compose:

```bash
docker compose up --build
```

Available services:

```text
Frontend: http://localhost:3000
Backend:  http://localhost:4000
Database: localhost:5432
```

---

### Option 2: Run Locally

#### Backend

```bash
cd backend
./gradlew bootRun
```

Backend will be available at:

```text
http://localhost:4000
```

#### Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend will be available at:

```text
http://localhost:3000
```

---

## API Endpoints

Base URL:

```text
http://localhost:4000/api/v1/products
```

### Get all products

```http
GET /api/v1/products
```

### Get product by id

```http
GET /api/v1/products/{id}
```

### Create product

```http
POST /api/v1/products
```

Example request:

```json
{
  "name": "Wireless Mouse",
  "description": "Ergonomic wireless mouse",
  "quantity": 3,
  "price": 25
}
```

### Update product

```http
PATCH /api/v1/products/{id}
```

### Delete product

```http
DELETE /api/v1/products/{id}
```

---

## Product Status Logic

Product status is calculated automatically based on quantity:

```text
quantity = 0          -> OUT_OF_STOCK
quantity 1 to 5       -> LOW_STOCK
quantity more than 5  -> IN_STOCK
```

---

## Database Description

Database: PostgreSQL

Table:

```text
products
```

Fields:

```text
id
name
description
quantity
price
status
created_at
updated_at
```

The application stores products permanently in PostgreSQL.

---

## Docker Description

The project contains:

### Services

* frontend
* backend
* postgres

### Docker Compose

The application can be started using:

```bash
docker compose up --build
```

Docker Compose creates:

* PostgreSQL container
* Spring Boot backend container
* React frontend container

---

## Completed Features

### Backend

* Product CRUD API
* Product validation
* Product status calculation
* Pagination support
* Exception handling
* PostgreSQL integration
* MapStruct mapping
* Spring Security configuration
* CORS configuration

### Frontend

* Product list
* Product creation form
* Product editing
* Product deletion
* Product status display
* Loading state

### Infrastructure

* Docker Compose
* Backend Docker container
* Frontend Docker container
* PostgreSQL Docker container

---

## AI Usage Report

### AI tool used

* ChatGPT

### What I used AI for

* Designing DTOs and mappers
* Creating React UI structure
* Generating Docker configuration
* Writing documentation
* Debugging application issues

### Example prompts

1. Create ProductService methods for CRUD operations using Spring Boot and MapStruct.

2. Create a simple React page with product list, product form, loading state and error handling.

3. Generate Docker Compose configuration for React, Spring Boot and PostgreSQL.

### What I changed manually

* Fixed issues with a security
* Fixed issues with creation of objects in DB
* Cleaning up and refactoring/improving the code 

### What was difficult

* Creating cofifuration files for Docker and adjusting Docker networking between services
* Debugging code