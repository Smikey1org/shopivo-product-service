
# Deployment

## Overview

Shopivo Product Service supports Docker-based deployment and can be integrated into the Shopivo Kubernetes platform.

The application requires PostgreSQL and RabbitMQ connectivity.

## Docker Image

Local image:

```text
product-service:latest
```

Recommended production naming convention:

```text
smikey1/shopivo-product-service:sha-<commit-sha>
```

Immutable commit-based tags make it easier to trace deployed images back to source code.

## Build Docker Image

```bash
docker build -t product-service:latest .
```

## Infrastructure Dependencies

Before running the Product Service, ensure the following containers are available:

| Container | Purpose | Port |
|---|---|---|
| shopivo-postgres | PostgreSQL | 5432 |
| shopivo-rabbitmq | RabbitMQ | 5672 |
| shopivo-product | Product API | 5002 |

All containers must be connected to the appropriate Docker network.

## Run Product Service

```bash
docker run -dit \
  --name shopivo-product \
  --network shopivo-network \
  -e SERVER_PORT=5002 \
  -e DB_HOST=shopivo-postgres \
  -e DB_PORT=5432 \
  -e DB_USER=product_user \
  -e DB_PASSWORD=<product-password> \
  -e DB_NAME=product \
  -e RABBITMQ_USER=shopivo_dev \
  -e RABBITMQ_PASSWORD=<broker-password> \
  -e RABBITMQ_HOST=shopivo-rabbitmq \
  -e RABBITMQ_PORT=5672 \
  -p 5002:5002 \
  product-service:latest
```

Use a secrets manager or appropriate secret injection mechanism in production.

## Verify Deployment

Check running containers:

```bash
docker ps
```

Check application logs:

```bash
docker logs -f shopivo-product
```

Verify API availability:

```bash
curl http://localhost:5002/
```

## Container Management

Stop:

```bash
docker stop shopivo-product
```

Start:

```bash
docker start shopivo-product
```

Remove:

```bash
docker rm -f shopivo-product
```

## Kubernetes Deployment

The Product Service can run as a Kubernetes Deployment.

Typical Kubernetes resources include:

| Resource | Purpose |
|---|---|
| Deployment | Manages application replicas |
| ReplicaSet | Maintains Pod count |
| Pod | Runs the Spring Boot container |
| Service | Provides stable internal access |
| ConfigMap | Stores non-sensitive configuration |
| Secret | Stores database and RabbitMQ credentials |

## Kubernetes Environment Variables

The deployment requires:

- SERVER_PORT
- DB_HOST
- DB_PORT
- DB_NAME
- DB_USER
- DB_PASSWORD
- RABBITMQ_HOST
- RABBITMQ_PORT
- RABBITMQ_USER
- RABBITMQ_PASSWORD

## Kubernetes Operations

Check Pods:

```bash
kubectl get pods -n shopivo
```

Check Deployment:

```bash
kubectl get deployment -n shopivo
```

View application logs:

```bash
kubectl logs -f deployment/shopivo-product-service -n shopivo
```

Check Service:

```bash
kubectl get svc -n shopivo
```

Describe Deployment:

```bash
kubectl describe deployment shopivo-product-service -n shopivo
```

Adjust resource names and namespace to match the actual cluster configuration.

## Production Recommendations

- Use immutable SHA-based image tags.
- Configure readiness and liveness probes.
- Configure resource requests and limits.
- Store credentials in Kubernetes Secrets.
- Monitor database connection health.
- Monitor RabbitMQ connectivity and queue depth.
- Implement appropriate message retry and dead-letter policies.
- Use persistent storage for PostgreSQL and RabbitMQ.
