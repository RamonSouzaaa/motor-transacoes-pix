package com.pix.exception;

public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(String mensagem){
        super(mensagem);
    }
}
