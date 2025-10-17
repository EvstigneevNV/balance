package app.balance.dto;

import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public class BalanceDtos {

    public record CreateRequest(@NotBlank String name) {}

    public record BalanceResponse(String name, BigDecimal balanceUsd) {}

}
