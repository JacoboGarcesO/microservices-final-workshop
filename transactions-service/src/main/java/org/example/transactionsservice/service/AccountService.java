package org.example.transactionsservice.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.example.transactionsservice.dto.AccountDTO;
import org.example.transactionsservice.dto.AmountDTO;
import org.example.transactionsservice.dto.CreateTransactionDTO;
import org.example.transactionsservice.model.exception.ServiceException;
import org.example.transactionsservice.service.config.AccountServiceProperties;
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

    public Mono<AccountDTO> getAccount(String accountNumber) {
        return webClientBuilder.build()
                .get()
                .uri(serviceProperties.getUrlGetAccount(), accountNumber)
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

    public Mono<AccountDTO> deposit(CreateTransactionDTO newTransaction) {

        AmountDTO amountDTO = AmountDTO.builder()
                .amount(newTransaction.getAmount())
                .build();

        return webClientBuilder.build()
                .put()
                .uri(serviceProperties.getUrlDeposit(), newTransaction.getDestinationAccountNumber())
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

    public Mono<AccountDTO> withdraw(CreateTransactionDTO newTransaction) {
        AmountDTO amountDTO = AmountDTO.builder()
                .amount(newTransaction.getAmount())
                .build();

        return webClientBuilder.build()
                .put()
                .uri(serviceProperties.getUrlWithdraw(), newTransaction.getSourceAccountNumber())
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
