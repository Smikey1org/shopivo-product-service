
# Local Development

## Overview

This guide explains how to configure, build, and run Shopivo Product Service locally.

## Prerequisites

| Tool | Purpose |
|---|---|
| Java JDK | Application runtime |
| Maven | Build automation |
| Docker | Infrastructure containers |
| PostgreSQL | Database |
| RabbitMQ | Message broker |
| Git | Source control |

Use the Java version specified in pom.xml.

## Clone Repository

```bash
git clone <repository-url>
cd shopivo-product-service
```

## Build Application

Install dependencies and build the application:

```bash
mvn clean install
```

Run verification:

```bash
mvn clean verify
```

Resolve dependencies:

```bash
mvn -U dependency:resolve
```

## Infrastructure Setup

### Create Docker Network

```bash
docker network create shopivo-network
```

If it already exists, reuse it.

### PostgreSQL Setup

Create a PostgreSQL container if one is not already running:

```bash
docker volume create shopivo-postgres-data

docker run -d \
  --name shopivo-postgres \
  --network shopivo-network \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=<local-password> \
  -v shopivo-postgres-data:/var/lib/postgresql/data \
  -p 127.0.0.1:5432:5432 \
  postgres:16
```

Connect:

```bash
docker exec -it shopivo-postgres psql -U postgres
```

Create database credentials:

```sql
CREATE USER product_user WITH PASSWORD '<product-password>';
CREATE DATABASE product OWNER product_user;
```

### RabbitMQ Setup

Create a RabbitMQ container if needed:

```bash
docker volume create shopivo-rabbitmq-data

docker run -d \
  --name shopivo-rabbitmq \
  --hostname shopivo-rabbitmq \
  --network shopivo-network \
  -p 127.0.0.1:5672:5672 \
  -p 127.0.0.1:15672:15672 \
  -e RABBITMQ_DEFAULT_USER=shopivo_dev \
  -e RABBITMQ_DEFAULT_PASS=<broker-password> \
  -v shopivo-rabbitmq-data:/var/lib/rabbitmq \
  rabbitmq:4-management
```

Verify RabbitMQ:

```bash
docker exec shopivo-rabbitmq rabbitmq-diagnostics ping
```

Management dashboard:

`http://localhost:15672`

## Environment Configuration

Create a `.env` file.

```dotenv
SERVER_PORT=5002

DB_HOST=localhost
DB_PORT=5432
DB_NAME=product
DB_USER=product_user
DB_PASSWORD=<product-password>

RABBITMQ_USER=shopivo_dev
RABBITMQ_PASSWORD=<broker-password>
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
```

Spring Boot does not automatically load `.env` files by default.

Export the variables on macOS/Linux:

```bash
set -a
source .env
set +a
```

Ensure the application configuration maps these custom environment variables to the appropriate Spring Boot datasource and RabbitMQ properties.

## Run Application

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The application should be available at:

`http://localhost:5002`

## Verify Service

```bash
curl -i http://localhost:5002/
```

Expected response:

```json
{
  "message": "Welcome to Shopivo Product API",
  "service": "shopivo-product-service",
  "language": "Java",
  "database": "PostgresSQL",
  "framework": "Spring Boot"
}
```

## Development Commands

| Command | Description |
|---|---|
| mvn clean install | Build and install |
| mvn clean verify | Run verification |
| mvn -U dependency:resolve | Resolve dependencies |
| mvn spring-boot:run | Start application |
| java -version | Check Java version |
| mvn -version | Check Maven version |

## Development Best Practices

- Keep configuration externalized.
- Use dependency injection.
- Separate API, business logic, and persistence concerns.
- Handle database exceptions appropriately.
- Design RabbitMQ consumers for reliable message processing.
- Write unit and integration tests.
