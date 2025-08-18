package org.example.apigateway.config;

import lombok.RequiredArgsConstructor;
import org.example.apigateway.security.JwtAuthenticationFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RouteConfig {

    private final RoutesProperties routesProperties;
    private final JwtAuthenticationFilter filter;

    @Bean
    public RouteLocator createRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(routesProperties.getBankService().getId(), route ->
                        route.path(routesProperties.getBankService().getPath())
                             .filters(gtf -> gtf.filter(filter))
                             .uri(routesProperties.getBankService().getUri()))
                .route(routesProperties.getAccountService().getId(), route ->
                        route.path(routesProperties.getAccountService().getPath())
                                .filters(gtf -> gtf.filter(filter))
                                .uri(routesProperties.getAccountService().getUri()))
                .route(routesProperties.getTransactionService().getId(), route ->
                        route.path(routesProperties.getTransactionService().getPath())
                                .filters(gtf -> gtf.filter(filter))
                                .uri(routesProperties.getTransactionService().getUri()))
                .route(routesProperties.getAuthService().getId(), route ->
                        route.path(routesProperties.getAuthService().getPath())
                                .uri(routesProperties.getAuthService().getUri()))
                .build();
    }
}
