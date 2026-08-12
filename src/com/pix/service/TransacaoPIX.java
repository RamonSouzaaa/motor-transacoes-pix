package com.pix.service;

import com.pix.model.Entidade;


public class TransacaoPIX {
    private final ValidadorTransacao validador;

    public TransacaoPIX() {
        this.validador = new ValidadorPadrao();
    }

    private void validar(double valor, double saldo) {
        this.validador.validar(valor, saldo);
    }

    private void transacionar(Entidade entidadeOrigem,
                              Entidade entidadeDestino,
                              double valor) {
        entidadeOrigem.saque(valor);
        entidadeDestino.deposito(valor);
    }
    
    public boolean processar(Entidade entidadeOrigem, 
                             Entidade entidadeDestino, 
                             double valor) {
        this.validar(valor, 
                     entidadeOrigem.getSaldo());

        this.transacionar(entidadeOrigem, 
                          entidadeDestino,
                          valor);
        return true;
    }

    public boolean processar(Entidade entidadeOrigem, 
                             Entidade entidadeDestino, 
                             double valor, 
                             double descontoCupom) {
        
        double valorComDesconto = valor - ((descontoCupom / 100) * valor);
        this.processar(entidadeOrigem, 
                       entidadeDestino,
                       valorComDesconto);
        return true;
    }
}
