package org.example.accountservice.service;


import lombok.RequiredArgsConstructor;
import org.example.accountservice.dto.AccountDTO;
import org.example.accountservice.dto.AmountDTO;
import org.example.accountservice.dto.CreateAccountDTO;
import org.example.accountservice.dto.GetTransactionDTO;
import org.example.accountservice.grcp.TransactionsConsumer;
import org.example.accountservice.mapper.AccountMapper;
import org.example.accountservice.model.exception.ServiceException;
import org.example.accountservice.repository.IAccountRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final IAccountRepository repository;
    private final BankService bankService;
    private final TransactionsConsumer transactionsConsumer;

    private static final String ACCOUNT_NOT_FOUND_MESSAGE = "Account not found %s.";
    private static final String ACCOUNT_ALREADY_EXISTS_MESSAGE = "Account number already exists to the bank request.";

    public Flux<AccountDTO> getAll() {
        return repository.findAll()
                .map(AccountMapper::toDTO);
    }

    public Mono<AccountDTO> getByNumber(String number) {
        return repository.findByNumber(number)
                .map(AccountMapper::toDTO)
                .switchIfEmpty(Mono.error(new ServiceException(String.format(ACCOUNT_NOT_FOUND_MESSAGE, number), 404)));
    }

    public Flux<GetTransactionDTO> getMovements(String number) {
        return repository.findByNumber(number)
                .flatMapMany(account ->
                        transactionsConsumer.getMovements(account.getId()))
                .switchIfEmpty(Mono.error(new ServiceException(String.format(ACCOUNT_NOT_FOUND_MESSAGE, number), 404)));
    }

    public Mono<AccountDTO> create(CreateAccountDTO newAccountDTO) {
        return bankService.getBank(newAccountDTO.getBankCode())
                .flatMap(bank ->
                        repository.findByNumberAndBankId(newAccountDTO.getNumber(), bank.getId())
                                .flatMap(existsAccount ->
                                        Mono.<AccountDTO>error(new ServiceException(ACCOUNT_ALREADY_EXISTS_MESSAGE, 400)))
                                .switchIfEmpty(
                                        repository.save(AccountMapper.toEntity(newAccountDTO, bank))
                                            .map(AccountMapper::toDTO)
                                )
                );
    }

    public Mono<AccountDTO> update(String number, AccountDTO accountDTO) {
        return repository.findByNumber(number)
                .flatMap(existing -> {
                    AccountMapper.updateEntity(accountDTO, existing);
                    return repository.save(existing)
                            .map(AccountMapper::toDTO);
                })
                .switchIfEmpty(Mono.error(new ServiceException(String.format(ACCOUNT_NOT_FOUND_MESSAGE, number), 404)));
    }

    public Mono<AccountDTO> deposit(String number, AmountDTO amountDTO) {
        return repository.findByNumber(number)
                .flatMap(existing -> {
                    existing.setBalance(existing.getBalance().add(amountDTO.getAmount()));
                    return repository.save(existing)
                            .map(AccountMapper::toDTO);
                })
                .switchIfEmpty(Mono.error(new ServiceException(String.format(ACCOUNT_NOT_FOUND_MESSAGE, number), 404)));
    }

    public Mono<AccountDTO> withdraw(String number, AmountDTO amountDTO) {
        return  repository.findByNumber(number)
                .flatMap(existing -> {
                    existing.setBalance(existing.getBalance().subtract(amountDTO.getAmount()));
                    return repository.save(existing)
                            .map(AccountMapper::toDTO);
                })
                .switchIfEmpty(Mono.error(new ServiceException(String.format(ACCOUNT_NOT_FOUND_MESSAGE, number), 404)));
    }

}
