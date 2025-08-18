package org.example.apigateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RouteConfig {

    private final RoutesProperties routesProperties;

    @Bean
    public RouteLocator createRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(routesProperties.getBanksService().getId(), route ->
                        route.path(routesProperties.getBanksService().getPath())
                                .uri(routesProperties.getBanksService().getUrl()))
                .build();
    }
}
