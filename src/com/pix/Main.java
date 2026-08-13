package com.pix;

import com.pix.enums.TipoChavePix;
import com.pix.enums.TipoPessoa;
import com.pix.model.ChavePix;
import com.pix.model.Entidade;
import com.pix.service.TransacaoPIX;
import com.pix.service.ValidadorPadrao;

public class Main {
    public static void main(String[] args) throws Exception {
        Entidade entidadePessoa = new Entidade();
        entidadePessoa.definirNome("John Doe")
                      .definirChavePix(new ChavePix()
                                           .definirTipoChavePix(TipoChavePix.EMAIL)
                                           .definirChave("johndoe@email.com"))
                      .definirSaldo(1000)
                      .definirTipoPessoa(TipoPessoa.FISICA);
        
        Entidade entidadeEmpresa = new Entidade();
        entidadeEmpresa.definirNome("Wayne Enterprises")
                      .definirChavePix(new ChavePix()
                                           .definirTipoChavePix(TipoChavePix.EMAIL)
                                           .definirChave("wayneenterprises@email.com"))
                      .definirSaldo(10000)
                      .definirTipoPessoa(TipoPessoa.JURIDICA);
        
        System.out.println(entidadePessoa.toString());
        System.out.println("------------------------------\n");
        TransacaoPIX transacaoPix = new TransacaoPIX(new ValidadorPadrao());
        transacaoPix.processar(entidadeEmpresa, entidadePessoa, 3000);
        System.out.println(entidadePessoa.toString());
        System.out.println("------------------------------\n");
        System.out.println(entidadeEmpresa.toString());
    }
}
