package org.example.bankservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.bankservice.dto.BankDTO;
import org.example.bankservice.service.BankService;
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
@RequestMapping("/api/v1/bank")
public class BankController {

    private final BankService service;

    @GetMapping
    public Flux<BankDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{code}")
    public Mono<BankDTO> getByCode(@PathVariable String code) {
        return service.getByCode(code);
    }

    @PostMapping
    public Mono<BankDTO> createBank(@RequestBody BankDTO newBank) {
        return service.create(newBank);
    }

    @PutMapping("/{code}")
    public Mono<BankDTO> updateBank(@PathVariable String code, @RequestBody BankDTO bankDTO) {
        return service.update(code, bankDTO);
    }
}
