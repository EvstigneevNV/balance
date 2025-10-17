package app.balance.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "app.currency")
public class CurrencyProperties {
    private Map<String, BigDecimal> rates;

}
