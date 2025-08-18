package org.example.transfersservice.listener;

import lombok.RequiredArgsConstructor;
import org.example.transfersservice.dto.ExternalTransactionDTO;
import org.example.transfersservice.service.TransactionService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class TransferSubscriber {

    private final TransactionService transactionService;

    @RabbitListener(queues = "${event.config.transfer-event.queueName}")
    public Mono<Void> receiveExternalTransaction(ExternalTransactionDTO externalTransactionDTO) {
        return transactionService.deposit(externalTransactionDTO)
                .then();
    }
}
