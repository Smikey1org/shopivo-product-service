
# API Reference

## Overview

Shopivo Product Service exposes HTTP APIs through Spring Boot.

Base URL:

```text
http://localhost:5002
```

## Root Endpoint

### GET /

Returns information about the running Product Service.

**Request**

```http
GET / HTTP/1.1
Host: localhost:5002
```

**cURL**

```bash
curl -i http://localhost:5002/
```

**Response**

```json
{
  "message": "Welcome to Shopivo Product API",
  "service": "shopivo-product-service",
  "language": "Java",
  "database": "PostgresSQL",
  "framework": "Spring Boot"
}
```

## HTTP Configuration

| Property | Value |
|---|---|
| Protocol | HTTP |
| Framework | Spring Boot |
| Port | 5002 |
| Response Format | JSON |

## Product Endpoints

The provided README does not specify the implemented product routes.

Document actual routes from the Spring Boot controllers.

Suggested documentation structure:

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/products | List products, if implemented |
| GET | /api/products/{id} | Retrieve product, if implemented |
| POST | /api/products | Create product, if implemented |
| PUT | /api/products/{id} | Update product, if implemented |
| DELETE | /api/products/{id} | Delete product, if implemented |

These are illustrative endpoint examples, not confirmed API contracts.

## Request and Response Format

Document the actual request DTOs and response DTOs from the application.

Recommended fields to document:

- Request parameters.
- Request body.
- Response structure.
- HTTP status codes.
- Validation rules.
- Error responses.

## RabbitMQ Integration

The Product Service also integrates with RabbitMQ.

The README confirms broker connectivity configuration but does not specify the exchanges, queues, routing keys, or message schemas.

These should be documented once the messaging configuration is available.

## API Testing

Test the root endpoint:

```bash
curl -i http://localhost:5002/
```

For additional endpoints, use the actual controller mappings and request DTOs.
