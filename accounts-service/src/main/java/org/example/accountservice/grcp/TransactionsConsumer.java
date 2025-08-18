package org.example.accountservice.grcp;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.example.accountservice.dto.GetTransactionDTO;
import org.example.accountservice.grpc.TransactionRequest;
import org.example.accountservice.grpc.TransactionResponse;
import org.example.accountservice.grpc.TransactionServiceGrpc;
import org.example.accountservice.model.exception.ServiceException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class TransactionsConsumer {

    private final ManagedChannel channel;

    private final TransactionServiceGrpc.TransactionServiceBlockingStub stub;

    public TransactionsConsumer( @Value("${services.config.transaction-service.host}") String grpcHost,
                                 @Value("${services.config.transaction-service.port}") Integer grpcPort) {
        this.channel = ManagedChannelBuilder.forAddress(grpcHost, grpcPort)
                .usePlaintext()
                .build();
        this.stub = TransactionServiceGrpc.newBlockingStub(channel);
    }

    public Flux<GetTransactionDTO> getMovements(Long accountId) {
        TransactionRequest request = TransactionRequest.newBuilder()
                .setAccountId(accountId)
                .build();

        return Flux.defer(() -> {
            try {
                TransactionResponse response = stub.getTransactions(request);

                return Flux.fromIterable(response.getTransactionsList())
                        .map(transaction ->
                                GetTransactionDTO.builder()
                                        .id(transaction.getId())
                                        .type(transaction.getType())
                                        .amount(new BigDecimal(transaction.getAmount()))
                                        .date(LocalDateTime.parse(transaction.getDate()))
                                        .build()
                        );
            } catch (io.grpc.StatusRuntimeException ex) {
                return Flux.error(new ServiceException("Error al obtener movimientos: " + ex.getStatus().getDescription(), 500));
            }
        });
    }

}
