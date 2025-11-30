package com.example.livroreceita.infra; // ou o pacote que vc usou

import com.example.livroreceita.dto.ErroDTO; // Importe o DTO que criamos
import com.example.livroreceita.exception.ReceitaDuplicadaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime; // Import da Data

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler( ReceitaDuplicadaException.class)
    public ResponseEntity<ErroDTO> tratarReceitaDuplicada(ReceitaDuplicadaException e) {

        ErroDTO erro = new ErroDTO(
                e.getMessage(),
                HttpStatus.CONFLICT.value(),
                LocalDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(erro);
    }
}