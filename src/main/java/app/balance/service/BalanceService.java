package app.balance.service;

import app.balance.entity.Balance;
import app.balance.entity.enums.Currency;
import app.balance.entity.Transaction;
import app.balance.entity.enums.TransactionType;
import app.balance.repo.BalanceRepository;
import app.balance.repo.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@RequiredArgsConstructor
@Service
public class BalanceService {

    private final BalanceRepository balanceRepository;

    private final TransactionRepository transactionRepository;

    private final CurrencyService currencyService;


    @Transactional
    public Balance createBalance(String name) {
        if (balanceRepository.existsByName(name)) {
            throw new IllegalStateException("Balance with this name already exists");
        }
        Balance b = Balance.builder().name(name).value(BigDecimal.ZERO).build();
        return balanceRepository.save(b);
    }

    @Transactional(readOnly = true)
    public Balance getBalanceByName(String name) {
        return balanceRepository.findByName(name).orElseThrow(() -> new IllegalArgumentException("Balance not found"));
    }


    @Transactional
    public Transaction addTransaction(Balance balance, TransactionType type, BigDecimal amount, Currency currency) {
        Transaction tx = Transaction.builder()
                .balance(balance)
                .type(type)
                .amount(amount)
                .currency(currency)
                .timestamp(Instant.now())
                .build();

        BigDecimal usd = currencyService.toUsd(amount, currency);
        BigDecimal total = type == TransactionType.deposit ? balance.getValue().add(usd) : balance.getValue().subtract(usd);

        balanceRepository.updateValue(total, balance.getName());
        return transactionRepository.save(tx);
    }

    @Transactional(readOnly = true)
    public List<Transaction> listTransactions(Balance balance) {
        return transactionRepository.findByBalance_IdOrderByTimestampAsc(balance.getId());
    }
}
