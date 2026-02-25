package com.tss.exercise3.TicTacTao.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private Board board;
    int n = 3;
    @BeforeEach
    void init(){
        board = new Board(n);
    }

    @Test
    void winTest1() {
        char[][] grid =
                {
                        {'X', 'O', 'X'},
                        {'O', 'X', 'O'},
                        {'X', ' ', ' '}
                };
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board.placeMove(i, j, grid[i][j]);
            }
        }

        assertTrue(board.checkWinner('X'));
        assertFalse(board.checkWinner('O'));
    }

    @Test
    void isDraw() {
        char[][] grid =
                {
                        {'X', 'O', 'X'},
                        {'O', 'X', 'O'},
                        {'X', ' ', ' '}
                };
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board.placeMove(i, j, grid[i][j]);
            }
        }

        assertFalse(board.isDraw());

        board.reset(2, 0);
        board.placeMove(2, 0, 'O');
        board.placeMove(2, 1, 'X');
        board.placeMove(2, 2, 'O');

        assertTrue(board.isDraw());
    }
}