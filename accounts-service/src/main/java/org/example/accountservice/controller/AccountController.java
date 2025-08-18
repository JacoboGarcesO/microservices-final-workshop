package org.example.accountservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.accountservice.dto.AccountDTO;
import org.example.accountservice.dto.AmountDTO;
import org.example.accountservice.dto.CreateAccountDTO;
import org.example.accountservice.dto.GetTransactionDTO;
import org.example.accountservice.service.AccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService service;

    @GetMapping
    public Flux<AccountDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{number}")
    public Mono<AccountDTO> getByNumber(@PathVariable String number) {
        return service.getByNumber(number);
    }

    @GetMapping("/{number}/movements")
    public Flux<GetTransactionDTO> getMovements(@PathVariable String number) {
        return service.getMovements(number);
    }

    @PostMapping
    public Mono<AccountDTO> create(@RequestBody CreateAccountDTO newAccount) {
        return service.create(newAccount);
    }

    @PutMapping("/{number}")
    public Mono<AccountDTO> update(@PathVariable String number, @RequestBody AccountDTO accountDTO) {
        return service.update(number, accountDTO);
    }

    @PutMapping("/{number}/deposit")
    public Mono<AccountDTO> deposit(@PathVariable String number, @RequestBody AmountDTO amountDTO) {
        return service.deposit(number, amountDTO);
    }

    @PutMapping("/{number}/withdraw")
    public Mono<AccountDTO> withdraw(@PathVariable String number, @RequestBody AmountDTO amountDTO) {
        return service.withdraw(number, amountDTO);
    }
}
