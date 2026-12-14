package com.baozistore.exception;

import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonInclude;

/** Formato padrão de erro da API. "details" só aparece quando há campos inválidos. */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ErroResponse(
        OffsetDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<Campo> details) {

    public record Campo(String field, String message) {
    }

    public static ErroResponse de(HttpStatus status, String message, String path, List<Campo> details) {
        return new ErroResponse(OffsetDateTime.now().truncatedTo(ChronoUnit.SECONDS),
                status.value(), status.getReasonPhrase(), message, path, details);
    }
}
