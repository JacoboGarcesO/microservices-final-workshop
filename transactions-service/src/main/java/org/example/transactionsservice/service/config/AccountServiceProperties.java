package org.example.transactionsservice.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "services.config.account-service")
public class AccountServiceProperties {

    private String urlGetAccount;
    private String urlDeposit;
    private String urlWithdraw;

}
