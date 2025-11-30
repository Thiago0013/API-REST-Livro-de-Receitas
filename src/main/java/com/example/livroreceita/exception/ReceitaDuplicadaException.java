package com.example.livroreceita.exception;

public class ReceitaDuplicadaException extends RuntimeException {

    public ReceitaDuplicadaException(String mensagem) {
        super(mensagem);
    }
}