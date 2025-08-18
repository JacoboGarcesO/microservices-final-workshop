package org.example.apigateway.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "services.config")
public class RoutesProperties {

    private RouteProperties banksService;

    @Data
    public static class RouteProperties {
        private String id;
        private String url;
        private String path;
    }
}
