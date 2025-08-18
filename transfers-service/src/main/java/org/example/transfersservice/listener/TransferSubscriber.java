package org.example.transfersservice.listener;

import lombok.RequiredArgsConstructor;
import org.example.transfersservice.dto.ExternalTransactionDTO;
import org.example.transfersservice.service.TransferService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class TransferSubscriber {

    private final TransferService transferService;

    @RabbitListener(queues = "${event.config.transfer-event.queueName}")
    public Mono<ExternalTransactionDTO> receiveExternalTransaction(ExternalTransactionDTO externalTransactionDTO) {
        return transferService.create(externalTransactionDTO);
    }
}
