# Shopivo Product Service

Product microservice for the **Shopivo** platform, built with Java, Spring Boot, PostgreSQL and RabbitMQ.

## Overview

The service handles product-related operations within the Shopivo ecosystem.

| Property | Value |
| --- | --- |
| Service Name | `shopivo-product-service` |
| Language | Java |
| Framework | Spring Boot |
| Database | PostgreSQL |
| Message Broker | RabbitMQ |
| Port | `5002` |
| Docker Image | `product-service:latest` |

### Welcome Message

```json
{
  "message": "Welcome to Shopivo Product API",
  "service": "shopivo-product-service",
  "language": "Java",
  "database": "PostgresSQL",
  "framework": "Spring Boot"
}
```

## Prerequisites

- Java JDK (version specified in `pom.xml`)
- Maven
- Docker
- PostgreSQL
- RabbitMQ

## Docker Network

Create the shared network if it does not already exist:

```bash
docker network create shopivo-network
```

## PostgreSQL Setup

Reuse the existing `shopivo-postgres` container if available. Otherwise, create one for development:

```bash
docker volume create shopivo-postgres-data
docker run -d \
  --name shopivo-postgres \
  --network shopivo-network \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=local_admin_password \
  -v shopivo-postgres-data:/var/lib/postgresql/data \
  -p 127.0.0.1:5432:5432 \
  postgres:16
```

Connect to PostgreSQL:

```bash
docker exec -it shopivo-postgres psql -U postgres
```

Create the database and user (run once):

```sql
CREATE USER product_user WITH PASSWORD 'product_123';
CREATE DATABASE product OWNER product_user;
ALTER ROLE product_user CREATEDB;
```

The `CREATEDB` privilege is optional and should be omitted unless required. Exit with `\q`.

## RabbitMQ Setup

Reuse the shared RabbitMQ container if it already exists. For a fresh development installation:

```bash
docker volume create shopivo-rabbitmq-data
docker run -d \
  --name shopivo-rabbitmq \
  --hostname shopivo-rabbitmq \
  --network shopivo-network \
  -p 127.0.0.1:5672:5672 \
  -p 127.0.0.1:15672:15672 \
  -e RABBITMQ_DEFAULT_USER=shopivo_dev \
  -e RABBITMQ_DEFAULT_PASS=shopivo_dev_password \
  -v shopivo-rabbitmq-data:/var/lib/rabbitmq \
  rabbitmq:4-management
```

The default `guest` account is restricted to loopback connections. Use a non-guest account for communication between containers. For an existing broker, create a dedicated account if needed:

```bash
docker exec shopivo-rabbitmq rabbitmqctl add_user shopivo_dev shopivo_dev_password
docker exec shopivo-rabbitmq rabbitmqctl set_permissions -p / shopivo_dev '.*' '.*' '.*'
```

Ensure existing containers are attached to `shopivo-network` (use `docker network connect shopivo-network shopivo-rabbitmq` if not already attached). Configure the Order Service to use valid credentials for the same broker and virtual host.

Management dashboard: http://localhost:15672 (an administrator account is required for full management access).

Verify the broker:

```bash
docker exec shopivo-rabbitmq rabbitmq-diagnostics ping
```

## Environment Variables

| Variable | Description | Docker example |
| --- | --- | --- |
| `DB_HOST` | PostgreSQL hostname | `shopivo-postgres` |
| `DB_PORT` | PostgreSQL port | `5432` |
| `DB_NAME` | Database name | `product` |
| `DB_USER` | Database user | `product_user` |
| `DB_PASSWORD` | Database password | `product_123` |
| `RABBITMQ_USER` | Broker username | `shopivo_dev` |
| `RABBITMQ_PASSWORD` | Broker password | `shopivo_dev_password` |
| `RABBITMQ_HOST` | Broker hostname | `shopivo-rabbitmq` |
| `RABBITMQ_PORT` | AMQP port | `5672` |
| `SERVER_PORT` | Spring Boot HTTP port | `5002` |

