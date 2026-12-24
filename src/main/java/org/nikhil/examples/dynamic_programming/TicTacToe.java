package org.nikhil.examples.dynamic_programming;

/**
 * https://leetcode.com/problems/design-tic-tac-toe
 */
public class TicTacToe {
    private final int n;
    private final int[] rows;
    private final int[] cols;
    private int diag;
    private int anti;

    public TicTacToe(int n) {
        this.n = n;
        this.rows = new int[n];
        this.cols = new int[n];
    }

    /** Returns the winner (1 or 2) after this move, or 0 if none. */
    public int move(int row, int col, int player) {
        int delta = (player == 1) ? 1 : -1;

        rows[row] += delta;
        cols[col] += delta;
        if (row == col) {
            diag += delta;
        }
        if (row + col == n - 1) {
            anti += delta;
        }

        int target = n * delta;
        if (rows[row] == target || cols[col] == target
                || diag == target || anti == target) {
            return player;
        }
        return 0;
    }

    public static void main(String[] args) {
        
    }
}
