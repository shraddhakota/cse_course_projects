package dsaproject;

import java.util.Random;

public class AIPlayer {
    public int getMove(char[][] board) {
        Random rand = new Random();
        int move;
        int attempts = 0;

        do {
            move = rand.nextInt(7);
            attempts++;
            if (attempts > 20) break; // fallback to avoid infinite loop
        } while (!isValidMove(board, move));

        // If no valid move found after 20 tries, scan manually
        if (!isValidMove(board, move)) {
            for (int col = 0; col < 7; col++) {
                if (isValidMove(board, col)) {
                    return col;
                }
            }
            return -1; // no valid moves
        }

        return move;
    }

    private boolean isValidMove(char[][] board, int col) {
        return col >= 0 && col < 7 && board[0][col] == ' ';
    }
}
