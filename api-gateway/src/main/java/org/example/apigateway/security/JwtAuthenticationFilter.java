package org.example.apigateway.security;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.example.apigateway.dto.ErrorDTO;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements GatewayFilter {

  public static final String NO_AUTHORIZATION_HEADER_FOUND = "No Authorization header found";
  public static final String INVALID_AUTHORIZATION_HEADER = "Invalid Authorization header";
  public static final String INVALID_TOKEN = "Invalid token";
  public static final String INVALID_SECRET = "Invalid secret";

  private final JwtService jwtService;

  @Override
  public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
    ServerHttpRequest request =  exchange.getRequest();

    if (!request.getHeaders().containsKey(HttpHeaders.AUTHORIZATION)) {
      return unauthorized(exchange, NO_AUTHORIZATION_HEADER_FOUND);
    }

    String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
      return unauthorized(exchange, INVALID_AUTHORIZATION_HEADER);
    }

    String token = authHeader.substring(7);

    try {
      if (!jwtService.isValidToken(token)) {
        return unauthorized(exchange, INVALID_TOKEN);
      }
    } catch (Exception e) {
      return unauthorized(exchange, INVALID_SECRET);
    }

    return chain.filter(exchange);
  }

  private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
    exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

    byte[] bytes;
    try {
      ErrorDTO errorResponse = new ErrorDTO(HttpStatus.UNAUTHORIZED.value(), message);
      bytes = new ObjectMapper().writeValueAsBytes(errorResponse);
    } catch (JsonProcessingException e) {
      bytes = message.getBytes(StandardCharsets.UTF_8);
    }

    DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
    return exchange.getResponse().writeWith(Mono.just(buffer));
  }
}
