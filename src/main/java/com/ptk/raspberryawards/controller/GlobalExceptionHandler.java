package com.ptk.raspberryawards.controller;

import com.ptk.raspberryawards.domain.dto.ErrorResponseRestDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseRestDTO> handleNotFound(NoResourceFoundException ex) {
        log.warn("Recurso não encontrado: {}", ex.getMessage());

        var response = new ErrorResponseRestDTO(
                HttpStatus.NOT_FOUND.value(),
                "Recurso não encontrado."
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponseRestDTO> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
        log.warn("Método não suportado: {}", ex.getMessage());

        var response = new ErrorResponseRestDTO(
                HttpStatus.METHOD_NOT_ALLOWED.value(),
                "Método HTTP não suportado para este recurso."
        );

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseRestDTO> handleUnexpectedException(Exception ex) {
        log.error("Erro inesperado: {}", ex.getMessage(), ex);

        var response = new ErrorResponseRestDTO(

                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno do servidor. Tente novamente mais tarde."
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}