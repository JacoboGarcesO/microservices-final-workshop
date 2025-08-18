package org.example.transfersservice.mapper;

import org.example.transfersservice.dto.ExternalTransactionDTO;
import org.example.transfersservice.model.Transaction;

import java.time.LocalDateTime;

public class TransactionMapper {

    private TransactionMapper() {
        throw new IllegalStateException("Utility class");
    }


    public static Transaction toEntity(ExternalTransactionDTO newTransaction) {
        return Transaction.builder()
                .accountId(newTransaction.getAccountId())
                .amount(newTransaction.getAmount())
                .type(String.valueOf(TransactionType.DEPOSIT))
                .createdAt(LocalDateTime.now())
                .build();
    }
}
