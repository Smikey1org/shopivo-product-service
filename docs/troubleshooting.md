
# Troubleshooting

## Overview

This guide covers common issues encountered when developing and deploying Shopivo Product Service.

## Java and Maven Issues

### Java Version Mismatch

Check Java:

```bash
java -version
```

Check Maven:

```bash
mvn -version
```

Ensure the installed Java version is compatible with the version configured in pom.xml.

### Maven Build Failure

Run:

```bash
mvn clean verify
```

For dependency resolution:

```bash
mvn -U dependency:resolve
```

Inspect the Maven output for dependency conflicts and compilation errors.

## PostgreSQL Connection Issues

### Symptoms

- Application cannot connect to PostgreSQL.
- Datasource initialization fails.
- Database authentication errors.

### Troubleshooting

Check PostgreSQL container:

```bash
docker ps
```

Inspect logs:

```bash
docker logs shopivo-postgres
```

Check network:

```bash
docker network inspect shopivo-network
```

Verify the database:

```bash
docker exec -it shopivo-postgres psql -U postgres -l
```

Confirm that DB_HOST, DB_PORT, DB_USER, DB_PASSWORD, and DB_NAME are correctly configured.

## RabbitMQ Connection Issues

### Symptoms

- Application cannot connect to the broker.
- AMQP authentication failures.
- Message publishing or consumption failures.

### Troubleshooting

Check RabbitMQ:

```bash
docker ps
```

Inspect broker logs:

```bash
docker logs shopivo-rabbitmq
```

Check broker health:

```bash
docker exec shopivo-rabbitmq rabbitmq-diagnostics ping
```

List users:

```bash
docker exec shopivo-rabbitmq rabbitmqctl list_users
```

List queues:

```bash
docker exec shopivo-rabbitmq rabbitmqctl list_queues
```

Verify:

- RABBITMQ_HOST.
- RABBITMQ_PORT.
- RABBITMQ_USER.
- RABBITMQ_PASSWORD.
- Virtual host configuration.
- Queue and exchange declarations.

## Application Not Responding

Test:

```bash
curl -i http://localhost:5002/
```

Inspect logs:

```bash
docker logs shopivo-product
```

Check:

- Application startup status.
- Port mapping.
- Database availability.
- RabbitMQ connectivity.
- Application listening address.

## Docker Container Issues

Check containers:

```bash
docker ps -a
```

Inspect the application:

```bash
docker inspect shopivo-product
```

Check container logs:

```bash
docker logs --tail=100 shopivo-product
```

## Kubernetes Troubleshooting

Check Pods:

```bash
kubectl get pods -n shopivo
```

Describe a Pod:

```bash
kubectl describe pod <pod-name> -n shopivo
```

Check current logs:

```bash
kubectl logs <pod-name> -n shopivo
```

Check previous container logs:

```bash
kubectl logs <pod-name> -n shopivo --previous
```

Check events:

```bash
kubectl get events -n shopivo --sort-by=.metadata.creationTimestamp
```

## RabbitMQ Operational Monitoring

RabbitMQ provides a management dashboard:

```text
http://localhost:15672
```

Monitor:

- Queue depth.
- Message rates.
- Consumer availability.
- Connection status.
- Broker health.

## Security

Never expose:

- Database passwords.
- RabbitMQ credentials.
- Application secrets.
- Production environment files.

Rotate credentials if they are accidentally exposed.

## Getting Support

When reporting issues, include:

- Application version or image tag.
- Java and Maven versions.
- Relevant application logs.
- Database connectivity status.
- RabbitMQ connectivity status.
- Kubernetes events, if applicable.

Remove credentials and sensitive information before sharing logs.
