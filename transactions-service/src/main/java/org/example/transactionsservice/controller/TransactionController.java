package org.example.transactionsservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.transactionsservice.dto.CreateTransactionDTO;
import org.example.transactionsservice.dto.ExternalTransactionDTO;
import org.example.transactionsservice.service.TransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/transaction")
public class TransactionController {

    private final TransactionService service;

    @PostMapping
    public Mono<CreateTransactionDTO> transaction(@RequestBody CreateTransactionDTO transaction) {
        return service.create(transaction);
    }

    @PostMapping("/deposit")
    public Mono<ExternalTransactionDTO> transaction(@RequestBody ExternalTransactionDTO transaction) {
        return service.deposit(transaction);
    }


}
