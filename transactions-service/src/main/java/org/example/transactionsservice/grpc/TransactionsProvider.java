package org.example.transactionsservice.grpc;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.example.accountservice.grpc.Transaction;
import org.example.accountservice.grpc.TransactionRequest;
import org.example.accountservice.grpc.TransactionResponse;
import org.example.accountservice.grpc.TransactionServiceGrpc;
import org.example.transactionsservice.repository.ITransactionRepository;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class TransactionsProvider extends TransactionServiceGrpc.TransactionServiceImplBase{

    private final ITransactionRepository repository;

    @Override
    public void getTransactions(TransactionRequest request, StreamObserver<TransactionResponse> responseObserver) {
        repository.findAllByAccountId(request.getAccountId())
                .map(tx ->
                        Transaction.newBuilder()
                                .setId(tx.getId())
                                .setType(tx.getType())
                                .setAmount(tx.getAmount().toString())
                                .setDate(tx.getCreatedAt().toString())
                                .build())
                .collectList()
                .map(transactions ->
                        TransactionResponse.newBuilder().addAllTransactions(transactions).build())
                .subscribe(
                        response -> {
                            responseObserver.onNext(response);
                            responseObserver.onCompleted();
                        },
                        responseObserver::onError
                );
    }

}
