package org.example.bankservice.repository;

import org.example.bankservice.model.Bank;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface IBankRepository extends ReactiveCrudRepository<Bank, Long> {
    Mono<Bank> findByCode(String code);
    Mono<Boolean> existsByCode(String code);
}
