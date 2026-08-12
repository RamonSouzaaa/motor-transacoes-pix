# 🏦 Motor de Transações PIX - Desafio de POO & Resiliência

Este repositório contém um projeto prático desenvolvido para simular o ecossistema de transferências do Banco Central (PIX). O objetivo principal foi consolidar conceitos avançados de **Orientação a Objetos (POO)** — com forte foco em modelagem de domínio e composição — além de explorar mecanismos de **Tratamento de Erros e Exceções** no Java moderno.

---

## 🎯 Conceitos Estudados e Aplicados

Nesta arquitetura, o código foi blindado e estruturado utilizando os seguintes padrões:

*   **Composição sobre Herança:** Modelagem do domínio bancário onde uma `Entidade` (cliente) possui encapsulada uma `ChavePix`, separando quem realiza a transação do identificador do recebedor.
*   **Tipagem Segura com múltiplos Enums:** Uso dos enums `TipoChavePix` (restringindo chaves a CPF, EMAIL, etc.) e `TipoPessoa` (limitando o cliente a Pessoa FISICA ou JURIDICA), eliminando falhas por digitação incorreta (*strings mágicas*).
*   **Custom Exceptions (`RuntimeException`):** Criação de uma exceção personalizada (`SaldoInsuficienteException`) utilizando o repasse de mensagens para a superclasse via `super(mensagem)`, garantindo um fluxo de erro controlado para regras de negócio.
*   **Method Chaining (API Fluida):** Modelagem da classe `ChavePix` permitindo o encadeamento de métodos através do retorno do próprio objeto (`return this`), melhorando drasticamente a legibilidade na criação de dados.
*   **Method Overloading (Sobrecarga de Métodos):** Implementação de variações do método `processar` na classe `TransacaoPIX`, permitindo que o sistema processe transferências tradicionais ou calcule regras de cupons promocionais dinamicamente.
*   **Programação Voltada para Interfaces & Dynamic Binding:** Isolamento da lógica de validação através da interface `ValidadorTransacao`. A JVM decide em tempo de execução (*runtime*) qual implementação utilizar, aplicando o polimorfismo em sua essência.

---

## 📂 Estrutura de Pacotes

O projeto segue a estrutura padrão de separação por responsabilidades em Java Puro (Sem ferramentas de build adicionais), isolando as tipagens estáticas em um pacote exclusivo:

```text
src/
└── com/
    └── pix/
        ├── Main.java                # Orquestrador e executor dos cenários de teste
        │
        ├── enums/
        │   ├── TipoChavePix.java    # Enum com os tipos válidos de chaves PIX
        │   └── TipoPessoa.java      # Enum diferenciando Pessoa Física (CPF) de Jurídica (CNPJ)
        │
        ├── exception/
        │   └── SaldoInsuficienteException.java # Exceção customizada para regras de negócio
        │
        ├── model/
        │   ├── Entidade.java        # Classe do cliente do banco (Dono da conta e saldo)
        │   └── ChavePix.java        # Modelo fluído de dados do recebedor
        │
        └── service/
            ├── ValidadorTransacao.java # Interface/Contrato de validação
            ├── ValidadorPadrao.java    # Implementação das regras de saldo do Banco Central
            └── TransacaoPIX.java       # Processador de transferências sobrecarregado
```

---

## 🛠️ Como o Sistema Funciona

1.  **Modelagem Bancária Real:** O sistema não lida com chaves soltas no espaço. Uma `Entidade` possui `nome`, `TipoPessoa`, `saldo` e uma `ChavePix` acoplada por composição.
2.  **Segurança e Validação Rígida:** Toda transação passa obrigatoriamente por um contrato de validação. Valores negativos disparam um `IllegalArgumentException` nativo, enquanto valores acima do saldo disponível da `Entidade` de origem disparam a nossa `SaldoInsuficienteException`.
3.  **API Fluida para o Usuário:** A configuração de uma chave Pix é feita de forma sequencial e elegante em uma única linha no arquivo principal.
4.  **Flexibilidade de Processamento:** Graças à sobrecarga de métodos, o motor sabe lidar com o fluxo se o usuário possuir ou não um abatimento de valor por cupom antes de debitar o saldo da entidade de origem.