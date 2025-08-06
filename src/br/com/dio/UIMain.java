package br.com.dio;

import br.com.dio.model.Difficulty;
import br.com.dio.ui.custom.screen.MainScreen;
import br.com.dio.util.SudokuGenerator;

import javax.swing.JOptionPane;
import java.util.Map;

public class UIMain {

    public static void main(String[] args) {
        // 1. Exibe um diálogo para o usuário escolher a dificuldade
        Object[] options = {"Fácil", "Médio", "Difícil"};
        int choice = JOptionPane.showOptionDialog(null,
                "Selecione a dificuldade para iniciar um novo jogo:",
                "Novo Jogo de Sudoku",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        // Se o usuário fechar o diálogo, o programa encerra.
        if (choice == JOptionPane.CLOSED_OPTION) {
            System.exit(0);
        }

        // 2. Define a dificuldade com base na escolha do usuário
        Difficulty difficulty = switch (choice) {
            case 0 -> Difficulty.EASY;
            case 1 -> Difficulty.MEDIUM;
            default -> Difficulty.HARD;
        };

        // 3. Gera um tabuleiro aleatório com a dificuldade escolhida
        final Map<String, String> gameConfig = new SudokuGenerator().generateAsMap(difficulty);
        var mainsScreen = new MainScreen(gameConfig);
        mainsScreen.buildMainScreen();
    }
}
