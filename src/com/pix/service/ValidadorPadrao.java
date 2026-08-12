package com.pix.service;

import com.pix.exception.SaldoInsuficienteException;

public class ValidadorPadrao implements ValidadorTransacao {

    @Override
    public void validar(double valor,
                        double saldoOrigem) {
        if(valor <= 0) throw new IllegalArgumentException("Valor inválido");
        
        if(valor > saldoOrigem) throw new SaldoInsuficienteException("Saldo insuficiente.");
    }
}
