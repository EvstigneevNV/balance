# Balance API — Spring Boot + PostgreSQL

REST API для управления балансом счёта. Баланс хранится и показывается в USD. Транзакции возможны в USD/EUR/BYN/RUB. Курсы захардкожены в `application.yml`.

## Быстрый старт

### 1) Поднять PostgreSQL (docker-compose)

```bash
docker compose up -d
```

Создаст БД `balance` с пользователем/паролем `balance/balance` на `localhost:5432`.

### 2) Собрать и запустить приложение

```bash
./mvnw spring-boot:run
# или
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
    "currency": "EUR",
    "timestamp": "2025-10-17T12:00:00Z" // опционально
  }
  ```

## Детали реализации

- Таблицы создаются миграцией Flyway `V1__init.sql`.
- UUID транзакций генерируются на сервере.
- Баланс вычисляется как сумма всех транзакций, конвертированных в USD.
- Конвертация: множим на курс к USD (см. `app.currency.rates` в `application.yml`).

## Docker

Собрать образ приложения:
```bash
mvn -DskipTests package
java -jar target/balance-api-1.0.0.jar
# или
mvn spring-boot:build-image
docker run -p 8080:8080 --network host balance-api:1.0.0
```

## Пример запроса

```bash
curl -X POST http://localhost:8080/balances -H "Content-Type: application/json" -d '{ "name":"main-account" }'
curl -X POST http://localhost:8080/balances/main-account/transactions -H "Content-Type: application/json" -d '{ "type":"deposit","amount":100,"currency":"EUR" }'
curl http://localhost:8080/balances/main-account
```
