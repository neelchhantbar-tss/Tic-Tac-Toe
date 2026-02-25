package com.tss.exercise3.TicTacTao.model;

import java.util.Scanner;

public class HumanPlayer implements Player {
    private final char symbol;
    private final Board board;
    public final int n;

    private final Scanner inputTaker = new Scanner(System.in);

    public HumanPlayer(char symbol, Board board, int n) {
        this.symbol = symbol;
        this.board = board;
        this.n = n;
    }

    @Override
    public char getSymbol() {
        return symbol;
    }

    @Override
    public boolean makeMove(){
        System.out.print("Enter row (0-2): ");
        int row = inputTaker.nextInt();

        System.out.print("Enter col (0-2): ");
        int col = inputTaker.nextInt();

        if (row < 0 || row > n-1 || col < 0 || col > n-1) {
            System.out.println("Invalid position. Try again.");
            return false;
        }

        if (!board.placeMove(row, col, this.getSymbol())) {
            System.out.println("Cell already taken. Try again.");
            return false;
        }

        return true;
    }
}
