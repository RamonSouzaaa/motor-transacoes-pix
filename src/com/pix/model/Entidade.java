package com.pix.model;

import com.pix.enums.TipoPessoa;

public class Entidade {
    private String nome;
    private TipoPessoa tipoPessoa;
    private ChavePix chavePix;
    private double saldo;

    public String getNome() {
        return this.nome;
    }

    public TipoPessoa getTipoPessoa() {
        return this.tipoPessoa;
    }

    public ChavePix getChavePix() {
        return this.chavePix;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public Entidade definirNome(String nome) {
        this.nome = nome;
        return this;
    }

    public Entidade definirTipoPessoa(TipoPessoa tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
        return this;
    }

    public Entidade definirChavePix(ChavePix chavePix) {
        this.chavePix = chavePix;
        return this;
    }

    public Entidade definirSaldo(double saldo) {
        this.saldo = saldo;
        return this;
    }

    public void deposito(double valor) {
        this.saldo += valor;
    }

    public void saque(double valor) {
        this.saldo -= valor;
    }

    @Override
    public String toString(){
        return "Nome: " + this.nome + "\n" +
               "Tipo: " + this.tipoPessoa + "\n" +
               "Chave PIX: " + this.chavePix.getChave() + "\n" +
               "Saldo: " + this.getSaldo();
    }
}