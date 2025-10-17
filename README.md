# Balance API — Spring Boot + PostgreSQL

REST API для управления балансом счёта. Баланс хранится и показывается в USD. Транзакции возможны в USD/EUR/BYN/RUB. Курсы захардкожены в `application.yml`.

## Быстрый старт

### 1) Поднять PostgreSQL (docker-compose)

```bash
docker-compose up
```

Создаст БД `balance` с пользователем/паролем `balance/balance` на `localhost:5432`.

### 2) Собрать и запустить приложение

```bash
mvn spring-boot:run
```

Swagger UI: http://localhost:8080/swagger-ui/index.html

## Эндпоинты

- `POST /balances` — создать баланс:
  ```json
  { "name": "main-account" }
  ```
- `GET /balances/{name}` — текущий баланс в USD.
- `GET /balances/{name}/transactions` — список транзакций.
- `POST /balances/{name}/transactions` — создать транзакцию:
  ```json
  {
    "type": "deposit",    // или "withdraw"
    "amount": 100.0,
    "currency": "EUR"
  }
  ```

## Примеры запроса

```bash
curl -X POST http://localhost:8080/balances -H "Content-Type: application/json" -d '{ "name":"main-account" }'
curl -X POST http://localhost:8080/balances/main-account/transactions -H "Content-Type: application/json" -d '{ "type":"deposit","amount":100,"currency":"EUR" }'
curl http://localhost:8080/balances/main-account
curl -X POST http://localhost:8080/balances/main-account/transactions
```
