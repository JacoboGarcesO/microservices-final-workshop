package org.example.transfersservice.repository;

import org.example.transfersservice.model.Transaction;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ITransactionRepository extends ReactiveCrudRepository<Transaction, Long> {
    Flux<Transaction> findAllByAccountId(Long accountId);
}
