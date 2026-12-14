package com.baozistore.exception;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Converte exceções no JSON de erro da API. Estende ResponseEntityExceptionHandler
 * para que erros do próprio Spring (rota inexistente, método não permitido etc.)
 * mantenham o status correto em vez de virarem 500.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> naoEncontrado(RecursoNaoEncontradoException ex, HttpServletRequest request) {
        return resposta(HttpStatus.NOT_FOUND, ex.getMessage(), request.getRequestURI());
    }

    @ExceptionHandler(ConflitoException.class)
    public ResponseEntity<ErroResponse> conflito(ConflitoException ex, HttpServletRequest request) {
        return resposta(HttpStatus.CONFLICT, ex.getMessage(), request.getRequestURI());
    }

    /** Falhas inesperadas: a stack trace vai para o log, nunca para o consumidor. */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> inesperado(Exception ex, HttpServletRequest request) {
        log.error("Erro inesperado em {} {}", request.getMethod(), request.getRequestURI(), ex);
        return resposta(HttpStatus.INTERNAL_SERVER_ERROR, "Ocorreu um erro interno.", request.getRequestURI());
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<ErroResponse.Campo> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> new ErroResponse.Campo(erro.getField(), erro.getDefaultMessage()))
                .toList();
        String message = campos.size() == 1 ? campos.get(0).message() : "Há campos inválidos na requisição.";
        ErroResponse corpo = ErroResponse.de(HttpStatus.BAD_REQUEST, message, caminho(request), campos);
        return new ResponseEntity<>(corpo, headers, status);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ErroResponse corpo = ErroResponse.de(HttpStatus.BAD_REQUEST,
                "Corpo da requisição ausente, mal formado ou com tipo de dado inválido.", caminho(request), null);
        return new ResponseEntity<>(corpo, headers, status);
    }

    /** Demais erros tratados pelo Spring. */
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
            HttpStatusCode statusCode, WebRequest request) {
        HttpStatus status = HttpStatus.valueOf(statusCode.value());
        String message = switch (status) {
            case BAD_REQUEST -> "Requisição inválida.";
            case NOT_FOUND -> "Rota não encontrada.";
            case METHOD_NOT_ALLOWED -> "Método HTTP não permitido para esta rota.";
            case UNSUPPORTED_MEDIA_TYPE -> "Envie o corpo como application/json.";
            default -> status.getReasonPhrase();
        };
        return new ResponseEntity<>(ErroResponse.de(status, message, caminho(request), null), headers, status);
    }

    private ResponseEntity<ErroResponse> resposta(HttpStatus status, String message, String path) {
        return ResponseEntity.status(status).body(ErroResponse.de(status, message, path, null));
    }

    private String caminho(WebRequest request) {
        return ((ServletWebRequest) request).getRequest().getRequestURI();
    }
}
