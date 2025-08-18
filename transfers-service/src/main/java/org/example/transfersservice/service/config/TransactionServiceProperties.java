package org.example.transfersservice.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "services.config.transaction-service")
public class TransactionServiceProperties {

    private String urlDepositTransaction;

}
