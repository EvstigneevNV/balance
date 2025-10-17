package app.balance.dto;

import app.balance.entity.enums.Currency;
import app.balance.entity.enums.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class TransactionDtos {

    public record CreateRequest(
            @NotNull TransactionType type, @DecimalMin(value = "0.0001") BigDecimal amount,
            @NotNull Currency currency) {}

    public record Response(UUID id, TransactionType type, BigDecimal amount, Currency currency, Instant timestamp) {}
}
