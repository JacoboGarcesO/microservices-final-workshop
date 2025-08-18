package org.example.bankservice.mapper;

import org.example.bankservice.dto.BankDTO;
import org.example.bankservice.model.Bank;

public class BankMapper {

    private BankMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static Bank toEntity(BankDTO bankDTO) {
        return Bank.builder()
                .name(bankDTO.getName())
                .code(bankDTO.getCode())
                .country(bankDTO.getCountry())
                .build();
    }

    public static BankDTO toDTO(Bank bank) {
        return BankDTO.builder()
                .id(bank.getId())
                .name(bank.getName())
                .code(bank.getCode())
                .country(bank.getCountry())
                .build();
    }

    public static void updateEntity(BankDTO bankDTO, Bank bank) {
        bank.setName(bankDTO.getName());
        bank.setCountry(bankDTO.getCountry());
    }
}
