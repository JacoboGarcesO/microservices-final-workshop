package org.example.accountservice.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.example.accountservice.dto.BankDTO;
import org.example.accountservice.model.exception.ServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BankService {

    private final WebClient.Builder webClientBuilder;
    private final ObjectMapper mapper = new ObjectMapper();

    @Value("${services.config.bank-service.url}")
    private String bankServiceUrl;

    public Mono<BankDTO> getBank(String bankCode) {
        return webClientBuilder.build()
                .get()
                .uri(bankServiceUrl, bankCode)
                .retrieve()
                .bodyToMono(BankDTO.class)
                .onErrorMap(WebClientResponseException.class, ex -> {
                    try {
                        return mapper.readValue(ex.getResponseBodyAsString(), ServiceException.class);
                    } catch (Exception e) {
                        return new ServiceException(ex.getMessage(), ex.getStatusCode().value());
                    }
                });
    }

}
