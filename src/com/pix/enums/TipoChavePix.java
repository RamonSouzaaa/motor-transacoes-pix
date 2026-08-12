package com.pix.enums;

public enum TipoChavePix {
    CPF {
        @Override
        public String toString(){
            return "Cpf";
        }
    },
    EMAIL {
        @Override
        public String toString(){
            return "E-mail";
        }
    },
    TELEFONE {
        @Override
        public String toString(){
            return "Telefone";
        }
    },
    ALEATORIA {
        @Override
        public String toString(){
            return "Chave Aleatória";
        }
    }
}