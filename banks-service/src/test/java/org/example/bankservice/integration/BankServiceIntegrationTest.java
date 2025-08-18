package org.example.bankservice.integration;

import org.example.bankservice.dto.BankDTO;
import org.example.bankservice.model.Bank;
import org.example.bankservice.model.exception.ServiceException;
import org.example.bankservice.repository.IBankRepository;
import org.example.bankservice.service.BankService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.test.context.ActiveProfiles;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
class BankServiceIntegrationTest {

    @Autowired
    private BankService bankService;

    @Autowired
    private IBankRepository repository;

    @Autowired
    private DatabaseClient databaseClient;

    @BeforeEach
    void setUp() {
        databaseClient.sql("DELETE FROM banks").then().block();
    }

    @Test
    void getAllTest() {
        Bank bank1 = buildBank("001");
        Bank bank2 = buildBank("002");
        repository.save(bank1).block();
        repository.save(bank2).block();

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
    }

    @Test
    void getByCodeTest() {
        Bank bank1 = buildBank("001");
        repository.save(bank1).block();

        StepVerifier.create(bankService.getAll())
                .expectNextMatches(bankDTO -> {
                    assertNotNull(bankDTO);
                    assertEquals(bank1.getCode(), bankDTO.getCode());
                    assertEquals(bank1.getName(), bankDTO.getName());
                    assertEquals(bank1.getCountry(), bankDTO.getCountry());
                    return true;
                })
                .verifyComplete();
    }


    @Test
    void getByCodeWhenNotFoundTest() {
        String code = "999";

        StepVerifier.create(bankService.getByCode(code))
                .expectErrorMatches(throwable -> {
                    assertNotNull(throwable);
                    assertInstanceOf(ServiceException.class, throwable);
                    assertEquals(404, ((ServiceException) throwable).getStatusCode());
                    return true;
                })
                .verify();
    }

    @Test
    void createWhenSuccessTest() {
        String code = "001";
        BankDTO bankDTO = buildBankDTO(code);

        StepVerifier.create(bankService.create(bankDTO))
                .expectNextMatches(createdBank -> {
                    assertNotNull(createdBank);
                    assertEquals(bankDTO.getCode(), createdBank.getCode());
                    assertEquals(bankDTO.getName(), createdBank.getName());
                    assertEquals(bankDTO.getCountry(), createdBank.getCountry());
                    return true;
                })
                .verifyComplete();

        StepVerifier.create(bankService.getByCode(code))
                .expectNextMatches(queyBank -> {
                    assertNotNull(queyBank);
                    assertEquals(bankDTO.getCode(), queyBank.getCode());
                    assertEquals(bankDTO.getName(), queyBank.getName());
                    assertEquals(bankDTO.getCountry(), queyBank.getCountry());
                    return true;
                })
                .verifyComplete();
    }

    @Test
    void createWhenBankAlreadyExistsTest() {
        String code = "001";
        BankDTO bankDTO = buildBankDTO(code);
        Bank bank1 = buildBank(code);

        repository.save(bank1).block();

        StepVerifier.create(bankService.create(bankDTO))
                .expectErrorMatches(throwable -> {
                    assertNotNull(throwable);
                    assertInstanceOf(ServiceException.class, throwable);
                    assertEquals(400, ((ServiceException) throwable).getStatusCode());
                    return true;
                })
                .verify();
    }

    @Test
    void updateWhenSuccessTest() {
        String code = "001";
        Bank bank = buildBank(code);
        BankDTO bankDTO = buildBankDTO(code);

        repository.save(bank).block();

        StepVerifier.create(bankService.update(code, bankDTO))
                .expectNextMatches(updatedBank -> {
                    assertNotNull(updatedBank);
                    assertEquals(bank.getCode(), updatedBank.getCode());
                    assertEquals(bank.getName(), updatedBank.getName());
                    assertEquals(bank.getCountry(), updatedBank.getCountry());
                    return true;
                })
                .verifyComplete();

        StepVerifier.create(bankService.getByCode(code))
                .expectNextMatches(queyBank -> {
                    assertNotNull(queyBank);
                    assertEquals(bankDTO.getCode(), queyBank.getCode());
                    assertEquals(bankDTO.getName(), queyBank.getName());
                    assertEquals(bankDTO.getCountry(), queyBank.getCountry());
                    return true;
                })
                .verifyComplete();
    }

    @Test
    void updateWhenBankNotFoundTest() {
        String code = "001";
        BankDTO bankDTO = buildBankDTO(code);

        StepVerifier.create(bankService.update(code, bankDTO))
                .expectErrorMatches(throwable -> {
                    assertNotNull(throwable);
                    assertInstanceOf(ServiceException.class, throwable);
                    assertEquals(404, ((ServiceException) throwable).getStatusCode());
                    return true;
                })
                .verify();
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
