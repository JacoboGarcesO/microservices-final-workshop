package org.example.transactionsservice.mapper;

import org.example.transactionsservice.dto.AccountDTO;
import org.example.transactionsservice.dto.CreateTransactionDTO;
import org.example.transactionsservice.dto.ExternalTransactionDTO;
import org.example.transactionsservice.model.Transaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionMapper {

    private TransactionMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static ExternalTransactionDTO toDTO(AccountDTO destinationAccount, Transaction transaction) {
        return ExternalTransactionDTO.builder()
                .accountId(transaction.getAccountId())
                .accountNumber(destinationAccount.getNumber())
                .type(transaction.getType())
                .amount(transaction.getAmount())
                .build();
    }

    public static CreateTransactionDTO toDTO(ExternalTransactionDTO externalTransactionDTO) {
        return CreateTransactionDTO.builder()
                .destinationAccountNumber(externalTransactionDTO.getAccountNumber())
                .amount(externalTransactionDTO.getAmount())
                .build();
    }

    public static Transaction toEntity(AccountDTO accountDTO, BigDecimal amount, TransactionType type) {
        return Transaction.builder()
                .accountId(accountDTO.getId())
                .amount(amount)
                .type(String.valueOf(type))
                .createdAt(LocalDateTime.now())
                .build();
    }

    public static Transaction toEntity(ExternalTransactionDTO externalTransactionDTO, TransactionType type) {
        return Transaction.builder()
                .accountId(externalTransactionDTO.getAccountId())
                .amount(externalTransactionDTO.getAmount())
                .type(String.valueOf(type))
                .createdAt(LocalDateTime.now())
                .build();
    }
}
