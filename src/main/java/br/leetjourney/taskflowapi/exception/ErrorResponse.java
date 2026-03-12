package br.leetjourney.taskflowapi.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)

public record ErrorResponse(
        boolean success,
        int status,
        String error,
        String message,
        String path,
        LocalDateTime timestamp,
        List<FieldError> errors
) {
    public record FieldError(
            String field,
            Object rejectedValue,
            String message
    ) {}

    // Factory method para erros simples
    public static ErrorResponse of(int status,
                                   String error,
                                   String message,
                                   String path) {
        return new ErrorResponse(
                false, status, error, message, path,
                LocalDateTime.now(), null);
    }

    // Factory method para erros de validação com lista de campos
    public static ErrorResponse ofValidation(int status,
                                             String path,
                                             List<FieldError> fieldErrors) {
        return new ErrorResponse(
                false, status, "Validation Failed",
                "One or more fields are invalid",
                path, LocalDateTime.now(), fieldErrors);
    }

}