### Docker environment

```dotenv
SERVER_PORT=5002
DB_HOST=shopivo-postgres
DB_PORT=5432
DB_NAME=product
DB_USER=product_user
DB_PASSWORD=product_123
RABBITMQ_USER=shopivo_dev
RABBITMQ_PASSWORD=shopivo_dev_password
RABBITMQ_HOST=shopivo-rabbitmq
RABBITMQ_PORT=5672
```

### Local environment

When running Maven directly on the host, use the published database and broker ports:

```dotenv
SERVER_PORT=5002
DB_HOST=localhost
DB_PORT=5432
DB_NAME=product
DB_USER=product_user
DB_PASSWORD=product_123
RABBITMQ_USER=shopivo_dev
RABBITMQ_PASSWORD=shopivo_dev_password
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
```

Spring Boot does not automatically load `.env` files by default. Export these variables in your shell, configure your IDE, or use an existing dotenv integration. For a trusted shell-compatible `.env` on macOS/Linux:

```bash
set -a
source .env
set +a
```

Ensure the application's configuration maps the custom `DB_*` and `RABBITMQ_*` variables to Spring Boot datasource and RabbitMQ properties.

## Installation and Local Development

```bash
git clone <repository-url>
cd shopivo-product-service
```

Build and install:

```bash
mvn clean install
```

Run verification checks:

```bash
mvn clean verify
```

Resolve dependencies with updated snapshot checks if needed:

```bash
mvn -U dependency:resolve
```

Start the development server after configuring the environment:

```bash
mvn spring-boot:run
```

The service should be available at http://localhost:5002.

## Docker Deployment

### Build the image

```bash
docker build -t product-service:latest .
```

### Run the service

```bash
docker run -dit \
  --name shopivo-product \
  --network shopivo-network \
  -e SERVER_PORT=5002 \
  -e DB_HOST=shopivo-postgres \
  -e DB_PORT=5432 \
  -e DB_USER=product_user \
  -e DB_PASSWORD=product_123 \
  -e DB_NAME=product \
  -e RABBITMQ_USER=shopivo_dev \
  -e RABBITMQ_PASSWORD=shopivo_dev_password \
  -e RABBITMQ_HOST=shopivo-rabbitmq \
  -e RABBITMQ_PORT=5672 \
  -p 5002:5002 \
  product-service:latest
```

Alternatively, save the Docker environment configuration in `.env.docker` and use `--env-file .env.docker` instead of the individual `-e` options.

The deployment assumes a working Dockerfile and an application listening on port 5002 on all container interfaces.

### Container management

```bash
docker ps
docker logs -f shopivo-product
docker stop shopivo-product
docker start shopivo-product
docker rm -f shopivo-product
```

## Service Availability

```bash
curl http://localhost:5002/
```

The root endpoint should return the welcome response shown above.

## Project Architecture

```text
                 SHOPIVO ECOSYSTEM
                         |
                  Product Service
                    Port: 5002
                         |
                  Spring Boot API
                       Java
                    /       \
             PostgreSQL    RabbitMQ
             product DB    Message Broker
```

## Development Commands

| Command | Description |
| --- | --- |
| `mvn clean install` | Build, test and install locally |
| `mvn clean verify` | Run build verification |
| `mvn -U dependency:resolve` | Resolve dependencies |
| `mvn spring-boot:run` | Start the application |
| `docker build -t product-service:latest .` | Build Docker image |
| `docker logs -f shopivo-product` | Follow container logs |

## Security Notes

- All example passwords are for local development only.
- Never commit `.env` files or real credentials.
- Use dedicated database and broker accounts with least-privilege permissions.
- Avoid publicly exposing PostgreSQL and RabbitMQ ports.
- Use a secrets manager and encrypted connections in production.
- Preserve database and broker volumes when recreating containers.

## License

This project is part of the **Shopivo** platform.
