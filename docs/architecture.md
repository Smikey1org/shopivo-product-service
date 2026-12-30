
# Architecture

## Overview

Shopivo Product Service follows a microservice architecture using Spring Boot.

The service exposes HTTP endpoints and integrates with PostgreSQL for persistence and RabbitMQ for asynchronous messaging.

## High-Level Architecture

```mermaid
flowchart TD
    Client[Shopivo Client]
    Gateway[Nginx Gateway]
    Product[Product Service<br/>Port 5002]
    API[Spring Boot REST API]
    Logic[Product Business Logic]
    DB[(PostgreSQL<br/>product database)]
    MQ[RabbitMQ]

    Client --> Gateway
    Gateway --> Product
    Product --> API
    API --> Logic
    Logic --> DB
    Logic <--> MQ
```

## Application Components

### 1. API Layer

Spring Boot exposes HTTP endpoints for product-related operations.

It acts as the entry point for incoming HTTP requests.

### 2. Business Logic Layer

The application layer handles product-related business operations.

It coordinates interactions between the API, database, and messaging components.

### 3. Persistence Layer

PostgreSQL provides persistent storage.

The service connects to the database using environment-based configuration.

### 4. Messaging Layer

RabbitMQ provides asynchronous communication capabilities.

It allows the Product Service to participate in event-driven communication across the Shopivo ecosystem.

Actual exchanges, queues, routing keys, and event contracts should be documented according to the implemented configuration.

## Database Architecture

The service uses PostgreSQL.

| Property | Value |
|---|---|
| Database | product |
| Username | product_user |
| Host | shopivo-postgres |
| Port | 5432 |

## Messaging Architecture

RabbitMQ is used as the message broker.

| Property | Value |
|---|---|
| Broker | RabbitMQ |
| Hostname | shopivo-rabbitmq |
| AMQP Port | 5672 |
| Management Port | 15672 |
| Username | shopivo_dev |
| Virtual Host | / |

### Messaging Flow

```mermaid
flowchart LR
    Product[Product Service]
    Broker[RabbitMQ Broker]
    Order[Order Service]

    Product -->|Publish messages| Broker
    Broker -->|Deliver messages| Order
```

This illustrates a possible integration between Product and Order services. The actual event direction and message contracts depend on the application implementation.

## Infrastructure Architecture

The Product Service uses a shared Docker network.

```mermaid
flowchart TB
    subgraph Network["shopivo-network"]
        Product["Product Service<br/>Port 5002"]
        PostgreSQL["shopivo-postgres<br/>Port 5432"]
        RabbitMQ["shopivo-rabbitmq<br/>Port 5672"]
    end

    Product --> PostgreSQL
    Product --> RabbitMQ
```

## Microservices Integration

The Product Service is part of the Shopivo ecosystem.

Potential integration points include:

- Nginx Gateway for external HTTP traffic.
- Order Service for product-related order processing.
- Other services through RabbitMQ messaging.

Integration contracts should be maintained consistently across services.

## Architecture Considerations

- Keep services independently deployable.
- Use PostgreSQL for persistent data.
- Use RabbitMQ for asynchronous messaging.
- Configure dependencies through environment variables.
- Avoid hardcoded infrastructure credentials.
- Design message consumers to handle duplicate delivery safely.
- Implement appropriate retry and dead-letter handling where required.
