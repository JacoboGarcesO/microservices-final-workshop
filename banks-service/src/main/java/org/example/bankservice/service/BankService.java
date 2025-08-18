package org.example.bankservice.service;


import lombok.RequiredArgsConstructor;
import org.example.bankservice.dto.BankDTO;
import org.example.bankservice.mapper.BankMapper;
import org.example.bankservice.model.Bank;
import org.example.bankservice.model.exception.ServiceException;
import org.example.bankservice.repository.IBankRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BankService {

    private final IBankRepository repository;

    private static final String BANK_NOT_FOUND_MESSAGE = "Bank not found.";
    private static final String BANK_ALREADY_EXISTS_MESSAGE = "Bank already exists.";

    public Flux<BankDTO> getAll() {
        return repository.findAll()
                .map(BankMapper::toDTO);
    }

    public Mono<BankDTO> getByCode(String code) {
        return repository.findByCode(code)
                .map(BankMapper::toDTO)
                .switchIfEmpty(Mono.error(new ServiceException(BANK_NOT_FOUND_MESSAGE, 404)));
    }

    public Mono<BankDTO> create(BankDTO bankDTO) {
        return repository.existsByCode(bankDTO.getCode())
                .flatMap(exists -> {
                    if (Boolean.TRUE.equals(exists)) {
                        return Mono.error(new ServiceException(BANK_ALREADY_EXISTS_MESSAGE, 400));
                    }

                    Bank newBank = BankMapper.toEntity(bankDTO);
                    newBank.setCreatedAt(LocalDateTime.now());
                    return repository.save(newBank)
                            .map(BankMapper::toDTO);
                });
    }

    public Mono<BankDTO> update(String code, BankDTO bankDTO) {
        return repository.findByCode(code)
                .switchIfEmpty(Mono.error(new ServiceException(BANK_NOT_FOUND_MESSAGE, 404)))
                .flatMap(existing -> {
                    BankMapper.updateEntity(bankDTO, existing);
                    return repository.save(existing)
                            .map(BankMapper::toDTO);
                });
    }

}
