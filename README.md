# 🏦 Motor de Transações PIX - Desafio de POO & Resiliência

Este repositório contém um projeto prático desenvolvido para simular o ecossistema de transferências do Banco Central (PIX). O objetivo principal foi consolidar conceitos avançados de **Orientação a Objetos (POO)** e explorar mecanismos modernos de **Tratamento de Erros e Exceções** na linguagem Java.

---

## 🎯 Conceitos Estudados e Aplicados

Nesta arquitetura, o código foi blindado e estruturado utilizando os seguintes padrões:

*   **Custom Exceptions (`RuntimeException`):** Criação de uma exceção personalizada (`SaldoInsuficienteException`) utilizando o repasse de mensagens para a superclasse via `super(mensagem)`, garantindo um fluxo de erro controlado e limpo.
*   **Method Chaining (API Fluida):** Modelagem da classe `ChavePix` permitindo o encadeamento de métodos através do retorno do próprio objeto (`return this`), melhorando drasticamente a legibilidade da criação de dados.
*   **Method Overloading (Sobrecarga de Métodos):** Implementação de variações do método `processar` na classe `TransacaoPIX`, permitindo que o sistema processe transferências tradicionais ou calcule regras de cupons promocionais dinamicamente.
*   **Programação Voltada para Interfaces & Dynamic Binding:** Isolamento da lógica de validação através da interface `ValidadorTransacao`. A JVM decide em tempo de execução (*runtime*) qual implementação utilizar, aplicando o polimorfismo em sua essência.
* **Tipagem Segura com múltiplos Enums:** Uso do enum TipoChavePix para restringir os tipos de chaves aceitos pelo sistema, eliminando bugs de digitação (strings mágicas).

---

## 📂 Estrutura de Pacotes

O projeto segue a estrutura padrão de separação por responsabilidades em Java Puro (Sem ferramentas de build adicionais):

```text
src/
└── com/
    └── pix/
        ├── Main.java                # Orquestrador e executor dos cenários de teste
        ├── exception/
        │   └── SaldoInsuficienteException.java # Exceção customizada de negócio
        ├── model/
        │   └── ChavePix.java        # Modelo fluído de dados do recebedor
        └── service/
            ├── ValidadorTransacao.java # Interface/Contrato de validação
            ├── ValidadorPadrao.java    # Implementação das regras do Banco Central
            └── TransacaoPIX.java       # Processador de transferências sobrecarregado
```

---

## 🛠️ Como o Sistema Funciona

1.  **Segurança em Primeiro Lugar:** Toda transação passa obrigatoriamente por um contrato de validação. Valores negativos disparam um `IllegalArgumentException` nativo, enquanto valores acima do saldo disponível disparam a nossa `SaldoInsuficienteException`.
2.  **API Fluida para o Usuário:** A configuração de uma chave Pix é feita de forma sequencial e elegante em uma única linha no arquivo principal.
3.  **Flexibilidade de Processamento:** Graças à sobrecarga de métodos, o motor sabe lidar com o fluxo se o usuário possuir ou não um abatimento de valor no momento do envio.