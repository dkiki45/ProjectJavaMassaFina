# Projeto Massa Fina (POO)

Este repositório contém o projeto final da disciplina de Programação Orientada a Objetos (Trabalho RA2/RA3), desenvolvido para gerenciar o pipeline de pedidos, fabricação e entrega de uma fábrica de massas.

## Sobre o Projeto
O sistema simula o ciclo de vida de produção de uma fábrica ao longo de várias semanas através de um pipeline dinâmico. O projeto aplica de forma rigorosa conceitos avançados de POO, como:
* Herança e Polimorfismo.
* Encapsulamento de dados.
* Manipulação de exceções customizadas (`throws` e `throw`).
* Leitura e Gravação de Objetos Persistentes (Binário, CSV e TXT).
* Interface Gráfica com Java Swing.

## Estrutura da Aplicação
A aplicação é dividida em dois executáveis principais:
1. **Programa 1 (P1):** Responsável por ler as bases de dados primárias e serializar os objetos persistentes em um arquivo `.dat`.
2. **Programa 2 (P2):** Uma GUI (Interface Gráfica) que atua como o painel de controle da fábrica. O P2 desserializa os dados do P1, processa as regras de negócio de limite de produção e exibe as atividades de recepção, fabricação e entrega simultâneas.

## Como executar (macOS / Linux / Windows)

Para rodar o projeto, abra o terminal na pasta raiz do repositório (`MassaFinaProjeto`) e execute os comandos abaixo.

**Passo 1: Compilar os arquivos Java**
```bash
javac -cp src src/app/*.java src/telas/*.java src/model/*.java

Passo 2: Rodar o Programa 1 (Gerar banco de dados)
java -cp src app.P1

Passo 3: Rodar o Programa 2 (Abrir a Interface Gráfica)
java -cp src app.P2
