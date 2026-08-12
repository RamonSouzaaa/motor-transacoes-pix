package com.pix.service;

public interface ValidadorTransacao {
    void validar(double valor,
                 double saldoOrigem);
}
