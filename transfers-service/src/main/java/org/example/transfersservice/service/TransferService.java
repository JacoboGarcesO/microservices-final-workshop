package org.example.transfersservice.service;

import lombok.RequiredArgsConstructor;
import org.example.transfersservice.dto.ExternalTransactionDTO;
import org.example.transfersservice.mapper.TransactionMapper;
import org.example.transfersservice.model.Transaction;
import org.example.transfersservice.repository.ITransactionRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final ITransactionRepository repository;
    private final AccountService accountService;
    Logger logger = Logger.getLogger(getClass().getName());

    private static final BigDecimal TAX_RATE = new BigDecimal("0.01");

    public Mono<ExternalTransactionDTO> create(ExternalTransactionDTO newTransaction) {

        Transaction transactionDeposit = TransactionMapper.toEntity(newTransaction);

        BigDecimal tax = transactionDeposit.getAmount().multiply(TAX_RATE);
        BigDecimal amountWithTax = transactionDeposit.getAmount().subtract(tax);
        transactionDeposit.setAmount(amountWithTax);
        newTransaction.setAmount(amountWithTax);

        return repository.save(transactionDeposit)
                .flatMap(transaction ->
                        accountService.deposit(newTransaction))
                .thenReturn(newTransaction)
                .doOnError(ex ->
                        logger.info("Error creating transaction: " + ex.getMessage()));


    }
}
