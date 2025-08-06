package br.com.dio.util;

import br.com.dio.model.Difficulty;
import br.com.dio.model.Space;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SudokuGenerator {

    private final int[][] board;
    private final int size = 9;

    public SudokuGenerator() {
        this.board = new int[size][size];
    }

    /**
     * Gera um quebra-cabeça no formato List<List<Space>> para a versão console.
     * @param difficulty A dificuldade do jogo.
     * @return Uma lista de listas de Space representando o tabuleiro.
     */
    public List<List<Space>> generate(Difficulty difficulty) {
        fillBoard(); // Gera uma solução completa
        return createPuzzle(difficulty); // Remove peças para criar o quebra-cabeça
    }

    /**
     * Gera um quebra-cabeça no formato de Mapa para a versão com UI.
     * @param difficulty A dificuldade do jogo.
     * @return Um mapa com a configuração do jogo.
     */
    public Map<String, String> generateAsMap(Difficulty difficulty) {
        List<List<Space>> puzzle = generate(difficulty);
        Map<String, String> gameConfig = new HashMap<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                // O valor esperado é sempre o da solução completa
                int expectedValue = this.board[i][j];
                // Uma célula é fixa se ela não estiver vazia no quebra-cabeça gerado
                boolean isFixed = puzzle.get(i).get(j).getActual() != null;

                gameConfig.put("%s,%s".formatted(i, j), "%s,%s".formatted(expectedValue, isFixed));
            }
        }
        return gameConfig;
    }

    private List<List<Space>> createPuzzle(Difficulty difficulty) {
        List<List<Space>> puzzle = new ArrayList<>();
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            puzzle.add(new ArrayList<>());
            for (int j = 0; j < size; j++) {
                cells.add(new int[]{i, j});
            }
        }
        Collections.shuffle(cells);

        boolean[][] fixedCells = new boolean[size][size];
        for (int i = 0; i < difficulty.getClues(); i++) {
            int[] cell = cells.get(i);
            fixedCells[cell[0]][cell[1]] = true;
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boolean isFixed = fixedCells[i][j];
                int expectedValue = this.board[i][j];
                Space space = new Space(expectedValue, isFixed);
                puzzle.get(i).add(space);
            }
        }
        return puzzle;
    }

    private boolean fillBoard() {
        List<Integer> numbers = IntStream.rangeClosed(1, 9).boxed().collect(Collectors.toList());
        Collections.shuffle(numbers);
        return solve(numbers);
    }

    private boolean solve(List<Integer> numbers) {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (board[row][col] == 0) {
                    for (int num : numbers) {
                        if (isSafe(row, col, num)) {
                            board[row][col] = num;
                            if (solve(numbers)) {
                                return true;
                            } else {
                                board[row][col] = 0; // Backtrack
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isSafe(int row, int col, int num) {
        // Checa linha
        for (int d = 0; d < size; d++) {
            if (board[row][d] == num) {
                return false;
            }
        }

        // Checa coluna
        for (int r = 0; r < size; r++) {
            if (board[r][col] == num) {
                return false;
            }
        }

        // Checa caixa 3x3
        int sqrt = (int) Math.sqrt(size);
        int boxRowStart = row - row % sqrt;
        int boxColStart = col - col % sqrt;

        for (int r = boxRowStart; r < boxRowStart + sqrt; r++) {
            for (int d = boxColStart; d < boxColStart + sqrt; d++) {
                if (board[r][d] == num) {
                    return false;
                }
            }
        }

        return true;
    }
}