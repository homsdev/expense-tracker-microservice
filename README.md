# Expense Tracker Microservices

## Local Compose infrastructure

The Compose stack runs the API gateway, Eureka discovery server, and RabbitMQ.
The account and transaction services remain IDE-run applications.

Start the infrastructure from the repository root:

```text
docker compose up --build
```

Run the IDE services with their normal configuration:

* `account-service`: port `8082`, PostgreSQL at `localhost:5433`, RabbitMQ at
  `localhost:5672`
* `transactions-service`: port `8081`, PostgreSQL at `localhost:5432`,
  RabbitMQ at `localhost:5672`

Both IDE services register with Eureka at `http://localhost:8761/eureka/`.
The Compose gateway uses the `compose` profile and forwards requests from
`http://localhost:9000` to the IDE services through
`host.docker.internal`.

RabbitMQ management is available at `http://localhost:15672` with the local
development credentials `guest` / `guest`.

Stop the stack with `docker compose down`. Add `-v` only when the local
RabbitMQ data volume should also be removed.
