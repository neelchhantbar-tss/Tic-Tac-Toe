package com.tss.exercise3.TicTacTao.model;

public class AIPlayer implements Player {
    private final char symbol;
    private final Board board;
    public final int n;

    public AIPlayer(char symbol, Board board, int n) {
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
        int[] bestPosition = findBestMove(getSymbol());
        board.placeMove(bestPosition[0], bestPosition[1], getSymbol());
        return true;
    }

    private int[] findBestMove(char aiSymbol){
        char humanSymbol = (aiSymbol == 'X') ? 'O' : 'X';

        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(board.placeMove(i, j, aiSymbol)){
                    int score = minimax(false, aiSymbol, humanSymbol);

                    board.reset(i, j);

                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }

        board.printBoard();

        return bestMove;
    }

    private int minimax(boolean isMaximizing, char aiSymbol, char humanSymbol) {

        if (board.checkWinner(aiSymbol)) return 1;
        if (board.checkWinner(humanSymbol)) return -1;
        if (board.isDraw()) return 0;

        int bestScore;
        if (isMaximizing) {
            bestScore = Integer.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (board.placeMove(i, j, aiSymbol)) {

                        int score = minimax(false, aiSymbol, humanSymbol);

                        board.reset(i, j);
                        bestScore = Math.max(score, bestScore);
                    }
                }
            }

        } else {
            bestScore = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (board.placeMove(i, j, humanSymbol)) {
                        int score = minimax(true, aiSymbol, humanSymbol);

                        board.reset(i, j);
                        bestScore = Math.min(score, bestScore);
                    }
                }
            }
        }
        return bestScore;
    }
}
