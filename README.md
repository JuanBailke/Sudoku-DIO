# Jogo de Sudoku - Projeto Santander 2025 | Back-End com Java

Este projeto é uma implementação de um jogo de Sudoku desenvolvido como parte do curso **Santander 2025 - Back-End com Java** da [Digital Innovation One (DIO)](https://web.dio.me/track/santander-2025-java-back-end).

A versão original fornecida pelo curso foi significativamente aprimorada para incluir geração dinâmica de tabuleiros e níveis de dificuldade, proporcionando uma experiência de jogo mais rica e com maior rejogabilidade.

## Funcionalidades da Base Original (Curso DIO)

A base do projeto consistia em um jogo de Sudoku funcional com as seguintes características:

- **Duas Interfaces:** Uma versão para ser jogada via console (texto) e outra com interface gráfica utilizando Java Swing.
- **Tabuleiro Estático:** O jogo era iniciado com um tabuleiro fixo, definido através de argumentos de linha de comando. Isso significava que cada nova partida começava sempre com o mesmo desafio.
- **Funcionalidades Básicas:** Permitir ao usuário inserir, remover e verificar números, além de checar o status final do jogo.

---

## Novas Funcionalidades Implementadas

As seguintes melhorias foram adicionadas para tornar o jogo mais dinâmico e desafiador:

### 1. Geração Aleatória de Tabuleiros

Para garantir que cada partida seja única, foi criada a classe `SudokuGenerator`.

- **Algoritmo de Backtracking:** A classe utiliza um algoritmo de *backtracking* para primeiro gerar um tabuleiro de Sudoku completo e válido de forma aleatória.
- **Criação do Quebra-Cabeça:** Após gerar a solução, o gerador remove uma quantidade específica de números para criar um quebra-cabeça desafiador e com solução única.

### 2. Níveis de Dificuldade

O jogador agora pode escolher o nível do desafio antes de começar.

- **Três Níveis:** Foram implementados os níveis **Fácil**, **Médio** e **Difícil**.
- **Controle de Pistas:** Cada nível de dificuldade determina o número de células que são preenchidas no início do jogo. O modo Fácil tem mais pistas, enquanto o Difícil tem menos.

### 3. Seleção de Dificuldade Interativa

A forma de iniciar o jogo foi refatorada para permitir a escolha do usuário:

- **Versão Console (`Main.java`):** O menu principal agora solicita que o usuário digite a dificuldade desejada antes de iniciar uma nova partida.
- **Versão Gráfica (`UIMain.java`):** Ao executar a aplicação, uma caixa de diálogo (`JOptionPane`) é exibida, permitindo que o usuário selecione a dificuldade com um clique.

### 4. Refatoração e Desacoplamento

O código foi modernizado para remover a dependência de argumentos de linha de comando, tornando a inicialização do jogo mais limpa e robusta.

## Como Executar

- **Versão Console:** Execute o método `main` da classe `br.com.dio.Main`.
- **Versão Gráfica:** Execute o método `main` da classe `br.com.dio.UIMain`.

## Tecnologias Utilizadas

- **Java 17**
- **Java Swing** para a interface gráfica.