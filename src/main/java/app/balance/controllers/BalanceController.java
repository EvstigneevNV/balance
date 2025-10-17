package app.balance.controllers;

import app.balance.dto.BalanceDtos;
import app.balance.dto.TransactionDtos;
import app.balance.entity.Balance;
import app.balance.entity.enums.TransactionType;
import app.balance.entity.enums.Currency;
import app.balance.dto.TransactionMapper;
import app.balance.service.BalanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/balances")
public class BalanceController {

    private final BalanceService service;

    private final TransactionMapper txMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BalanceDtos.BalanceResponse createBalance(@Valid @RequestBody BalanceDtos.CreateRequest req) {
        Balance b = service.createBalance(req.name());
        return new BalanceDtos.BalanceResponse(b.getName(), BigDecimal.ZERO);
    }

    @GetMapping("/{name}")
    public BalanceDtos.BalanceResponse getBalance(@PathVariable(name = "name") String name) {
        Balance b = service.getBalanceByName(name);
        return new BalanceDtos.BalanceResponse(b.getName(), b.getValue().setScale(2, RoundingMode.HALF_UP));
    }

    @GetMapping("/{name}/transactions")
    public List<TransactionDtos.Response> listTransactions(@PathVariable(name = "name") String name) {
        Balance b = service.getBalanceByName(name);
        return service.listTransactions(b).stream().map(txMapper::toDto).toList();
    }

    @PostMapping("/{name}/transactions")
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionDtos.Response createTransaction(@PathVariable(name = "name") String name,
                                                      @Valid @RequestBody TransactionDtos.CreateRequest req) {
        Balance b = service.getBalanceByName(name);
        TransactionType type = req.type();
        BigDecimal amount = req.amount();
        Currency currency = req.currency();
        return txMapper.toDto(service.addTransaction(b, type, amount, currency));
    }

    @ExceptionHandler({IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(RuntimeException ex) { return ex.getMessage(); }

    @ExceptionHandler({IllegalStateException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleConflict(RuntimeException ex) { return ex.getMessage(); }
}
