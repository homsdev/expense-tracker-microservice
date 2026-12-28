# Expense Tracker Microservices

## Development Compose

The default Compose file starts the development infrastructure:

```bash
docker compose up --build
```

This starts the API gateway, Eureka discovery server, and RabbitMQ. The
account and transaction services can be run from the IDE using their normal
development configuration.

Stop the development stack with:

```bash
docker compose down
```

## Production Compose

The production Compose file starts the complete application stack, including
the API gateway, Eureka, account service, transaction service, PostgreSQL
databases, and RabbitMQ:

```bash
export POSTGRES_USER=expense_tracker
export POSTGRES_PASSWORD=change-this-password
export RABBITMQ_DEFAULT_USER=expense_tracker
export RABBITMQ_DEFAULT_PASS=change-this-password

docker compose -f docker-compose.prod.yml up --build -d
```

The public API is available at `http://localhost:9000`. Production database
and RabbitMQ data are stored in named Docker volumes.

View production logs with:

```bash
docker compose -f docker-compose.prod.yml logs -f
```

Stop the production stack with:

```bash
docker compose -f docker-compose.prod.yml down
```

Add `-v` when the persisted production data should also be removed.
