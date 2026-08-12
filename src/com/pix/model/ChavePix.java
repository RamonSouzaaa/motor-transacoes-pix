package com.pix.model;

import com.pix.enums.TipoChavePix;

public class ChavePix {
    private TipoChavePix tipoChavePix;
    private String chave;

    public TipoChavePix getTipoChave(){
        return this.tipoChavePix;
    }

    public String getChave(){
        return this.chave;
    }

    public ChavePix definirTipoChavePix(TipoChavePix tipoChavePix){
        this.tipoChavePix = tipoChavePix;
        return this;
    }
    
    public ChavePix definirChave(String chave) {
        this.chave = chave;
        return this;
    }
}
