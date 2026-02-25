package com.tss.exercise3.TicTacTao.model;

public class Board {
    private final char[][] grid;
    public final int  n;
    public Board(int n) {
        this.n = n;
        grid = new char[n][n];
        initializeBoard();

    }

    private void initializeBoard() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = ' ';
            }
        }
    }

    public void printBoard() {
        int n = grid.length;

        printHorizontalBorder(n);

        for (int i = 0; i < n; i++) {
            System.out.print("|");
            for (int j = 0; j < n; j++) {
                System.out.print(" " + grid[i][j] + " |");
            }
            System.out.println();
            printHorizontalBorder(n);
        }
    }

    private static void printHorizontalBorder(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print("----");
        }
        System.out.println("-");
    }

    public boolean placeMove(int row, int col, char symbol) {
        if (grid[row][col] == ' ') {
            grid[row][col] = symbol;
            return true;
        }
        return false;
    }

    public boolean checkWinner(char symbol) {
        // Rows & Columns
        for (int i = 0; i < n; i++) {
            if ((grid[i][0] == symbol && grid[i][1] == symbol && grid[i][n-1] == symbol) ||
                    (grid[0][i] == symbol && grid[1][i] == symbol && grid[n-1][i] == symbol)) {
                return true;
            }
        }

        // Diagonals
        if ((grid[0][0] == symbol && grid[1][1] == symbol && grid[n-1][n-1] == symbol) ||
                (grid[0][n-1] == symbol && grid[1][1] == symbol && grid[n-1][0] == symbol)) {
            return true;
        }

        return false;
    }

    public void reset(int i, int j){
        grid[i][j] = ' ';
    }

    public boolean isDraw() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == ' ') return false;
            }
        }
        return true;
    }
}
