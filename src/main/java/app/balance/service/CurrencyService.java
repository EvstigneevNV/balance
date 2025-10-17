package app.balance.service;

import app.balance.config.CurrencyProperties;
import app.balance.entity.enums.Currency;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class CurrencyService {

    private final Map<String, BigDecimal> ratesToUsd;

    public CurrencyService(CurrencyProperties props) {
        this.ratesToUsd = props.getRates();
    }

    public BigDecimal toUsd(BigDecimal amount, Currency currency) {
        BigDecimal rate = ratesToUsd.get(currency.name());

        if (rate == null)
            throw new IllegalArgumentException("Unsupported currency: " + currency);

        return amount.multiply(rate);
    }
}
