package org.example.transactionsservice.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "event.config.transfer-event")
public class TransferEventProperties {

    private String queueName;
    private String exchangeName;
    private String routingKey;
}
