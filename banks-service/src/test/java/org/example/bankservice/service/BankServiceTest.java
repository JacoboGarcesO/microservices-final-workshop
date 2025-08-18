package org.example.bankservice.service;

import org.example.bankservice.dto.BankDTO;
import org.example.bankservice.model.Bank;
import org.example.bankservice.model.exception.ServiceException;
import org.example.bankservice.repository.IBankRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BankServiceTest {

    @InjectMocks
    private BankService bankService;

    @Mock
    private IBankRepository bankRepository;

    @Test
    void getAllWhenOkTest() {
        Bank bank1 = buildBank("001");
        Bank bank2 = buildBank("002");

        when(bankRepository.findAll())
                .thenReturn(Flux.just(bank1, bank2));

        StepVerifier.create(bankService.getAll())
                .expectNextMatches(bankDTO -> {
                    assertNotNull(bankDTO);
                    assertEquals(bank1.getCode(), bankDTO.getCode());
                    assertEquals(bank1.getName(), bankDTO.getName());
                    assertEquals(bank1.getCountry(), bankDTO.getCountry());
                    return true;
                })
                .expectNextMatches(bankDTO -> {
                    assertNotNull(bankDTO);
                    assertEquals(bank2.getCode(), bankDTO.getCode());
                    assertEquals(bank2.getName(), bankDTO.getName());
                    assertEquals(bank2.getCountry(), bankDTO.getCountry());
                    return true;
                })
                .verifyComplete();

        verify(bankRepository).findAll();
    }

    @Test
    void getByCodeWhenOkTest() {
        String code = "001";
        Bank bank1 = buildBank(code);

        when(bankRepository.findByCode(code))
                .thenReturn(Mono.just(bank1));

        StepVerifier.create(bankService.getByCode(code))
                .expectNextMatches(bankDTO -> {
                    assertNotNull(bankDTO);
                    assertEquals(bank1.getCode(), bankDTO.getCode());
                    assertEquals(bank1.getName(), bankDTO.getName());
                    assertEquals(bank1.getCountry(), bankDTO.getCountry());
                    return true;
                })
                .verifyComplete();

        verify(bankRepository).findByCode(code);
    }

    @Test
    void getByCodeWhenNotFoundTest() {
        String code = "999";
        when(bankRepository.findByCode(code))
                .thenReturn(Mono.empty());

        StepVerifier.create(bankService.getByCode(code))
                .expectErrorMatches(throwable -> {
                    assertNotNull(throwable);
                    assertInstanceOf(ServiceException.class, throwable);
                    assertEquals(404, ((ServiceException) throwable).getStatusCode());
                    return true;
                })
                .verify();

        verify(bankRepository).findByCode(code);
    }

    @Test
    void createWhenSuccessTest() {
        String code = "001";
        Bank newBank = buildBank(code);
        BankDTO bankDTO = buildBankDTO(code);

        when(bankRepository.existsByCode(code))
                .thenReturn(Mono.just(false));
        when(bankRepository.save(any(Bank.class)))
                .thenReturn(Mono.just(newBank));

        StepVerifier.create(bankService.create(bankDTO))
                .expectNextMatches(createdBank -> {
                    assertNotNull(createdBank);
                    assertEquals(newBank.getCode(), createdBank.getCode());
                    assertEquals(newBank.getName(), createdBank.getName());
                    assertEquals(newBank.getCountry(), createdBank.getCountry());
                    return true;
                })
                .verifyComplete();

        verify(bankRepository).existsByCode(code);
        verify(bankRepository).save(any(Bank.class));
    }

    @Test
    void createWhenBankAlreadyExistsTest() {
        String code = "001";
        BankDTO bankDTO = buildBankDTO(code);

        when(bankRepository.existsByCode(code))
                .thenReturn(Mono.just(true));

        StepVerifier.create(bankService.create(bankDTO))
                .expectErrorMatches(throwable -> {
                    assertNotNull(throwable);
                    assertInstanceOf(ServiceException.class, throwable);
                    assertEquals(400, ((ServiceException) throwable).getStatusCode());
                    return true;
                })
                .verify();

        verify(bankRepository).existsByCode(code);
        verify(bankRepository, never()).save(any(Bank.class));
    }

    @Test
    void updateWhenSuccessTest() {
        String code = "001";
        Bank bank = buildBank(code);
        BankDTO bankDTO = buildBankDTO(code);

        when(bankRepository.findByCode(code))
                .thenReturn(Mono.just(bank));
        when(bankRepository.save(any(Bank.class)))
                .thenReturn(Mono.just(bank));

        StepVerifier.create(bankService.update(code, bankDTO))
                .expectNextMatches(updatedBank -> {
                    assertNotNull(updatedBank);
                    assertEquals(bank.getCode(), updatedBank.getCode());
                    assertEquals(bank.getName(), updatedBank.getName());
                    assertEquals(bank.getCountry(), updatedBank.getCountry());
                    return true;
                })
                .verifyComplete();

        verify(bankRepository).findByCode(code);
        verify(bankRepository).save(any(Bank.class));
    }

    @Test
    void updateWhenBankNotFoundTest() {
        String code = "001";
        BankDTO bankDTO = buildBankDTO(code);

        when(bankRepository.findByCode(code))
                .thenReturn(Mono.empty());

        StepVerifier.create(bankService.update(code, bankDTO))
                .expectErrorMatches(throwable -> {
                    assertNotNull(throwable);
                    assertInstanceOf(ServiceException.class, throwable);
                    assertEquals(404, ((ServiceException) throwable).getStatusCode());
                    return true;
                })
                .verify();

        verify(bankRepository).findByCode(code);
        verify(bankRepository, never()).save(any(Bank.class));
    }

    private Bank buildBank(String code) {
        Bank bank = new Bank();
        bank.setCode(code);
        bank.setCountry("Colombia");
        bank.setName("Bank " + code);
        bank.setCreatedAt(LocalDateTime.now());
        return bank;
    }

    private BankDTO buildBankDTO(String code) {
        BankDTO bank = new BankDTO();
        bank.setCode(code);
        bank.setCountry("Colombia");
        bank.setName("Bank " + code);
        return bank;
    }
}