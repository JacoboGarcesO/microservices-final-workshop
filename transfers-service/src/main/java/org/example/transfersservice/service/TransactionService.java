package org.example.transfersservice.service;


import lombok.RequiredArgsConstructor;
import org.example.transfersservice.dto.ExternalTransactionDTO;
import org.example.transfersservice.service.config.TransactionServiceProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final WebClient.Builder webClientBuilder;
    private final TransactionServiceProperties serviceProperties;

    private static final BigDecimal TAX_RATE = new BigDecimal("0.01");

    Logger logger = LoggerFactory.getLogger(TransactionService.class);

    public Mono<ExternalTransactionDTO> deposit(ExternalTransactionDTO newTransaction) {

        BigDecimal tax = newTransaction.getAmount().multiply(TAX_RATE);
        BigDecimal amountWithTax = newTransaction.getAmount().subtract(tax);
        newTransaction.setAmount(amountWithTax);

        return webClientBuilder.build()
                .post()
                .uri(serviceProperties.getUrlDepositTransaction())
                .body(Mono.just(newTransaction), ExternalTransactionDTO.class)
                .retrieve()
                .bodyToMono(ExternalTransactionDTO.class)
                .doOnSuccess(response ->
                        logger.info("Successfully created deposit: {}", response))
                .doOnError(ex ->
                        logger.error("Error creating deposit", ex)
                );
    }

}
