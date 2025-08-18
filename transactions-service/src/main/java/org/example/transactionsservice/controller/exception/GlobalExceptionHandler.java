package org.example.transactionsservice.controller.exception;

import org.example.transactionsservice.dto.ErrorDTO;
import org.example.transactionsservice.model.exception.ServiceException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<ErrorDTO> handleServiceException(ServiceException ex) {
        return ResponseEntity
                .status(ex.getStatusCode())
                .body(ErrorDTO.builder()
                        .message(ex.getMessage())
                        .status(ex.getStatusCode())
                        .build()
                );
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorDTO> handleGeneric(RuntimeException ex) {
        return ResponseEntity
                .status(500)
                .body(ErrorDTO.builder()
                        .message(ex.getMessage())
                        .status(500)
                        .build()
                );
    }
}
