package com.tss.exercise3.TicTacTao.model;

public class Game {
    private final Board board;
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    public final int n;

    public Game(int n) {
        this.n = n;
        board = new Board(n);
        player1 = new HumanPlayer('X', board, n);
        player2 = new AIPlayer('O', board, n);
        currentPlayer = player1;
    }

    public void start() {
        while (true) {
            board.printBoard();
            System.out.println("Player " + currentPlayer.getSymbol() + " turn");

            boolean isMoveValid = currentPlayer.makeMove();
            if(!isMoveValid){
                continue;
            }

            if (board.checkWinner(currentPlayer.getSymbol())) {
                board.printBoard();
                System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                break;
            }

            if (board.isDraw()) {
                board.printBoard();
                System.out.println("It's a draw!");
                break;
            }
            switchPlayer();
        }
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }
}
