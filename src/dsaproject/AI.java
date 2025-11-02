package dsaproject;

public class AI {
    private char aiPlayer = 'O';
    private char humanPlayer = 'X';
    private BloomFilter bloom = new BloomFilter();

    // HARD (depth-limited minimax with BloomFilter)
    public int findBestMove(Board board) {
        int bestScore = Integer.MIN_VALUE;
        int move = -1;

        for (int col = 0; col < 7; col++) {
            Board temp = board.copy();
            if (temp.dropDisc(col, aiPlayer)) {
                String state = temp.serialize();
                if (!bloom.contains(state)) {
                    int score = minimaxLimited(temp, 0, false, 5); // depth cap = 5
                    if (score > bestScore) {
                        bestScore = score;
                        move = col;
                    }
                    bloom.add(state);
                }
            }
        }
        return move;
    }

    // MEDIUM (depth-limited minimax without BloomFilter)
    public int findBestMoveLimited(Board board, int maxDepth) {
        int bestScore = Integer.MIN_VALUE;
        int move = -1;

        for (int col = 0; col < 7; col++) {
            Board temp = board.copy();
            if (temp.dropDisc(col, aiPlayer)) {
                int score = minimaxLimited(temp, 0, false, maxDepth);
                if (score > bestScore) {
                    bestScore = score;
                    move = col;
                }
            }
        }
        return move;
    }

    private int minimaxLimited(Board board, int depth, boolean isMax, int maxDepth) {
        if (board.isWin(aiPlayer)) return 100 - depth;
        if (board.isWin(humanPlayer)) return depth - 100;
        if (board.isFull() || depth == maxDepth) return 0;

        int best = isMax ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int col = 0; col < 7; col++) {
            Board temp = board.copy();
            if (temp.dropDisc(col, isMax ? aiPlayer : humanPlayer)) {
                int score = minimaxLimited(temp, depth + 1, !isMax, maxDepth);
                best = isMax ? Math.max(best, score) : Math.min(best, score);
            }
        }
        return best;
    }
}




