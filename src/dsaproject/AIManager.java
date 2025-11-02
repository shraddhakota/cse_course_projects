package dsaproject;

public class AIManager {
    private String level;
    private AI ai = new AI();
    private AIPlayer randomAI = new AIPlayer();

    public AIManager(String level) {
        this.level = level.toUpperCase();
    }

    public int getMove(Board board) {
        switch (level) {
            case "EASY":
                return randomAI.getMove(board.getGrid());

            case "MEDIUM":
                // Minimax with depth limit
                return ai.findBestMoveLimited(board, 2); // add this method to AI.java

            case "HARD":
                return ai.findBestMove(board); // full minimax

            case "IMPOSSIBLE":
                // You can add alpha-beta pruning later
                return ai.findBestMove(board);

            default:
                return randomAI.getMove(board.getGrid());
        }
    }
}
