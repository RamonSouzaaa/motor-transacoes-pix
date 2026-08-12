package com.pix.enums;

public enum TipoPessoa {
    FISICA {
        @Override
        public String toString(){
            return "Pessoa física";
        }
    },
    JURIDICA {
        @Override
        public String toString(){
            return "Pessoa júridica";
        }
    }
}