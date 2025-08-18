package org.example.accountservice.mapper;

import org.example.accountservice.dto.AccountDTO;
import org.example.accountservice.dto.BankDTO;
import org.example.accountservice.dto.CreateAccountDTO;
import org.example.accountservice.model.Account;

import java.time.LocalDateTime;

public class AccountMapper {

    private AccountMapper() {
        throw new IllegalStateException("Utility class");
    }


    public static Account toEntity(AccountDTO accountDTO) {
        return Account.builder()
                .number(accountDTO.getNumber())
                .type(accountDTO.getType())
                .holderName(accountDTO.getHolderName())
                .balance(accountDTO.getBalance())
                .build();
    }

    public static Account toEntity(CreateAccountDTO createAccountDTO, BankDTO bankDTO) {
        return Account.builder()
                .number(createAccountDTO.getNumber())
                .type(createAccountDTO.getType())
                .bankId(bankDTO.getId())
                .balance(createAccountDTO.getBalance())
                .holderName(createAccountDTO.getHolderName())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public static AccountDTO toDTO(Account account) {
        return AccountDTO.builder()
                .id(account.getId())
                .number(account.getNumber())
                .bankId(account.getBankId())
                .holderName(account.getHolderName())
                .type(account.getType())
                .balance(account.getBalance())
                .build();
    }

    public static void updateEntity(AccountDTO accountDTO, Account account) {
        account.setType(accountDTO.getType());
        account.setHolderName(accountDTO.getHolderName());
        account.setBalance(accountDTO.getBalance());
    }
}
