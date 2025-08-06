package br.com.dio.model;

public enum Difficulty {
    EASY(40),   // Número de pistas iniciais
    MEDIUM(30),
    HARD(20);

    private final int clues;

    Difficulty(int clues) {
        this.clues = clues;
    }

    public int getClues() {
        return clues;
    }
}
