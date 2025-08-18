package org.example.transactionsservice.service;


import lombok.RequiredArgsConstructor;
import org.example.transactionsservice.dto.AccountDTO;
import org.example.transactionsservice.dto.CreateTransactionDTO;
import org.example.transactionsservice.dto.ExternalTransactionDTO;
import org.example.transactionsservice.mapper.TransactionMapper;
import org.example.transactionsservice.mapper.TransactionType;
import org.example.transactionsservice.model.Transaction;
import org.example.transactionsservice.model.exception.ServiceException;
import org.example.transactionsservice.repository.ITransactionRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final ITransactionRepository repository;
    private final AccountService accountService;
    private final TransferPublisher transferPublisher;

    public static final String TRANSACTION_AMOUNT_MUST_BE_GREATER_THAN_ZERO = "Transaction amount must be greater than zero";
    public static final String INSUFFICIENT_BALANCE_IN_SOURCE_ACCOUNT = "Insufficient balance in source account";
    public static final String SOURCE_AND_DESTINATION_ACCOUNTS_CANNOT_BE_THE_SAME = "Source and destination accounts cannot be the same";


    public Mono<CreateTransactionDTO> create(CreateTransactionDTO newTransaction) {
        return Mono.zip(
                accountService.getAccount(newTransaction.getSourceAccountNumber()),
                accountService.getAccount(newTransaction.getDestinationAccountNumber()))
                .flatMap(response ->
                        transactionValidations(newTransaction, response.getT1())
                                .flatMap(validated ->
                                        makeTransaction(newTransaction, response.getT1(), response.getT2()))
                );
    }

    public Mono<CreateTransactionDTO> makeTransaction(CreateTransactionDTO newTransaction,
                                                      AccountDTO sourceAccount,
                                                      AccountDTO destinationAccount) {

        Transaction transactionDeposit = TransactionMapper
                .toEntity(destinationAccount, newTransaction.getAmount(), TransactionType.DEPOSIT);

        Transaction transactionWithdrawal = TransactionMapper
                .toEntity(sourceAccount, newTransaction.getAmount(), TransactionType.WITHDRAWAL);

        if(sourceAccount.getBankId().equals(destinationAccount.getBankId())){
            return Mono.zip(
                       repository.save(transactionDeposit),
                       repository.save(transactionWithdrawal)
                    )
                    .flatMap( transactions ->
                            Mono.zip(
                                    accountService.deposit(newTransaction),
                                    accountService.withdraw(newTransaction))
                                    .flatMap(movements -> Mono.just(newTransaction)));
        }

        return repository.save(transactionWithdrawal)
                .flatMap(savedTransaction ->
                        accountService.withdraw(newTransaction))
                .flatMap(withdraw ->
                        transferPublisher.publishTransferEvent(TransactionMapper.toDTO(destinationAccount, transactionDeposit))
                )
                .thenReturn(newTransaction);
    }

    public Mono<Boolean> transactionValidations(CreateTransactionDTO newTransaction,
                                                AccountDTO source){

        if (newTransaction.getSourceAccountNumber().equals(newTransaction.getDestinationAccountNumber())) {
            return Mono.error(new ServiceException(SOURCE_AND_DESTINATION_ACCOUNTS_CANNOT_BE_THE_SAME, 400));
        }
        if (newTransaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return Mono.error(new ServiceException(TRANSACTION_AMOUNT_MUST_BE_GREATER_THAN_ZERO, 400));
        }
        if (newTransaction.getAmount().compareTo(source.getBalance()) > 0) {
            return Mono.error(new ServiceException(INSUFFICIENT_BALANCE_IN_SOURCE_ACCOUNT, 400));
        }

        return Mono.just(Boolean.TRUE);
    }

    public Mono<ExternalTransactionDTO> deposit(ExternalTransactionDTO newTransaction) {
        return repository.save(TransactionMapper.toEntity(newTransaction, TransactionType.DEPOSIT))
                .flatMap(savedTransaction -> {
                    CreateTransactionDTO transactionDTO = TransactionMapper.toDTO(newTransaction);
                    return accountService.deposit(transactionDTO)
                            .thenReturn(newTransaction);
                });
    }

}
