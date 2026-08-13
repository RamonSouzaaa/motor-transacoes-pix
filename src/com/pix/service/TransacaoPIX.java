package com.pix.service;

import com.pix.model.Entidade;


public class TransacaoPIX {
    private final ValidadorTransacao validador;

    public TransacaoPIX(ValidadorTransacao validador) {
        this.validador = validador;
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

    private void transacionarComDesconto(Entidade entidadeOrigem,
                                         Entidade entidadeDestino,
                                         double valor,
                                         double valorComDesconto) {
        entidadeOrigem.saque(valorComDesconto);
        entidadeDestino.deposito(valor);
    }

    public void processar(Entidade entidadeOrigem, 
                             Entidade entidadeDestino, 
                             double valor) {
        this.validar(valor, 
                     entidadeOrigem.getSaldo());

        this.transacionar(entidadeOrigem, 
                          entidadeDestino,
                          valor);
    }

    public void processar(Entidade entidadeOrigem, 
                             Entidade entidadeDestino, 
                             double valor, 
                             double descontoCupom) {
        double valorComDesconto = (valor - descontoCupom);

        this.validar(valorComDesconto,
                     entidadeOrigem.getSaldo());

        this.transacionarComDesconto(entidadeOrigem, 
                                     entidadeDestino,
                                     valor,
                                     valorComDesconto);
    }
}
