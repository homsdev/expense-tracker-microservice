# Project Memory

Quick reference for the expense-tracker microservices project.

## Stack
- Spring Boot 4.1.1, Java 21, Maven wrapper (`.\mvnw.cmd` in each service folder)
- Services: `transactions-service` (main focus), plus others in the repo root
- Messaging: RabbitMQ (`transaction-exchange`, routing key `transaction.created`)
- Verify with: `.\mvnw.cmd test` inside `transactions-service`

## Decisions
- `.gitignore` uses `/k8s/` (the `./k8s` pattern did not work). `k8s/` is local only, not tracked.
- EXPENSE amounts are stored positive. Only the RabbitMQ event carries the negated amount (`accountBalanceChange`), so the account balance is reduced.
- `Transaction.operationDate` (`LocalDateTime`) is required on create (`CreateTransactionRequest`, `@NotNull`) and returned in `TransactionResponse`.
- Validation errors return 400 `ProblemDetail` with title `Validation error` and an `errors` map (field -> message), handled in `GlobalExceptionHandler`.
- Controller create endpoint uses `@Valid @RequestBody`.
- Filter endpoint: `GET /api/v1/transaction/filter?month=&year=&accountId=`. `month` is 1-12, `year` >= 1, `accountId` not blank. Service builds a `[first day, next month)` range; the repository uses a derived query on `operationDate`.
- API docs through the gateway: `/api/v1/api-docs/{accounts,transactions}` rewrite to each service's `/v3/api-docs`. `/v3` is springdoc's default, not the API version.
- Gateway routes are Java config per profile: `GatewayConfig` (`local`, ports 8082 accounts / 8081 transactions) and `K8sGatewayConfig` (`k8s`, service names). `application-k8s.yaml` holds only the non-route k8s settings.
- Actuator: `/actuator/info` is exposed only under the `k8s` profile, via `K8sActuatorConfig` (`@Profile("k8s")`, `WebEndpointProperties` bean with `health,info`). Build version comes from `build-info` in each POM (`0.0.2-SNAPSHOT` for account and transactions).

## Conventions
- Keep code simple and beginner-readable (see `transactions-service/AGENTS.md`).
- No new dependencies or files without asking.
- Comment only code that needs clarification.
- Git commits include the Copilot co-author trailer.

## Open Items
- Gateway docs URL returned 404 on k8s. Config fixed (`RewritePath` without space, merged `Path` predicates), but the image has not been rebuilt and retested.
- No `application-local.yaml` in any service. Local runs need PostgreSQL (5432 for transactions, 5433 for accounts) and RabbitMQ.
- `TransactionsServiceApplicationTests` (context load) fails: no datasource driver for the default profile.
- Disable OTLP metrics export to stop `Failed to publish metrics to OTLP receiver` errors: env var `MANAGEMENT_OTLP_METRICS_EXPORT_ENABLED=false` in `k8s/transaction-deployment.yaml` (not yet edited).
- Consider `@Positive` on `amount` (not added).
- `updateTransaction` in `TransactionServiceImpl` returns `null` (not implemented).

## Troubleshooting
- Mockito: a mocked `save` returns a separate object; set the fields the service reads on the returned entity.
- `ddl-auto: update` adds new nullable columns (such as `operationDate`) to existing tables; old rows have null values.
