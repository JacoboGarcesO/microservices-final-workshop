package org.example.bankservice.controller;

import org.example.bankservice.controller.exception.GlobalExceptionHandler;
import org.example.bankservice.dto.BankDTO;
import org.example.bankservice.dto.ErrorDTO;
import org.example.bankservice.model.exception.ServiceException;
import org.example.bankservice.service.BankService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.stereotype.Service;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BankControllerTest {

    @InjectMocks
    private BankController bankController;
    @Mock
    private BankService bankService;

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        webTestClient = WebTestClient
                .bindToController(bankController)
                .controllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void testGetAllBanks() {
        BankDTO bank1 = buildBankDTO("001");
        BankDTO bank2 = buildBankDTO("002");

        when(bankService.getAll())
                .thenReturn(Flux.just(bank1, bank2));

        webTestClient.get()
                .uri("/api/v1/bank")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(BankDTO.class)
                .value(banks -> {
                    assertEquals(2, banks.size());
                    assertEquals(bank1.getCode(), banks.get(0).getCode());
                    assertEquals(bank2.getCode(), banks.get(1).getCode());
                });

        verify(bankService).getAll();
    }

    @Test
    void testGetByCode() {
        String code = "001";
        BankDTO bank1 = buildBankDTO(code);

        when(bankService.getByCode(anyString()))
                .thenReturn(Mono.just(bank1));

        webTestClient.get()
                .uri("/api/v1/bank/" + code)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(BankDTO.class)
                .value(queryBank -> {
                    assertEquals(bank1.getCode(), queryBank.getCode());
                    assertEquals(bank1.getName(), queryBank.getName());
                    assertEquals(bank1.getCountry(), queryBank.getCountry());
                });

        verify(bankService).getByCode(anyString());
    }

    @Test
    void testGetByCodeWhenNotFound() {
        String code = "001";

        ServiceException serviceException = new ServiceException("Bank not found", 404);
        when(bankService.getByCode(anyString()))
                .thenReturn(Mono.error(serviceException));

        webTestClient.get()
                .uri("/api/v1/bank/" + code)
                .exchange()
                .expectStatus()
                .isNotFound()
                .expectBody(ErrorDTO.class)
                .value(errorDTO -> {
                    assertEquals(404, errorDTO.getStatus());
                });

        verify(bankService).getByCode(anyString());
    }

    @Test
    void testGetByCodeWhenInternalServerError() {
        String code = "001";

        RuntimeException exception = new RuntimeException("Internal Server Error");
        when(bankService.getByCode(anyString()))
                .thenReturn(Mono.error(exception));

        webTestClient.get()
                .uri("/api/v1/bank/" + code)
                .exchange()
                .expectStatus()
                .is5xxServerError()
                .expectBody(ErrorDTO.class)
                .value(errorDTO -> {
                    assertEquals(500, errorDTO.getStatus());
                });

        verify(bankService).getByCode(anyString());
    }

    @Test
    void testCreate() {
        String code = "001";
        BankDTO bank1 = buildBankDTO(code);

        when(bankService.create(any(BankDTO.class)))
                .thenReturn(Mono.just(bank1));

        webTestClient.post()
                .uri("/api/v1/bank")
                .body(Mono.just(bank1), BankDTO.class)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(BankDTO.class)
                .value(queryBank -> {
                    assertEquals(bank1.getCode(), queryBank.getCode());
                    assertEquals(bank1.getName(), queryBank.getName());
                    assertEquals(bank1.getCountry(), queryBank.getCountry());
                });

        verify(bankService).create(any(BankDTO.class));
    }

    @Test
    void testUpdate() {
        String code = "001";
        BankDTO bank1 = buildBankDTO(code);

        when(bankService.update(anyString(), any(BankDTO.class)))
                .thenReturn(Mono.just(bank1));

        webTestClient.put()
                .uri("/api/v1/bank/" + code)
                .body(Mono.just(bank1), BankDTO.class)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(BankDTO.class)
                .value(queryBank -> {
                    assertEquals(bank1.getCode(), queryBank.getCode());
                    assertEquals(bank1.getName(), queryBank.getName());
                    assertEquals(bank1.getCountry(), queryBank.getCountry());
                });

        verify(bankService).update(anyString(), any(BankDTO.class));
    }

    private BankDTO buildBankDTO(String code) {
        BankDTO bank = new BankDTO();
        bank.setCode(code);
        bank.setCountry("Colombia");
        bank.setName("Bank " + code);
        return bank;
    }


}
