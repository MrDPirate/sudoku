package com.example.sudoku.service;

import org.springframework.stereotype.Service;

@Service
public class SudokuSolver {
    public boolean solve(int[][] board) {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (isValid(board, row, col, num)) {
                            board[row][col] = num;
                            if (solve(board)) return true;
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(int[][] b, int r, int c, int n) {
        for (int i = 0; i < 9; i++) {
            if (b[r][i] == n || b[i][c] == n) return false;
            if (b[3*(r/3)+i/3][3*(c/3)+i%3] == n) return false;
        }
        return true;
    }
}

