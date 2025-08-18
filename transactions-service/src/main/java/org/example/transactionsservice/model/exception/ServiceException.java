package org.example.transactionsservice.model.exception;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ServiceException extends RuntimeException {

    private int statusCode;

    @JsonCreator
    public ServiceException(
            @JsonProperty("message") String message,
            @JsonProperty("status") int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
}
