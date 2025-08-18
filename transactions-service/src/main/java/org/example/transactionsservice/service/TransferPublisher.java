package org.example.transactionsservice.service;

import lombok.RequiredArgsConstructor;
import org.example.transactionsservice.dto.ExternalTransactionDTO;
import org.example.transactionsservice.service.config.TransferEventProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class TransferPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final TransferEventProperties eventProperties;

    public Mono<Void> publishTransferEvent(ExternalTransactionDTO transactionDTO) {
        rabbitTemplate.convertAndSend(eventProperties.getExchangeName(), eventProperties.getRoutingKey(), transactionDTO);
        return Mono.empty();
    }
}
