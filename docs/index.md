
# Shopivo Product Service

## Overview

The Shopivo Product Service is a core microservice responsible for product-related operations within the Shopivo e-commerce platform.

It is developed using Java and Spring Boot, with PostgreSQL for persistent storage and RabbitMQ for asynchronous messaging.

The service operates independently within the Shopivo microservices ecosystem.

## Service Information

| Property | Value |
|---|---|
| Service Name | shopivo-product-service |
| Language | Java |
| Framework | Spring Boot |
| Build Tool | Maven |
| Database | PostgreSQL |
| Message Broker | RabbitMQ |
| HTTP Port | 5002 |
| Database Name | product |
| Database User | product_user |
| Docker Image | product-service |
| Lifecycle | Production |

## Responsibilities

The Product Service manages product-related functionality within Shopivo.

Its responsibilities include:

- Providing product-related HTTP API operations.
- Managing product data through PostgreSQL.
- Integrating with RabbitMQ for asynchronous communication.
- Exposing functionality to other Shopivo microservices.
- Running independently as a containerized application.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| Spring Boot | Backend framework |
| Maven | Build and dependency management |
| PostgreSQL | Persistent storage |
| RabbitMQ | Asynchronous messaging |
| Docker | Containerization |

## Service Endpoint

The service listens on port `5002`.

Local development URL:

`http://localhost:5002`

## Welcome Response

The root endpoint returns basic service information.

```json
{
  "message": "Welcome to Shopivo Product API",
  "service": "shopivo-product-service",
  "language": "Java",
  "database": "PostgresSQL",
  "framework": "Spring Boot"
}
```

## Infrastructure Dependencies

The Product Service depends on two infrastructure components.

### PostgreSQL

PostgreSQL stores persistent product-related information.

- Database: product
- Username: product_user
- Default Port: 5432

### RabbitMQ

RabbitMQ provides asynchronous messaging capabilities.

- Hostname: shopivo-rabbitmq
- AMQP Port: 5672
- Management Port: 15672
- Virtual Host: /

## Prerequisites

Install the following tools:

- Java JDK version compatible with pom.xml.
- Maven.
- Docker.
- PostgreSQL.
- RabbitMQ.

## Related Documentation

- [Architecture](architecture.md)
- [Local Development](development.md)
- [API Reference](api-reference.md)
- [Deployment](deployment.md)
- [Troubleshooting](troubleshooting.md)
