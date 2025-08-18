package org.example.apigateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "services.config")
public class RoutesProperties {

    private RouteProperties bankService;
    private RouteProperties accountService;
    private RouteProperties transactionService;
    private RouteProperties authService;

    @Data
    public static class RouteProperties {
        private String id;
        private String uri;
        private String path;
    }
}
