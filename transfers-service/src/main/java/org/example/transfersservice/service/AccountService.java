package org.example.transfersservice.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.example.transfersservice.dto.AccountDTO;
import org.example.transfersservice.dto.AmountDTO;
import org.example.transfersservice.dto.ExternalTransactionDTO;
import org.example.transfersservice.model.exception.ServiceException;
import org.example.transfersservice.service.config.AccountServiceProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final WebClient.Builder webClientBuilder;
    private final ObjectMapper mapper = new ObjectMapper();
    private final AccountServiceProperties serviceProperties;

    public Mono<AccountDTO> deposit(ExternalTransactionDTO newTransaction) {

        AmountDTO amountDTO = AmountDTO.builder()
                .amount(newTransaction.getAmount())
                .build();

        return webClientBuilder.build()
                .post()
                .uri(serviceProperties.getUrlDeposit(), newTransaction.getAccountNumber())
                .body(Mono.just(amountDTO), AmountDTO.class)
                .retrieve()
                .bodyToMono(AccountDTO.class)
                .onErrorMap(WebClientResponseException.class, ex -> {
                    try {
                        return mapper.readValue(ex.getResponseBodyAsString(), ServiceException.class);
                    }catch (JsonProcessingException e) {
                        return new ServiceException(ex.getMessage(), ex.getStatusCode().value());
                    }
                });
    }

}
